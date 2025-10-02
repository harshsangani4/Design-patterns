package com.assignment.designpatterns.structural.facade;

import java.util.logging.Logger;

/**
 * Subsystem class for managing home security
 */
public class SecuritySystem {
    private static final Logger LOGGER = Logger.getLogger(SecuritySystem.class.getName());
    private boolean alarmArmed = false;
    private boolean motionDetection = false;
    private boolean doorLocked = false;
    private boolean windowsLocked = false;

    public void armAlarm() {
        alarmArmed = true;
        LOGGER.info("Security alarm ARMED");
    }

    public void disarmAlarm() {
        alarmArmed = false;
        LOGGER.info("Security alarm DISARMED");
    }

    public void enableMotionDetection() {
        motionDetection = true;
        LOGGER.info("Motion detection ENABLED");
    }

    public void disableMotionDetection() {
        motionDetection = false;
        LOGGER.info("Motion detection DISABLED");
    }

    public void lockDoors() {
        doorLocked = true;
        LOGGER.info("All doors LOCKED");
    }

    public void unlockDoors() {
        doorLocked = false;
        LOGGER.info("All doors UNLOCKED");
    }

    public void lockWindows() {
        windowsLocked = true;
        LOGGER.info("All windows LOCKED");
    }

    public void unlockWindows() {
        windowsLocked = false;
        LOGGER.info("All windows UNLOCKED");
    }

    public void activateFullSecurity() {
        armAlarm();
        enableMotionDetection();
        lockDoors();
        lockWindows();
    }

    public void deactivateFullSecurity() {
        disarmAlarm();
        disableMotionDetection();
        unlockDoors();
        unlockWindows();
    }

    public String getStatus() {
        return String.format("Security - Alarm: %s, Motion: %s, Doors: %s, Windows: %s",
                alarmArmed ? "ARMED" : "DISARMED",
                motionDetection ? "ON" : "OFF",
                doorLocked ? "LOCKED" : "UNLOCKED",
                windowsLocked ? "LOCKED" : "UNLOCKED");
    }
}
