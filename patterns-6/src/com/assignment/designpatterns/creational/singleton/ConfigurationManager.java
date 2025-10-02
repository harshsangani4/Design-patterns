package com.assignment.designpatterns.creational.singleton;

import java.util.Objects;
import java.util.logging.Logger;

/** Thread-safe lazy singleton for configuration */
public class ConfigurationManager {
    private static volatile ConfigurationManager instance;
    private static final Logger LOGGER = Logger.getLogger(ConfigurationManager.class.getName());

    private String appName;
    private int pollingIntervalSeconds;

    private ConfigurationManager() {
        // private constructor
    }

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    public void loadDefaults() {
        this.appName = "DesignPatternsAssignment";
        this.pollingIntervalSeconds = 5; // default, could be read from file/env
        LOGGER.info("Configuration loaded: appName=" + appName + ", pollingInterval=" + pollingIntervalSeconds);
    }

    public String getAppName() {
        return appName;
    }

    public int getPollingIntervalSeconds() {
        return pollingIntervalSeconds;
    }

    public void setPollingIntervalSeconds(int seconds) {
        if (seconds <= 0) throw new IllegalArgumentException("polling interval must be > 0");
        this.pollingIntervalSeconds = seconds;
    }
}
