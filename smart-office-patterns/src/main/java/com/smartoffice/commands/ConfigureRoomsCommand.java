package com.smartoffice.commands;

import com.smartoffice.core.Office;
import java.util.logging.Logger;

/**
 * Command to configure the number of rooms in the office facility
 */
public class ConfigureRoomsCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(ConfigureRoomsCommand.class.getName());
    
    private final int count;

    /**
     * Creates a new configure rooms command
     * @param count the number of rooms to configure
     */
    public ConfigureRoomsCommand(int count) {
        this.count = count;
    }

    /**
     * Executes the room configuration command
     * @return CommandResult indicating success or failure
     */
    @Override
    public CommandResult execute() {
        try {
            LOGGER.info("Executing configure rooms command with count: " + count);
            
            Office.getInstance().configureRooms(count);
            String roomList = generateRoomList(count);
            String message = "Office configured with " + count + " meeting rooms: " + roomList;
            
            LOGGER.info("Successfully configured " + count + " rooms");
            return new CommandResult(true, message);
            
        } catch (IllegalArgumentException e) {
            LOGGER.warning("Invalid room count provided: " + count);
            return new CommandResult(false, "Failed to configure rooms: " + e.getMessage());
        } catch (Exception e) {
            LOGGER.severe("Unexpected error configuring rooms: " + e.getMessage());
            return new CommandResult(false, "Failed to configure rooms: " + e.getMessage());
        }
    }

    /**
     * Generates a formatted list of room names
     * @param count the number of rooms
     * @return formatted string listing all rooms
     */
    private String generateRoomList(int count) {
        if (count <= 0) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= count; i++) {
            sb.append("Room ").append(i);
            if (i < count) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
