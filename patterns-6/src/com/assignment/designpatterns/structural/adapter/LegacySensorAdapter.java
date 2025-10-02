package com.assignment.designpatterns.structural.adapter;

import java.util.logging.Logger;

public class LegacySensorAdapter implements TemperatureSensor {
    private final LegacySensor legacy;
    private static final Logger LOGGER = Logger.getLogger(LegacySensorAdapter.class.getName());

    public LegacySensorAdapter(LegacySensor legacy) {
        this.legacy = legacy;
    }

    @Override
    public Double readTemperature() throws Exception {
        Double f = legacy.getTempInFahrenheit();
        if (f == null) throw new RuntimeException("Legacy sensor returned null");
        double c = (f - 32) * 5.0/9.0;
        LOGGER.fine("Converted " + f + "F to " + c + "C");
        return c;
    }
}
