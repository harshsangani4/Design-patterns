package com.smartoffice.commands;

import com.smartoffice.core.Office;
import com.smartoffice.core.Room;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * Command to set the maximum capacity of a specific room
 */
public class SetCapacityCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(SetCapacityCommand.class.getName());
    
    private final int roomId;
    private final int capacity;

    /**
     * Creates a new set capacity command
     * @param roomId the ID of the room to modify
     * @param capacity the new maximum capacity
     */
    public SetCapacityCommand(int roomId, int capacity) {
        this.roomId = roomId;
        this.capacity = capacity;
    }

    /**
     * Executes the set capacity command
     * @return CommandResult indicating success or failure
     */
    @Override
    public CommandResult execute() {
        try {
            LOGGER.info("Executing set capacity command for room " + roomId + " with capacity: " + capacity);
            
            Office office = Office.getInstance();
            Optional<Room> roomOpt = office.getRoom(roomId);
            
            if (roomOpt.isEmpty()) {
                LOGGER.warning("Attempted to set capacity for non-existent room: " + roomId);
                return new CommandResult(false, "Room " + roomId + " does not exist.");
            }
            
            Room room = roomOpt.get();
            room.setMaxCapacity(capacity);
            
            String message = "Room " + roomId + " maximum capacity set to " + capacity + ".";
            LOGGER.info("Successfully set capacity for room " + roomId + " to " + capacity);
            return new CommandResult(true, message);
            
        } catch (IllegalArgumentException e) {
            LOGGER.warning("Invalid capacity provided for room " + roomId + ": " + capacity);
            return new CommandResult(false, e.getMessage());
        } catch (Exception e) {
            LOGGER.severe("Unexpected error setting capacity for room " + roomId + ": " + e.getMessage());
            return new CommandResult(false, "Failed to set capacity: " + e.getMessage());
        }
    }
}
