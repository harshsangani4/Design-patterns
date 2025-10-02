package com.smartoffice;

import com.smartoffice.ui.ConsoleController;
import java.util.logging.LogManager;
import java.util.logging.Logger;
import java.io.InputStream;

/**
 * Main entry point for the Smart Office Facility application.
 * Initializes logging configuration and starts the console controller.
 */
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    /**
     * Application entry point
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            // Initialize logging configuration
            initializeLogging();
            
            LOGGER.info("Starting Smart Office Facility Application");
            
            // Create and start the console controller
            ConsoleController controller = new ConsoleController();
            controller.start();
            
        } catch (Exception e) {
            System.err.println("Fatal error starting application: " + e.getMessage());
            LOGGER.severe("Fatal error during application startup: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Initializes the logging configuration from properties file
     */
    private static void initializeLogging() {
        try (InputStream configStream = Main.class.getResourceAsStream("/logging.properties")) {
            if (configStream != null) {
                LogManager.getLogManager().readConfiguration(configStream);
                System.out.println("Logging configuration loaded successfully.");
            } else {
                System.out.println("No logging configuration found. Using default settings.");
            }
        } catch (Exception e) {
            System.err.println("Could not load logging configuration: " + e.getMessage());
            System.err.println("Continuing with default logging settings.");
        }
    }
}
