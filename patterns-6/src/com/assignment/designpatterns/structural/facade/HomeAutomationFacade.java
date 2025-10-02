package com.assignment.designpatterns.structural.facade;

import java.util.logging.Logger;

/**
 * Facade class that provides a simplified interface to complex home automation subsystems.
 * This demonstrates the Facade pattern by hiding the complexity of multiple subsystems
 * behind a single, easy-to-use interface.
 */
public class HomeAutomationFacade {
    private static final Logger LOGGER = Logger.getLogger(HomeAutomationFacade.class.getName());
    
    // Complex subsystems
    private final LightingSystem lighting;
    private final SecuritySystem security;
    private final ClimateSystem climate;
    private final EntertainmentSystem entertainment;

    public HomeAutomationFacade() {
        this.lighting = new LightingSystem();
        this.security = new SecuritySystem();
        this.climate = new ClimateSystem();
        this.entertainment = new EntertainmentSystem();
        LOGGER.info("Home Automation System initialized");
    }

    /**
     * Simple method to activate "Welcome Home" scenario
     * Coordinates multiple subsystems with a single call
     */
    public void welcomeHome() {
        LOGGER.info("Activating 'Welcome Home' scenario...");
        
        // Turn on lights with comfortable brightness
        lighting.turnOnLivingRoom();
        lighting.turnOnKitchen();
        lighting.setBrightness(70);
        
        // Disable security systems
        security.disarmAlarm();
        security.unlockDoors();
        security.disableMotionDetection();
        
        // Set comfortable climate
        climate.setComfortMode();
        
        // Prepare entertainment
        entertainment.turnOnTV();
        entertainment.setVolume(30);
        
        LOGGER.info("Welcome Home scenario completed");
    }

    /**
     * Simple method to activate "Leaving Home" scenario
     */
    public void leavingHome() {
        LOGGER.info("Activating 'Leaving Home' scenario...");
        
        // Turn off all lights
        lighting.turnOffAllLights();
        
        // Activate full security
        security.activateFullSecurity();
        
        // Set eco mode for climate
        climate.setEcoMode();
        
        // Turn off entertainment
        entertainment.turnOffAll();
        
        LOGGER.info("Leaving Home scenario completed");
    }

    /**
     * Simple method to activate "Movie Night" scenario
     */
    public void movieNight() {
        LOGGER.info("Activating 'Movie Night' scenario...");
        
        // Dim lights
        lighting.turnOnLivingRoom();
        lighting.turnOffKitchen();
        lighting.turnOffBedroom();
        lighting.setBrightness(20);
        
        // Set comfortable temperature
        climate.setTemperature(22);
        climate.turnOnFan();
        
        // Start movie mode
        entertainment.startMovieMode();
        
        LOGGER.info("Movie Night scenario completed");
    }

    /**
     * Simple method to activate "Sleep Mode" scenario
     */
    public void sleepMode() {
        LOGGER.info("Activating 'Sleep Mode' scenario...");
        
        // Turn off all lights
        lighting.turnOffAllLights();
        
        // Arm security but keep doors unlocked (we're inside)
        security.armAlarm();
        security.enableMotionDetection();
        security.lockWindows();
        
        // Set night temperature
        climate.setTemperature(20);
        climate.turnOffFan();
        
        // Turn off entertainment
        entertainment.turnOffAll();
        
        LOGGER.info("Sleep Mode scenario completed");
    }

    /**
     * Simple method to activate "Party Mode" scenario
     */
    public void partyMode() {
        LOGGER.info("Activating 'Party Mode' scenario...");
        
        // Turn on all lights with high brightness
        lighting.turnOnAllLights();
        lighting.setBrightness(90);
        
        // Disable security (guests coming)
        security.disarmAlarm();
        security.unlockDoors();
        security.disableMotionDetection();
        
        // Set comfortable climate
        climate.setComfortMode();
        
        // Start music mode
        entertainment.startMusicMode();
        entertainment.setVolume(70);
        
        LOGGER.info("Party Mode scenario completed");
    }

    /**
     * Get status of all subsystems
     */
    public void showSystemStatus() {
        System.out.println("\n=== Home Automation System Status ===");
        System.out.println(lighting.getStatus());
        System.out.println(security.getStatus());
        System.out.println(climate.getStatus());
        System.out.println(entertainment.getStatus());
        System.out.println("=====================================");
    }

    /**
     * Emergency shutdown - turn everything off and secure the house
     */
    public void emergencyShutdown() {
        LOGGER.warning("Emergency shutdown initiated!");
        
        lighting.turnOffAllLights();
        security.activateFullSecurity();
        climate.setEcoMode();
        entertainment.turnOffAll();
        
        LOGGER.warning("Emergency shutdown completed - house secured");
    }

    // Individual subsystem access (if needed for advanced users)
    public LightingSystem getLightingSystem() { return lighting; }
    public SecuritySystem getSecuritySystem() { return security; }
    public ClimateSystem getClimateSystem() { return climate; }
    public EntertainmentSystem getEntertainmentSystem() { return entertainment; }
}
