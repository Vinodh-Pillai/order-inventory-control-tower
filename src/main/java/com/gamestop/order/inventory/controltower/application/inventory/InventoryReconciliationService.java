package com.gamestop.order.inventory.controltower.application.inventory;

import com.gamestop.order.inventory.controltower.domain.inventory.ComparisonStrategy;
import com.gamestop.order.inventory.controltower.domain.inventory.InventoryLocation;
import com.gamestop.order.inventory.controltower.domain.inventory.ReconciliationResult;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryReconciliationService {

    private final InventoryPorts.OracleInventoryPort oracleInventoryPort;
    private final InventoryPorts.OciInventoryPort ociInventoryPort;
    private final ComparisonStrategy comparisonStrategy;
    private final MeterRegistry meterRegistry;

    public InventoryReconciliationService(
            InventoryPorts.OracleInventoryPort oracleInventoryPort,
            InventoryPorts.OciInventoryPort ociInventoryPort,
            ComparisonStrategy comparisonStrategy,
            MeterRegistry meterRegistry) {
        this.oracleInventoryPort = oracleInventoryPort;
        this.ociInventoryPort = ociInventoryPort;
        this.comparisonStrategy = comparisonStrategy;
        this.meterRegistry = meterRegistry;
    }

    public List<InventoryLocation> listLocations() {
        return oracleInventoryPort.findAllLocations();
    }

    public List<ReconciliationResult> reconcileAll() {
        Timer.Sample sample = Timer.start(meterRegistry);
        List<ReconciliationResult> results = oracleInventoryPort.findAllLocations().stream()
                .map(this::reconcileLocation)
                .toList();
        sample.stop(meterRegistry.timer("controltower.reconciliation.latency"));
        return results;
    }

    public Optional<ReconciliationResult> reconcileByLocation(String locationId) {
        return oracleInventoryPort.findLocationById(locationId)
                .map(this::reconcileLocation);
    }

    private ReconciliationResult reconcileLocation(InventoryLocation location) {
        return comparisonStrategy.compare(
                location.locationId(),
                location.oracleLastUpdated(),
                ociInventoryPort.fetchLastSyncedAt(location.locationId()).orElse(null)
        );
    }
}
