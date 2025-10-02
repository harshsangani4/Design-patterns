package com.assignment.designpatterns.creational.factory;

import java.util.logging.Logger;

public class SMSNotification implements Notification {
    private static final Logger LOGGER = Logger.getLogger(SMSNotification.class.getName());

    @Override
    public void send(String recipient, String message) throws Exception {
        if (recipient == null || recipient.trim().isEmpty()) throw new IllegalArgumentException("recipient required");
        // Simulate sending SMS
        LOGGER.info("SMS sent to " + recipient + ": " + message);
    }
}
