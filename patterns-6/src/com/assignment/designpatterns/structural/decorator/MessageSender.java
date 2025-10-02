package com.assignment.designpatterns.structural.decorator;

public interface MessageSender {
    void send(String recipient, String message) throws Exception;
}
