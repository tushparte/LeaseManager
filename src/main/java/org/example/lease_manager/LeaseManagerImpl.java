package org.example.lease_manager;

import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class LeaseManagerImpl implements LeaseManager {

    private final Map<String, Lease> leaseStore = new ConcurrentHashMap<>();

    @Override
    public Optional<Lease> acquire(String resourceId, Duration ttl) {
        Lease lease = leaseStore.compute(
            resourceId,
            (key, existing) -> {
                if (existing == null || existing.isExpired()) {
                    return new Lease(resourceId, Duration.ofNanos(System.nanoTime() + ttl.toNanos()));
                }

                return null;
            }
        );

        return Optional.ofNullable(lease);
    }

    @Override
    public void release(String resourceId, String leaseId) {
        leaseStore.computeIfPresent(resourceId, (key, existing) -> {
            if (existing.id().equals(leaseId)) {
                return null;
            }

            return existing;
        });
    }
}
