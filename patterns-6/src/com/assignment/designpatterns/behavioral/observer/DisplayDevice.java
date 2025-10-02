package com.assignment.designpatterns.behavioral.observer;

import java.util.logging.Logger;

public class DisplayDevice implements Observer {
    private final String name;
    private static final Logger LOGGER = Logger.getLogger(DisplayDevice.class.getName());

    public DisplayDevice(String name) {
        this.name = name == null ? "Display" : name;
    }

    @Override
    public void update(double temperature, double humidity, double pressure) {
        // Defensive checks
        LOGGER.info(String.format("%s shows -> Temp: %.2f C, Humidity: %.2f %%, Pressure: %.2f hPa", name, temperature, humidity, pressure));
    }
}
