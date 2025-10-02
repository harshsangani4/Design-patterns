package com.assignment.designpatterns.structural.decorator;

import java.util.logging.Logger;

public class BasicMessageSender implements MessageSender {
    private static final Logger LOGGER = Logger.getLogger(BasicMessageSender.class.getName());

    @Override
    public void send(String recipient, String message) throws Exception {
        if (recipient == null || recipient.trim().isEmpty()) throw new IllegalArgumentException("recipient required");
        LOGGER.info("Sending message to " + recipient + ": " + message);
    }
}
