package com.smartoffice.ui;

import com.smartoffice.commands.*;
import com.smartoffice.core.*;
import com.smartoffice.observers.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.logging.Logger;

/**
 * Console-based user interface controller for the Smart Office Facility system.
 * Handles user input, command parsing, and response display.
 */
public class ConsoleController {
    private static final Logger LOGGER = Logger.getLogger(ConsoleController.class.getName());
    
    private final BufferedReader reader;
    private volatile boolean running = true;

    /**
     * Creates a new console controller
     */
    public ConsoleController() {
        this.reader = new BufferedReader(new InputStreamReader(System.in));
    }

    /**
     * Starts the console application and enters the main input loop
     */
    public void start() {
        LOGGER.info("Starting Smart Office Facility Console Application");
        
        displayWelcomeMessage();
        
        while (running) {
            try {
                displayMenu();
                String input = readUserInput();
                
                if (input == null) {
                    // EOF reached, exit gracefully
                    break;
                }
                
                handleUserInput(input.trim());
                
            } catch (IOException e) {
                LOGGER.severe("Error reading user input: " + e.getMessage());
                System.err.println("Error reading input. Please try again.");
            } catch (Exception e) {
                LOGGER.severe("Unexpected error in main loop: " + e.getMessage());
                System.err.println("An unexpected error occurred. Please try again.");
            }
        }
        
        shutdown();
    }

    /**
     * Displays the welcome message
     */
    private void displayWelcomeMessage() {
        System.out.println("=".repeat(60));
        System.out.println("    Welcome to Smart Office Facility - Console");
        System.out.println("=".repeat(60));
        System.out.println();
    }

    /**
     * Displays the command menu
     */
    private void displayMenu() {
        System.out.println("\nAvailable commands:");
        System.out.println("  Config room count <n>");
        System.out.println("  Config room max capacity <roomId> <capacity>");
        System.out.println("  Block room <roomId> <HH:mm> <durationMinutes>");
        System.out.println("  Cancel room <roomId>");
        System.out.println("  Add occupant <roomId> <count>");
        System.out.println("  Room status <roomId>");
        System.out.println("  Exit");
        System.out.println("-".repeat(40));
        System.out.print("Enter command: ");
    }

    /**
     * Reads user input from console
     * @return the input string, or null if EOF
     * @throws IOException if there's an error reading input
     */
    private String readUserInput() throws IOException {
        return reader.readLine();
    }

    /**
     * Handles and processes user input
     * @param input the user input string
     */
    private void handleUserInput(String input) {
        if (input == null || input.isBlank()) {
            return;
        }

        String[] parts = input.split("\\s+");
        
        try {
            switch (parts[0].toLowerCase()) {
                case "config":
                    handleConfigCommand(parts);
                    break;
                case "block":
                    handleBlockCommand(parts);
                    break;
                case "cancel":
                    handleCancelCommand(parts);
                    break;
                case "add":
                    handleAddCommand(parts);
                    break;
                case "room":
                    handleRoomStatusCommand(parts);
                    break;
                case "exit":
                    handleExitCommand();
                    break;
                default:
                    System.out.println("Unknown command. Please try again.");
                    LOGGER.warning("Unknown command received: " + parts[0]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please check your input.");
            LOGGER.warning("Number format error in command: " + input);
        } catch (Exception e) {
            System.out.println("Error processing command: " + e.getMessage());
            LOGGER.warning("Error processing command '" + input + "': " + e.getMessage());
        }
    }

    /**
     * Handles configuration commands
     * @param parts command parts array
     */
    private void handleConfigCommand(String[] parts) {
        if (parts.length < 3) {
            System.out.println("Invalid config command. Use 'Config room count <n>' or 'Config room max capacity <roomId> <capacity>'");
            return;
        }

        if ("room".equalsIgnoreCase(parts[1]) && "count".equalsIgnoreCase(parts[2])) {
            handleConfigRoomCount(parts);
        } else if ("room".equalsIgnoreCase(parts[1]) && "max".equalsIgnoreCase(parts[2]) && 
                   parts.length > 3 && "capacity".equalsIgnoreCase(parts[3])) {
            handleConfigRoomCapacity(parts);
        } else {
            System.out.println("Unknown config option. Use 'Config room count <n>' or 'Config room max capacity <roomId> <capacity>'");
        }
    }

    /**
     * Handles room count configuration
     * @param parts command parts array
     */
    private void handleConfigRoomCount(String[] parts) {
        if (parts.length < 4) {
            System.out.println("Please provide room count. Usage: Config room count <n>");
            return;
        }

        try {
            int count = Integer.parseInt(parts[3]);
            Command command = new ConfigureRoomsCommand(count);
            CommandResult result = command.execute();
            
            System.out.println(result.getMessage());
            
            if (result.isSuccess()) {
                // Attach observers to each room after successful configuration
                attachObserversToRooms();
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid room count. Please enter a valid number.");
        }
    }

    /**
     * Handles room capacity configuration
     * @param parts command parts array
     */
    private void handleConfigRoomCapacity(String[] parts) {
        if (parts.length < 6) {
            System.out.println("Usage: Config room max capacity <roomId> <capacity>");
            return;
        }

        try {
            int roomId = Integer.parseInt(parts[4]);
            int capacity = Integer.parseInt(parts[5]);
            
            Command command = new SetCapacityCommand(roomId, capacity);
            CommandResult result = command.execute();
            System.out.println(result.getMessage());
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid room ID or capacity. Please enter valid numbers.");
        }
    }

    /**
     * Handles room blocking/booking commands
     * @param parts command parts array
     */
    private void handleBlockCommand(String[] parts) {
        if (parts.length < 5 || !"room".equalsIgnoreCase(parts[1])) {
            System.out.println("Usage: Block room <roomId> <HH:mm> <durationMinutes>");
            return;
        }

        try {
            int roomId = Integer.parseInt(parts[2]);
            LocalTime startTime = LocalTime.parse(parts[3]);
            int duration = Integer.parseInt(parts[4]);
            
            Command command = new BlockRoomCommand(roomId, startTime, duration, "user");
            CommandResult result = command.execute();
            System.out.println(result.getMessage());
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid room number or duration. Please enter valid numbers.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid time format. Please use HH:mm format (e.g., 09:30).");
        }
    }

    /**
     * Handles booking cancellation commands
     * @param parts command parts array
     */
    private void handleCancelCommand(String[] parts) {
        if (parts.length < 3 || !"room".equalsIgnoreCase(parts[1])) {
            System.out.println("Usage: Cancel room <roomId>");
            return;
        }

        try {
            int roomId = Integer.parseInt(parts[2]);
            Command command = new CancelBookingCommand(roomId);
            CommandResult result = command.execute();
            System.out.println(result.getMessage());
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid room number. Please enter a valid room number.");
        }
    }

    /**
     * Handles add occupant commands
     * @param parts command parts array
     */
    private void handleAddCommand(String[] parts) {
        if (parts.length < 4) {
            System.out.println("Usage: Add occupant <roomId> <count>");
            return;
        }

        if (!"occupant".equalsIgnoreCase(parts[1])) {
            System.out.println("Unknown add operation. Use 'Add occupant <roomId> <count>'");
            return;
        }

        try {
            int roomId = Integer.parseInt(parts[2]);
            int count = Integer.parseInt(parts[3]);
            
            Command command = new AddOccupantCommand(roomId, count);
            CommandResult result = command.execute();
            System.out.println(result.getMessage());
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid numbers provided. Please enter valid room ID and occupant count.");
        }
    }

    /**
     * Handles room status commands
     * @param parts command parts array
     */
    private void handleRoomStatusCommand(String[] parts) {
        if (parts.length < 3) {
            System.out.println("Usage: Room status <roomId>");
            return;
        }

        if (!"status".equalsIgnoreCase(parts[1])) {
            System.out.println("Unknown room operation. Use 'Room status <roomId>'");
            return;
        }

        try {
            int roomId = Integer.parseInt(parts[2]);
            Command command = new RoomStatusCommand(roomId);
            CommandResult result = command.execute();
            System.out.println(result.getMessage());
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid room number. Please enter a valid room number.");
        }
    }

    /**
     * Handles exit command
     */
    private void handleExitCommand() {
        System.out.println("Shutting down Smart Office Facility...");
        running = false;
    }

    /**
     * Attaches observers to all configured rooms
     */
    private void attachObserversToRooms() {
        try {
            Office office = Office.getInstance();
            LightController lightController = new LightController();
            ACController acController = new ACController();
            
            for (Room room : office.getAllRooms()) {
                room.addObserver(lightController);
                room.addObserver(acController);
            }
            
            LOGGER.info("Observers attached to all rooms");
            
        } catch (Exception e) {
            LOGGER.warning("Error attaching observers to rooms: " + e.getMessage());
        }
    }

    /**
     * Shuts down the application and releases resources
     */
    private void shutdown() {
        try {
            Office.getInstance().shutdown();
            reader.close();
            System.out.println("Smart Office Facility application terminated.");
            LOGGER.info("Application shutdown completed");
            
        } catch (IOException e) {
            LOGGER.warning("Error closing input reader: " + e.getMessage());
        } catch (Exception e) {
            LOGGER.severe("Error during shutdown: " + e.getMessage());
        }
    }
}
