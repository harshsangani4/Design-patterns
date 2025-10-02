package com.smartoffice.core;

import java.time.*;
import java.util.Objects;

/**
 * Represents a room booking with start time, duration, and booking information
 */
public class Booking {
    private final LocalTime start;
    private final int durationMinutes;
    private final String bookedBy;

    /**
     * Creates a new booking
     * @param start the start time of the booking
     * @param durationMinutes duration in minutes (must be positive)
     * @param bookedBy identifier of who made the booking (can be null)
     * @throws IllegalArgumentException if duration is not positive
     */
    public Booking(LocalTime start, int durationMinutes, String bookedBy) {
        if (start == null) {
            throw new IllegalArgumentException("Start time cannot be null");
        }
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Invalid duration");
        }
        
        this.start = start;
        this.durationMinutes = durationMinutes;
        this.bookedBy = bookedBy == null ? "unknown" : bookedBy;
    }

    /**
     * Gets the start time of the booking
     * @return the start time
     */
    public LocalTime getStart() {
        return start;
    }

    /**
     * Gets the duration of the booking in minutes
     * @return duration in minutes
     */
    public int getDurationMinutes() {
        return durationMinutes;
    }

    /**
     * Gets the end time of the booking
     * @return the calculated end time
     */
    public LocalTime getEnd() {
        return start.plusMinutes(durationMinutes);
    }

    /**
     * Gets who made the booking
     * @return the booking identifier
     */
    public String getBookedBy() {
        return bookedBy;
    }

    /**
     * Checks if this booking overlaps with another booking
     * @param other the other booking to check against
     * @return true if the bookings overlap, false otherwise
     */
    public boolean overlaps(Booking other) {
        if (other == null) {
            return false;
        }
        
        // Two bookings overlap if one doesn't end before the other starts
        return !(getEnd().isBefore(other.getStart()) || getStart().isAfter(other.getEnd()));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Booking booking = (Booking) obj;
        return durationMinutes == booking.durationMinutes &&
               Objects.equals(start, booking.start) &&
               Objects.equals(bookedBy, booking.bookedBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, durationMinutes, bookedBy);
    }

    @Override
    public String toString() {
        return String.format("%s for %d mins (by %s)", start, durationMinutes, bookedBy);
    }
}
