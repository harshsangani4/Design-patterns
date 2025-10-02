package com.assignment.designpatterns.behavioral.strategy;

public interface PaymentStrategy {
    boolean pay(double amount) throws Exception;
}
