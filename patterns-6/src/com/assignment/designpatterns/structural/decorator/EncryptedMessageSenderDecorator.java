package com.assignment.designpatterns.structural.decorator;

import java.util.logging.Logger;

public class EncryptedMessageSenderDecorator extends MessageSenderDecorator {
    private static final Logger LOGGER = Logger.getLogger(EncryptedMessageSenderDecorator.class.getName());

    public EncryptedMessageSenderDecorator(MessageSender inner) {
        super(inner);
    }

    @Override
    public void send(String recipient, String message) throws Exception {
        String encrypted = encrypt(message);
        LOGGER.fine("Encrypted message");
        inner.send(recipient, encrypted);
    }

    private String encrypt(String message) {
        // Simple reversible toy 'encryption' for demo (DO NOT USE IN PROD)
        StringBuilder sb = new StringBuilder();
        for (char c : message.toCharArray()) sb.append((char)(c + 3));
        return sb.toString();
    }
}
