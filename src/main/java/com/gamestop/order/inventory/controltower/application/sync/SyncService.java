package com.gamestop.order.inventory.controltower.application.sync;

import com.gamestop.order.inventory.controltower.application.inventory.InventoryPorts;
import com.gamestop.order.inventory.controltower.application.inventory.InventoryReconciliationService;
import com.gamestop.order.inventory.controltower.domain.inventory.ReconciliationResult;
import com.gamestop.order.inventory.controltower.domain.inventory.SyncEvent;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class SyncService {

    private final InventoryReconciliationService reconciliationService;
    private final InventoryPorts.SyncPublisherPort syncPublisherPort;
    private final Counter successCounter;
    private final Counter failureCounter;

    public SyncService(
            InventoryReconciliationService reconciliationService,
            InventoryPorts.SyncPublisherPort syncPublisherPort,
            MeterRegistry meterRegistry) {
        this.reconciliationService = reconciliationService;
        this.syncPublisherPort = syncPublisherPort;
        this.successCounter = meterRegistry.counter("controltower.kafka.publish.success");
        this.failureCounter = meterRegistry.counter("controltower.kafka.publish.failure");
    }

    public void syncLocation(String locationId, String triggerType, String sourceSystem) {
        publish(locationId, triggerType, sourceSystem);
    }

    public int syncAllStale(String triggerType, String sourceSystem) {
        List<ReconciliationResult> staleLocations = reconciliationService.reconcileAll().stream()
                .filter(ReconciliationResult::stale)
                .toList();
        staleLocations.forEach(result -> publish(result.locationId(), triggerType, sourceSystem));
        return staleLocations.size();
    }

    private void publish(String locationId, String triggerType, String sourceSystem) {
        try {
            syncPublisherPort.publish(new SyncEvent(
                    locationId,
                    UUID.randomUUID().toString(),
                    Instant.now(),
                    triggerType,
                    sourceSystem));
            successCounter.increment();
        } catch (Exception ex) {
            failureCounter.increment();
            throw ex;
        }
    }
}
