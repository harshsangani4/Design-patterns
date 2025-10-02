package com.assignment.designpatterns.behavioral.observer;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;

import com.assignment.designpatterns.structural.adapter.TemperatureSensor;
import com.assignment.designpatterns.util.RetryUtil;

/**
 * Observable weather station. Demonstrates Observer pattern.
 */
public class WeatherStation implements Subject, Runnable {
    private final List<Observer> observers = new CopyOnWriteArrayList<>();
    private volatile double temperature;
    private volatile double humidity;
    private volatile double pressure;
    private static final Logger LOGGER = Logger.getLogger(WeatherStation.class.getName());

    private final TemperatureSensor sensor;

    public WeatherStation(TemperatureSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public void register(Observer o) {
        if (o == null) throw new IllegalArgumentException("Observer cannot be null");
        observers.add(o);
    }

    @Override
    public void unregister(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            try {
                o.update(temperature, humidity, pressure);
            } catch (Exception ex) {
                LOGGER.warning("Observer update failed: " + ex.getMessage());
            }
        }
    }

    public void readSensorAndNotify() {
        try {
            Double t = RetryUtil.retry(() -> sensor.readTemperature(), 3, 200);
            if (t != null) {
                this.temperature = t;
                // For demo purposes, set humidity and pressure derivedly
                this.humidity = Math.max(0.0, Math.min(100.0, 50 + (temperature % 10)));
                this.pressure = 1000 + (temperature % 20);
                notifyObservers();
            }
        } catch (Exception ex) {
            LOGGER.warning("Failed reading sensor: " + ex.getMessage());
        }
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            readSensorAndNotify();
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
