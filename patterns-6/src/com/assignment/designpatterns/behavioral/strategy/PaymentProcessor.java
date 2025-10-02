package com.assignment.designpatterns.behavioral.strategy;

import java.util.logging.Logger;

public class PaymentProcessor {
    private PaymentStrategy strategy;
    private static final Logger LOGGER = Logger.getLogger(PaymentProcessor.class.getName());

    public PaymentProcessor(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("strategy required");
        this.strategy = strategy;
    }

    public boolean processPayment(double amount) {
        try {
            return strategy.pay(amount);
        } catch (Exception ex) {
            LOGGER.warning("Payment failed: " + ex.getMessage());
            return false;
        }
    }
}
