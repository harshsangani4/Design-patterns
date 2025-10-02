package com.assignment.designpatterns.structural.facade;

import java.util.logging.Logger;

/**
 * Subsystem class for managing home lighting
 */
public class LightingSystem {
    private static final Logger LOGGER = Logger.getLogger(LightingSystem.class.getName());
    private boolean livingRoomLights = false;
    private boolean kitchenLights = false;
    private boolean bedroomLights = false;
    private int brightness = 50; // 0-100

    public void turnOnLivingRoom() {
        livingRoomLights = true;
        LOGGER.info("Living room lights turned ON");
    }

    public void turnOffLivingRoom() {
        livingRoomLights = false;
        LOGGER.info("Living room lights turned OFF");
    }

    public void turnOnKitchen() {
        kitchenLights = true;
        LOGGER.info("Kitchen lights turned ON");
    }

    public void turnOffKitchen() {
        kitchenLights = false;
        LOGGER.info("Kitchen lights turned OFF");
    }

    public void turnOnBedroom() {
        bedroomLights = true;
        LOGGER.info("Bedroom lights turned ON");
    }

    public void turnOffBedroom() {
        bedroomLights = false;
        LOGGER.info("Bedroom lights turned OFF");
    }

    public void setBrightness(int level) {
        if (level < 0 || level > 100) {
            throw new IllegalArgumentException("Brightness must be between 0-100");
        }
        this.brightness = level;
        LOGGER.info("Brightness set to " + level + "%");
    }

    public void turnOnAllLights() {
        turnOnLivingRoom();
        turnOnKitchen();
        turnOnBedroom();
    }

    public void turnOffAllLights() {
        turnOffLivingRoom();
        turnOffKitchen();
        turnOffBedroom();
    }

    public String getStatus() {
        return String.format("Lights - Living: %s, Kitchen: %s, Bedroom: %s, Brightness: %d%%",
                livingRoomLights ? "ON" : "OFF",
                kitchenLights ? "ON" : "OFF",
                bedroomLights ? "ON" : "OFF",
                brightness);
    }
}
