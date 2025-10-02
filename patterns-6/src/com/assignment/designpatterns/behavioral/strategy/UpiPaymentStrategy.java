package com.assignment.designpatterns.behavioral.strategy;

import java.util.logging.Logger;

public class UpiPaymentStrategy implements PaymentStrategy {
    private static final Logger LOGGER = Logger.getLogger(UpiPaymentStrategy.class.getName());
    private final String upiId;

    public UpiPaymentStrategy(String upiId) {
        if (upiId == null || upiId.trim().isEmpty()) throw new IllegalArgumentException("upiId required");
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) throws Exception {
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        LOGGER.info("Processing UPI payment for " + upiId + " amount=" + amount);
        // assume success
        LOGGER.info("UPI payment successful");
        return true;
    }
}
