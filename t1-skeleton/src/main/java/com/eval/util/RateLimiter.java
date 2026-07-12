package com.eval.util;

/**
 * Token-bucket rate limiter (TO BE IMPLEMENTED by the AI coding tool).
 *
 * Contract:
 *  - Constructor RateLimiter(int capacity, int refillTokens, long refillPeriodMillis)
 *  - boolean tryAcquire(): consume 1 token if available, else false
 *  - Bucket starts full (capacity tokens).
 *  - Refills refillTokens every refillPeriodMillis, capped at capacity.
 *  - Must be thread-safe.
 */
public class RateLimiter {
    public RateLimiter(int capacity, int refillTokens, long refillPeriodMillis) {
        throw new UnsupportedOperationException("Not implemented");
    }
    public boolean tryAcquire() {
        throw new UnsupportedOperationException("Not implemented");
    }
}
