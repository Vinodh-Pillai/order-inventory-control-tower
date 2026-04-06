package com.gamestop.order.inventory.controltower.adapter.out.oracle;

import com.gamestop.order.inventory.controltower.application.inventory.InventoryPorts;
import com.gamestop.order.inventory.controltower.domain.inventory.InventoryLocation;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Component
public class OracleInventoryAdapter implements InventoryPorts.OracleInventoryPort {

    private final List<InventoryLocation> seedLocations = List.of(
            new InventoryLocation("LOC-100", "Dallas DC", Instant.now().minusSeconds(1800)),
            new InventoryLocation("LOC-200", "Phoenix DC", Instant.now().minusSeconds(240)),
            new InventoryLocation("LOC-300", "Atlanta DC", Instant.now().minusSeconds(1200))
    );

    @Override
    public List<InventoryLocation> findAllLocations() {
        return seedLocations;
    }

    @Override
    public Optional<InventoryLocation> findLocationById(String locationId) {
        return seedLocations.stream().filter(location -> location.locationId().equals(locationId)).findFirst();
    }
}
