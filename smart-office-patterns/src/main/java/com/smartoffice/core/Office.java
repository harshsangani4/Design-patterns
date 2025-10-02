package com.smartoffice.core;

import java.util.*;
import java.util.concurrent.*;
import java.util.logging.Logger;

/**
 * Singleton Office configuration and manager
 * Manages all rooms in the office facility and provides centralized scheduling services
 */
public class Office {
    private static final Logger LOGGER = Logger.getLogger(Office.class.getName());
    private static volatile Office instance;

    private final Map<Integer, Room> rooms = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread t = new Thread(r, "office-scheduler");
        t.setDaemon(true);
        return t;
    });

    /**
     * Private constructor to prevent direct instantiation
     */
    private Office() {}

    /**
     * Gets the singleton instance of Office using double-checked locking
     * @return the singleton Office instance
     */
    public static Office getInstance() {
        if (instance == null) {
            synchronized (Office.class) {
                if (instance == null) {
                    instance = new Office();
                }
            }
        }
        return instance;
    }

    /**
     * Configures the office with the specified number of rooms
     * @param count number of rooms to create (must be positive)
     * @throws IllegalArgumentException if count is not positive
     */
    public synchronized void configureRooms(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("room count must be positive");
        }
        
        rooms.clear();
        for (int i = 1; i <= count; i++) {
            rooms.put(i, new Room(i, 10, this)); // default capacity 10
        }
        
        LOGGER.info("Office configured with " + count + " rooms");
    }

    /**
     * Gets a room by its ID
     * @param id the room ID
     * @return Optional containing the room if it exists, empty otherwise
     */
    public Optional<Room> getRoom(int id) {
        return Optional.ofNullable(rooms.get(id));
    }

    /**
     * Gets all rooms in the office
     * @return unmodifiable collection of all rooms
     */
    public Collection<Room> getAllRooms() {
        return Collections.unmodifiableCollection(rooms.values());
    }

    /**
     * Gets the scheduler service for background tasks
     * @return the ScheduledExecutorService
     */
    public ScheduledExecutorService scheduler() {
        return scheduler;
    }

    /**
     * Shuts down the office scheduler and releases resources
     */
    public void shutdown() {
        LOGGER.info("Shutting down office scheduler...");
        scheduler.shutdownNow();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                LOGGER.warning("Scheduler did not terminate gracefully within 5 seconds");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.warning("Interrupted while waiting for scheduler termination");
        }
    }
}
