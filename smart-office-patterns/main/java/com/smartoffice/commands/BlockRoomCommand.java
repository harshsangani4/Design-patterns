package com.smartoffice.commands;

import com.smartoffice.core.*;
import java.time.*;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * Command to book/block a room for a specific time period
 */
public class BlockRoomCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(BlockRoomCommand.class.getName());
    
    private final int roomId;
    private final LocalTime start;
    private final int durationMinutes;
    private final String bookedBy;

    /**
     * Creates a new block room command
     * @param roomId the ID of the room to book
     * @param start the start time of the booking
     * @param durationMinutes the duration of the booking in minutes
     * @param bookedBy identifier of who is making the booking
     */
    public BlockRoomCommand(int roomId, LocalTime start, int durationMinutes, String bookedBy) {
        this.roomId = roomId;
        this.start = start;
        this.durationMinutes = durationMinutes;
        this.bookedBy = bookedBy;
    }

    /**
     * Executes the block room command
     * @return CommandResult indicating success or failure
     */
    @Override
    public CommandResult execute() {
        try {
            LOGGER.info("Executing block room command for room " + roomId + 
                       " from " + start + " for " + durationMinutes + " minutes");
            
            Office office = Office.getInstance();
            Optional<Room> roomOpt = office.getRoom(roomId);
            
            if (roomOpt.isEmpty()) {
                LOGGER.warning("Attempted to book non-existent room: " + roomId);
                return new CommandResult(false, "Room " + roomId + " does not exist.");
            }
            
            Room room = roomOpt.get();
            Booking booking = new Booking(start, durationMinutes, bookedBy);
            boolean success = room.book(booking);
            
            if (!success) {
                LOGGER.warning("Room " + roomId + " is already booked during requested time");
                return new CommandResult(false, "Room " + roomId + " is already booked during this time. Cannot book.");
            }
            
            String message = "Room " + roomId + " booked from " + start + " for " + durationMinutes + " minutes.";
            LOGGER.info("Successfully booked room " + roomId);
            return new CommandResult(true, message);
            
        } catch (IllegalArgumentException e) {
            LOGGER.warning("Invalid booking parameters for room " + roomId + ": " + e.getMessage());
            return new CommandResult(false, "Failed to book room: " + e.getMessage());
        } catch (Exception e) {
            LOGGER.severe("Unexpected error booking room " + roomId + ": " + e.getMessage());
            return new CommandResult(false, "Failed to book room: " + e.getMessage());
        }
    }
}
