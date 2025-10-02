package com.assignment.designpatterns.structural.decorator;

public abstract class MessageSenderDecorator implements MessageSender {
    protected final MessageSender inner;

    protected MessageSenderDecorator(MessageSender inner) {
        if (inner == null) throw new IllegalArgumentException("inner sender required");
        this.inner = inner;
    }
}
