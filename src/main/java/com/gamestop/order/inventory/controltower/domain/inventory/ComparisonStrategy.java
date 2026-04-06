package com.gamestop.order.inventory.controltower.domain.inventory;

import java.time.Instant;

public interface ComparisonStrategy {
    ReconciliationResult compare(String locationId, Instant oracleLastUpdated, Instant ociLastSynced);
}
