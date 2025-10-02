package com.assignment.designpatterns.structural.facade;

import java.util.logging.Logger;

/**
 * Subsystem class for managing home climate control
 */
public class ClimateSystem {
    private static final Logger LOGGER = Logger.getLogger(ClimateSystem.class.getName());
    private boolean heatingOn = false;
    private boolean coolingOn = false;
    private boolean fanOn = false;
    private int temperature = 22; // Celsius
    private int humidity = 45; // Percentage

    public void turnOnHeating() {
        heatingOn = true;
        coolingOn = false; // Can't have both
        LOGGER.info("Heating system turned ON");
    }

    public void turnOffHeating() {
        heatingOn = false;
        LOGGER.info("Heating system turned OFF");
    }

    public void turnOnCooling() {
        coolingOn = true;
        heatingOn = false; // Can't have both
        LOGGER.info("Cooling system turned ON");
    }

    public void turnOffCooling() {
        coolingOn = false;
        LOGGER.info("Cooling system turned OFF");
    }

    public void turnOnFan() {
        fanOn = true;
        LOGGER.info("Fan turned ON");
    }

    public void turnOffFan() {
        fanOn = false;
        LOGGER.info("Fan turned OFF");
    }

    public void setTemperature(int temp) {
        if (temp < 10 || temp > 35) {
            throw new IllegalArgumentException("Temperature must be between 10-35°C");
        }
        this.temperature = temp;
        LOGGER.info("Target temperature set to " + temp + "°C");
    }

    public void setHumidity(int humid) {
        if (humid < 20 || humid > 80) {
            throw new IllegalArgumentException("Humidity must be between 20-80%");
        }
        this.humidity = humid;
        LOGGER.info("Target humidity set to " + humid + "%");
    }

    public void setComfortMode() {
        setTemperature(23);
        setHumidity(45);
        turnOnFan();
        LOGGER.info("Comfort mode activated");
    }

    public void setEcoMode() {
        setTemperature(20);
        setHumidity(40);
        turnOffFan();
        turnOffHeating();
        turnOffCooling();
        LOGGER.info("Eco mode activated");
    }

    public String getStatus() {
        return String.format("Climate - Heating: %s, Cooling: %s, Fan: %s, Temp: %d°C, Humidity: %d%%",
                heatingOn ? "ON" : "OFF",
                coolingOn ? "ON" : "OFF",
                fanOn ? "ON" : "OFF",
                temperature,
                humidity);
    }
}
