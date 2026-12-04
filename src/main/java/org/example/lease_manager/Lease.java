package org.example.lease_manager;

import java.time.Duration;

public record Lease(String id, Duration ttl) {
    public boolean isExpired() {
        var currentTime = Duration.ofNanos(System.nanoTime());
        return currentTime.compareTo(ttl) >= 0;
    }
}
