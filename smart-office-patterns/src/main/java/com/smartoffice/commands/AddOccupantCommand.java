package com.smartoffice.commands;

import com.smartoffice.core.Office;
import com.smartoffice.core.Room;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * Command to set the number of occupants in a room
 */
public class AddOccupantCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(AddOccupantCommand.class.getName());
    private static final int OCCUPANCY_THRESHOLD = 2;
    
    private final int roomId;
    private final int count;

    /**
     * Creates a new add occupant command
     * @param roomId the ID of the room
     * @param count the number of occupants to set
     */
    public AddOccupantCommand(int roomId, int count) {
        this.roomId = roomId;
        this.count = count;
    }

    /**
     * Executes the add occupant command
     * @return CommandResult indicating success or failure
     */
    @Override
    public CommandResult execute() {
        try {
            LOGGER.info("Executing add occupant command for room " + roomId + " with count: " + count);
            
            Office office = Office.getInstance();
            Optional<Room> roomOpt = office.getRoom(roomId);
            
            if (roomOpt.isEmpty()) {
                LOGGER.warning("Attempted to set occupants for non-existent room: " + roomId);
                return new CommandResult(false, "Room " + roomId + " does not exist.");
            }
            
            if (count < 0) {
                LOGGER.warning("Invalid occupant count provided: " + count);
                return new CommandResult(false, "Invalid occupant count.");
            }
            
            Room room = roomOpt.get();
            room.setOccupants(count);
            
            String message = generateResponseMessage(roomId, count);
            LOGGER.info("Successfully set occupants for room " + roomId + " to " + count);
            return new CommandResult(true, message);
            
        } catch (IllegalArgumentException e) {
            LOGGER.warning("Invalid occupant count for room " + roomId + ": " + e.getMessage());
            return new CommandResult(false, "Failed to set occupants: " + e.getMessage());
        } catch (Exception e) {
            LOGGER.severe("Unexpected error setting occupants for room " + roomId + ": " + e.getMessage());
            return new CommandResult(false, "Failed to set occupants: " + e.getMessage());
        }
    }

    /**
     * Generates appropriate response message based on occupancy
     * @param roomId the room ID
     * @param count the occupant count
     * @return formatted response message
     */
    private String generateResponseMessage(int roomId, int count) {
        if (count >= OCCUPANCY_THRESHOLD) {
            return "Room " + roomId + " is now occupied by " + count + " persons. AC and lights turned on.";
        } else if (count == 1) {
            return "Room " + roomId + " occupancy insufficient to mark as occupied.";
        } else {
            return "Room " + roomId + " is now unoccupied. AC and lights turned off.";
        }
    }
}
