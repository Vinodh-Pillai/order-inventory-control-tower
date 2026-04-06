package com.gamestop.order.inventory.controltower.application.inventory;

import com.gamestop.order.inventory.controltower.domain.inventory.InventoryLocation;
import com.gamestop.order.inventory.controltower.domain.inventory.SyncEvent;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public final class InventoryPorts {

    private InventoryPorts() {
    }

    public interface OracleInventoryPort {
        List<InventoryLocation> findAllLocations();

        Optional<InventoryLocation> findLocationById(String locationId);
    }

    public interface OciInventoryPort {
        Optional<Instant> fetchLastSyncedAt(String locationId);
    }

    public interface SyncPublisherPort {
        void publish(SyncEvent event);
    }
}
