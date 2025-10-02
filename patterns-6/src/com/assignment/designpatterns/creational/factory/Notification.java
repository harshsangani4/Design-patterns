package com.assignment.designpatterns.creational.factory;

public interface Notification {
    void send(String recipient, String message) throws Exception;
}
