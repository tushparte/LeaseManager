package org.example.lease_manager;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class LeaseManagerImplTest {

    private final LeaseManager leaseManager = new LeaseManagerImpl();
    private final String resourceId = "resourceId";

    @Test
    void testAcquire() {
        Optional<Lease> lease = leaseManager.acquire(resourceId, Duration.ofSeconds(30));
        assertTrue(lease.isPresent());
    }

    @Test
    void testDoubleAcquireFails() {
        Optional<Lease> lease = leaseManager.acquire(resourceId, Duration.ofSeconds(5));
        assertTrue(lease.isPresent());

        Optional<Lease> secondLease = leaseManager.acquire(resourceId, Duration.ofSeconds(5));
        assertFalse(secondLease.isPresent());
    }

    @Test
    void testExpiration() throws InterruptedException {
        Optional<Lease> secondLease = leaseManager.acquire(resourceId, Duration.ofSeconds(5));
        assertTrue(secondLease.isPresent());

        // TODO: use awaitility here
        Thread.sleep(5 * 1000L);
        Optional<Lease> thirdLease = leaseManager.acquire(resourceId, Duration.ofSeconds(5));
        assertTrue(thirdLease.isPresent());
    }

    @Test
    void testRelease() {
        Optional<Lease> lease = leaseManager.acquire(resourceId, Duration.ofSeconds(5));
        assertTrue(lease.isPresent());

        Optional<Lease> secondLease = leaseManager.acquire(resourceId, Duration.ofSeconds(5));
        assertFalse(secondLease.isPresent());

        leaseManager.release(resourceId, lease.get().id());
        Optional<Lease> thirdLease = leaseManager.acquire(resourceId, Duration.ofSeconds(5));
        assertTrue(thirdLease.isPresent());
    }
}