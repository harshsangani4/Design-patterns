package com.assignment.designpatterns.behavioral.strategy;

import java.util.logging.Logger;
import com.assignment.designpatterns.util.RetryUtil;

public class CardPaymentStrategy implements PaymentStrategy {
    private static final Logger LOGGER = Logger.getLogger(CardPaymentStrategy.class.getName());
    private final String cardNumber;

    public CardPaymentStrategy(String cardNumber) {
        if (cardNumber == null || cardNumber.trim().isEmpty()) throw new IllegalArgumentException("cardNumber required");
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) throws Exception {
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        return RetryUtil.retry(() -> {
            LOGGER.info("Processing card payment for card=" + mask(cardNumber) + " amount=" + amount);
            // simulate transient errors randomly
            if (Math.random() < 0.2) throw new RuntimeException("network glitch");
            LOGGER.info("Card payment successful");
            return true;
        }, 3, 300);
    }

    private String mask(String s) {
        if (s.length() <= 4) return s;
        return "****-" + s.substring(s.length() - 4);
    }
}
