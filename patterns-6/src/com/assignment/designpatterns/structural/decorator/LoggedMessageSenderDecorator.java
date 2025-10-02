package com.assignment.designpatterns.structural.decorator;

import java.util.logging.Logger;

public class LoggedMessageSenderDecorator extends MessageSenderDecorator {
    private static final Logger LOGGER = Logger.getLogger(LoggedMessageSenderDecorator.class.getName());

    public LoggedMessageSenderDecorator(MessageSender inner) {
        super(inner);
    }

    @Override
    public void send(String recipient, String message) throws Exception {
        LOGGER.info("[Audit] About to send message to " + recipient + ": length=" + (message == null ? 0 : message.length()));
        inner.send(recipient, message);
        LOGGER.info("[Audit] Message sent to " + recipient);
    }
}
