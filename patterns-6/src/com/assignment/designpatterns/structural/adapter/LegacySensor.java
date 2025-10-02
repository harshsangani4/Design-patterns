package com.assignment.designpatterns.structural.adapter;

/**
 * Represents a legacy sensor library we cannot change.
 */
public class LegacySensor {
    public Double getTempInFahrenheit() {
        // simulate a reading; could sometimes return null to indicate error
        if (Math.random() < 0.1) return null;
        double f = 68 + Math.random() * 10;
        return f;
    }
}
