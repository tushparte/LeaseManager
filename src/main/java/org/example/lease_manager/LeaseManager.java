package org.example.lease_manager;

import java.time.Duration;
import java.util.Optional;

public interface LeaseManager {
    Optional<Lease> acquire(String resourceId, Duration ttl);
    void release(String resourceId, String lockId);
}
