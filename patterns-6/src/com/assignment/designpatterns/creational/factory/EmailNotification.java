package com.assignment.designpatterns.creational.factory;

import java.util.logging.Logger;

public class EmailNotification implements Notification {
    private static final Logger LOGGER = Logger.getLogger(EmailNotification.class.getName());

    @Override
    public void send(String recipient, String message) throws Exception {
        if (recipient == null || recipient.trim().isEmpty()) throw new IllegalArgumentException("recipient required");
        // Simulate sending email (in real app integrate SMTP)
        LOGGER.info("Email sent to " + recipient + ": " + message);
    }
}
