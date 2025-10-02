package com.smartoffice.commands;

import com.smartoffice.core.Office;
import com.smartoffice.core.Room;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * Command to cancel a room booking
 */
public class CancelBookingCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(CancelBookingCommand.class.getName());
    
    private final int roomId;

    /**
     * Creates a new cancel booking command
     * @param roomId the ID of the room whose booking should be cancelled
     */
    public CancelBookingCommand(int roomId) {
        this.roomId = roomId;
    }

    /**
     * Executes the cancel booking command
     * @return CommandResult indicating success or failure
     */
    @Override
    public CommandResult execute() {
        try {
            LOGGER.info("Executing cancel booking command for room " + roomId);
            
            Office office = Office.getInstance();
            Optional<Room> roomOpt = office.getRoom(roomId);
            
            if (roomOpt.isEmpty()) {
                LOGGER.warning("Attempted to cancel booking for non-existent room: " + roomId);
                return new CommandResult(false, "Room " + roomId + " does not exist.");
            }
            
            Room room = roomOpt.get();
            boolean success = room.cancelBooking();
            
            if (!success) {
                LOGGER.info("No booking to cancel for room " + roomId);
                return new CommandResult(false, "Room " + roomId + " is not booked. Cannot cancel booking.");
            }
            
            String message = "Booking for Room " + roomId + " cancelled successfully.";
            LOGGER.info("Successfully cancelled booking for room " + roomId);
            return new CommandResult(true, message);
            
        } catch (Exception e) {
            LOGGER.severe("Unexpected error cancelling booking for room " + roomId + ": " + e.getMessage());
            return new CommandResult(false, "Failed to cancel booking: " + e.getMessage());
        }
    }
}
