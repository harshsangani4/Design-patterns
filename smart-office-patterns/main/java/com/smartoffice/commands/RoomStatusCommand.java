package com.smartoffice.commands;

import com.smartoffice.core.Office;
import com.smartoffice.core.Room;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * Command to get the status of a specific room
 */
public class RoomStatusCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(RoomStatusCommand.class.getName());
    
    private final int roomId;

    /**
     * Creates a new room status command
     * @param roomId the ID of the room to get status for
     */
    public RoomStatusCommand(int roomId) {
        this.roomId = roomId;
    }

    /**
     * Executes the room status command
     * @return CommandResult containing the room status information
     */
    @Override
    public CommandResult execute() {
        try {
            LOGGER.fine("Executing room status command for room " + roomId);
            
            Office office = Office.getInstance();
            Optional<Room> roomOpt = office.getRoom(roomId);
            
            if (roomOpt.isEmpty()) {
                LOGGER.warning("Attempted to get status for non-existent room: " + roomId);
                return new CommandResult(false, "Room " + roomId + " does not exist.");
            }
            
            Room room = roomOpt.get();
            String statusMessage = buildStatusMessage(room);
            
            LOGGER.fine("Successfully retrieved status for room " + roomId);
            return new CommandResult(true, statusMessage);
            
        } catch (Exception e) {
            LOGGER.severe("Unexpected error getting status for room " + roomId + ": " + e.getMessage());
            return new CommandResult(false, "Failed to get status: " + e.getMessage());
        }
    }

    /**
     * Builds a comprehensive status message for the room
     * @param room the room to build status for
     * @return formatted status message
     */
    private String buildStatusMessage(Room room) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("Room ").append(room.getId()).append(" status: ");
        
        // Occupancy status
        if (room.isOccupied()) {
            sb.append("Occupied (").append(room.getOccupantCount()).append(" persons)");
        } else {
            sb.append("Unoccupied");
        }
        
        // Booking information
        room.getCurrentBooking().ifPresent(booking -> 
            sb.append("; Booking: ").append(booking.toString())
        );
        
        // Capacity information
        sb.append("; Capacity: ").append(room.getMaxCapacity());
        
        return sb.toString();
    }
}
