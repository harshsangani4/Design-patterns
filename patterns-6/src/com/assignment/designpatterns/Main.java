package com.assignment.designpatterns;

import com.assignment.designpatterns.utils.ConsoleMenu;
import com.assignment.designpatterns.creational.singleton.ConfigurationManager;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        try {
            // Initialize configuration (Singleton)
            ConfigurationManager cfg = ConfigurationManager.getInstance();
            cfg.loadDefaults();

            // Start console menu which runs until user requests exit
            ConsoleMenu menu = new ConsoleMenu();
            menu.start();

            LOGGER.info("Application exited cleanly.");
        } catch (Exception ex) {
            LOGGER.severe("Fatal error in application: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
