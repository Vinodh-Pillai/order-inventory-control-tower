package com.gamestop.order.inventory.controltower.domain.inventory;

import java.time.Instant;

public record ReconciliationResult(
        String locationId,
        boolean stale,
        long lagMinutes,
        Instant oracleLastUpdated,
        Instant ociLastSynced,
        InventoryStatus status
) {
}
