package com.assignment.designpatterns.structural.facade;

import java.util.logging.Logger;

/**
 * Subsystem class for managing home entertainment
 */
public class EntertainmentSystem {
    private static final Logger LOGGER = Logger.getLogger(EntertainmentSystem.class.getName());
    private boolean tvOn = false;
    private boolean soundSystemOn = false;
    private boolean gamingConsoleOn = false;
    private int volume = 30; // 0-100
    private String currentInput = "TV";

    public void turnOnTV() {
        tvOn = true;
        LOGGER.info("TV turned ON");
    }

    public void turnOffTV() {
        tvOn = false;
        LOGGER.info("TV turned OFF");
    }

    public void turnOnSoundSystem() {
        soundSystemOn = true;
        LOGGER.info("Sound system turned ON");
    }

    public void turnOffSoundSystem() {
        soundSystemOn = false;
        LOGGER.info("Sound system turned OFF");
    }

    public void turnOnGamingConsole() {
        gamingConsoleOn = true;
        LOGGER.info("Gaming console turned ON");
    }

    public void turnOffGamingConsole() {
        gamingConsoleOn = false;
        LOGGER.info("Gaming console turned OFF");
    }

    public void setVolume(int level) {
        if (level < 0 || level > 100) {
            throw new IllegalArgumentException("Volume must be between 0-100");
        }
        this.volume = level;
        LOGGER.info("Volume set to " + level);
    }

    public void setInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input source cannot be empty");
        }
        this.currentInput = input;
        LOGGER.info("Input switched to " + input);
    }

    public void startMovieMode() {
        turnOnTV();
        turnOnSoundSystem();
        setInput("HDMI1");
        setVolume(60);
        LOGGER.info("Movie mode activated");
    }

    public void startGamingMode() {
        turnOnTV();
        turnOnSoundSystem();
        turnOnGamingConsole();
        setInput("HDMI2");
        setVolume(40);
        LOGGER.info("Gaming mode activated");
    }

    public void startMusicMode() {
        turnOffTV();
        turnOnSoundSystem();
        setInput("Bluetooth");
        setVolume(50);
        LOGGER.info("Music mode activated");
    }

    public void turnOffAll() {
        turnOffTV();
        turnOffSoundSystem();
        turnOffGamingConsole();
        LOGGER.info("All entertainment systems turned OFF");
    }

    public String getStatus() {
        return String.format("Entertainment - TV: %s, Sound: %s, Gaming: %s, Volume: %d, Input: %s",
                tvOn ? "ON" : "OFF",
                soundSystemOn ? "ON" : "OFF",
                gamingConsoleOn ? "ON" : "OFF",
                volume,
                currentInput);
    }
}
