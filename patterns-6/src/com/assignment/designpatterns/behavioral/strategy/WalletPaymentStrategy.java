package com.assignment.designpatterns.behavioral.strategy;

import java.util.logging.Logger;

public class WalletPaymentStrategy implements PaymentStrategy {
    private static final Logger LOGGER = Logger.getLogger(WalletPaymentStrategy.class.getName());
    private double balance;

    public WalletPaymentStrategy(double initialBalance) {
        if (initialBalance < 0) throw new IllegalArgumentException("initialBalance >= 0");
        this.balance = initialBalance;
    }

    @Override
    public synchronized boolean pay(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        if (balance < amount) {
            LOGGER.warning("Insufficient wallet balance");
            return false;
        }
        balance -= amount;
        LOGGER.info("Wallet payment successful, remaining balance=" + balance);
        return true;
    }
}
