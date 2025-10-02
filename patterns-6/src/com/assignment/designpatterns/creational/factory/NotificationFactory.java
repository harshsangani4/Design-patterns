package com.assignment.designpatterns.creational.factory;

public class NotificationFactory {
    public enum Type { EMAIL, SMS }

    public static Notification create(Type type) {
        switch (type) {
            case EMAIL:
                return new EmailNotification();
            case SMS:
                return new SMSNotification();
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}
