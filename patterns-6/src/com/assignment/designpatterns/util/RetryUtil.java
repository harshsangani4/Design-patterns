package com.assignment.designpatterns.util;

import java.util.concurrent.Callable;
import java.util.logging.Logger;

public class RetryUtil {
    private static final Logger LOGGER = Logger.getLogger(RetryUtil.class.getName());

    public static <T> T retry(Callable<T> action, int maxAttempts, long baseDelayMillis) throws Exception {
        if (action == null) throw new IllegalArgumentException("action required");
        if (maxAttempts <= 0) throw new IllegalArgumentException("maxAttempts > 0");

        int attempt = 0;
        while (true) {
            attempt++;
            try {
                return action.call();
            } catch (Exception ex) {
                LOGGER.warning("Attempt " + attempt + " failed: " + ex.getMessage());
                if (attempt >= maxAttempts) throw ex;
                long delay = baseDelayMillis * attempt;
                Thread.sleep(delay);
            }
        }
    }
}
