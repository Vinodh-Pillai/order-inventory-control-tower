package com.gamestop.order.inventory.controltower.application.inventory;

import com.gamestop.order.inventory.controltower.application.sync.TimestampComparisonStrategy;
import com.gamestop.order.inventory.controltower.domain.inventory.InventoryLocation;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class InventoryReconciliationServiceTest {

    @Test
    void marksLocationAsStaleWhenOlderThanThreshold() {
        InventoryPorts.OracleInventoryPort oracle = new InventoryPorts.OracleInventoryPort() {
            @Override
            public List<InventoryLocation> findAllLocations() {
                return List.of(new InventoryLocation("LOC-1", "DC", Instant.now().minusSeconds(3600)));
            }

            @Override
            public Optional<InventoryLocation> findLocationById(String locationId) {
                return Optional.of(new InventoryLocation("LOC-1", "DC", Instant.now().minusSeconds(3600)));
            }
        };

        InventoryPorts.OciInventoryPort oci = locationId -> Optional.of(Instant.now().minusSeconds(7200));

        InventoryReconciliationService service = new InventoryReconciliationService(
                oracle,
                oci,
                new TimestampComparisonStrategy(15),
                new SimpleMeterRegistry());

        assertThat(service.reconcileAll()).hasSize(1);
        assertThat(service.reconcileAll().get(0).stale()).isTrue();
    }
}
