package com.smartoffice.core;

import com.smartoffice.observers.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/**
 * Represents a meeting room with occupancy and booking state.
 * Implements the Subject in the Observer pattern for occupancy changes.
 */
public class Room {
    private static final Logger LOGGER = Logger.getLogger(Room.class.getName());
    private static final int OCCUPANCY_THRESHOLD = 2;
    private static final int AUTO_RELEASE_MINUTES = 5;

    private final int id;
    private volatile int maxCapacity;

    // occupancy state
    private volatile int occupantCount = 0;
    private volatile boolean occupied = false;

    // observers for occupancy changes
    private final List<OccupancyObserver> observers = Collections.synchronizedList(new ArrayList<>());

    // booking state
    private volatile Booking currentBooking = null;

    // scheduled task to release booking if unoccupied for 5 minutes
    private volatile ScheduledFuture<?> releaseTask = null;
    private final Office office;

    /**
     * Creates a new room
     * @param id unique room identifier
     * @param maxCapacity maximum capacity of the room
     * @param office reference to the office instance for scheduling
     */
    public Room(int id, int maxCapacity, Office office) {
        if (office == null) {
            throw new IllegalArgumentException("Office reference cannot be null");
        }
        
        this.id = id;
        setMaxCapacity(maxCapacity);
        this.office = office;
    }

    /**
     * Gets the room ID
     * @return the room ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the maximum capacity of the room
     * @return the maximum capacity
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }

    /**
     * Sets the maximum capacity of the room
     * @param maxCapacity the new maximum capacity (must be positive)
     * @throws IllegalArgumentException if capacity is not positive
     */
    public synchronized void setMaxCapacity(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Invalid capacity. Please enter a valid positive number.");
        }
        this.maxCapacity = maxCapacity;
        LOGGER.info("Room " + id + " capacity set to " + maxCapacity);
    }

    /**
     * Gets the current occupant count
     * @return the current occupant count
     */
    public synchronized int getOccupantCount() {
        return occupantCount;
    }

    /**
     * Gets the current booking if any
     * @return Optional containing the current booking, empty if no booking
     */
    public synchronized Optional<Booking> getCurrentBooking() {
        return Optional.ofNullable(currentBooking);
    }

    /**
     * Attempts to book the room
     * @param booking the booking to make
     * @return true if booking was successful, false if room is already booked during that time
     */
    public synchronized boolean book(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }
        
        // Check for overlap with existing booking
        if (currentBooking != null && currentBooking.overlaps(booking)) {
            return false;
        }
        
        this.currentBooking = booking;
        LOGGER.info("Room " + id + " booked: " + booking);
        return true;
    }

    /**
     * Cancels the current booking
     * @return true if a booking was cancelled, false if no booking existed
     */
    public synchronized boolean cancelBooking() {
        if (currentBooking == null) {
            return false;
        }
        
        LOGGER.info("Booking for Room " + id + " cancelled: " + currentBooking);
        currentBooking = null;
        cancelScheduledRelease();
        return true;
    }

    /**
     * Adds an occupancy observer
     * @param observer the observer to add
     * @throws IllegalArgumentException if observer is null
     */
    public synchronized void addObserver(OccupancyObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("observer required");
        }
        observers.add(observer);
        LOGGER.fine("Observer added to room " + id);
    }

    /**
     * Removes an occupancy observer
     * @param observer the observer to remove
     */
    public synchronized void removeObserver(OccupancyObserver observer) {
        observers.remove(observer);
        LOGGER.fine("Observer removed from room " + id);
    }

    /**
     * Notifies all observers of occupancy changes
     */
    private void notifyObservers() {
        synchronized (observers) {
            for (OccupancyObserver observer : observers) {
                try {
                    observer.onOccupancyChanged(this, occupied);
                } catch (Exception ex) {
                    LOGGER.warning("Observer failed for room " + id + ": " + ex.getMessage());
                }
            }
        }
    }

    /**
     * Sets the number of occupants in the room
     * @param count the number of occupants (must be non-negative)
     * @throws IllegalArgumentException if count is negative
     */
    public synchronized void setOccupants(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("occupant count cannot be negative");
        }
        if (count > maxCapacity) {
            LOGGER.warning("Room " + id + " occupant count (" + count + ") exceeds capacity (" + maxCapacity + ")");
        }
        
        this.occupantCount = count;
        boolean wasOccupied = this.occupied;
        this.occupied = (count >= OCCUPANCY_THRESHOLD);
        
        LOGGER.info("Room " + id + " occupant count updated: " + count + " (occupied=" + occupied + ")");

        // Handle occupancy state changes
        if (wasOccupied && !occupied) {
            // Room became unoccupied - schedule release if needed
            scheduleReleaseIfNeeded();
        } else if (!wasOccupied && occupied) {
            // Room became occupied - cancel any pending release
            cancelScheduledRelease();
        }

        // Notify observers of the change
        notifyObservers();
    }

    /**
     * Schedules automatic booking release if room remains unoccupied
     */
    private void scheduleReleaseIfNeeded() {
        // Only schedule release if there's a booking and room became unoccupied
        if (currentBooking == null) {
            return;
        }
        
        cancelScheduledRelease();
        
        Runnable releaseTaskRunnable = () -> {
            synchronized (Room.this) {
                if (!occupied && currentBooking != null) {
                    LOGGER.info("Room " + id + " unoccupied for " + AUTO_RELEASE_MINUTES + " minutes. Releasing booking.");
                    currentBooking = null;
                    notifyObservers();
                }
            }
        };
        
        releaseTask = office.scheduler().schedule(releaseTaskRunnable, AUTO_RELEASE_MINUTES, TimeUnit.MINUTES);
        LOGGER.fine("Scheduled release task for room " + id);
    }

    /**
     * Cancels any scheduled release task
     */
    private void cancelScheduledRelease() {
        if (releaseTask != null && !releaseTask.isDone()) {
            releaseTask.cancel(false);
            releaseTask = null;
            LOGGER.fine("Cancelled scheduled release for room " + id);
        }
    }

    /**
     * Checks if the room is currently occupied
     * @return true if occupied (2 or more people), false otherwise
     */
    public synchronized boolean isOccupied() {
        return occupied;
    }

    /**
     * Checks if the room is currently booked
     * @return true if there's an active booking, false otherwise
     */
    public synchronized boolean isBooked() {
        return currentBooking != null;
    }

    @Override
    public String toString() {
        return "Room " + id + " (cap=" + maxCapacity + ", occupants=" + occupantCount + 
               ", occupied=" + occupied + ", booking=" + currentBooking + ")";
    }
}
