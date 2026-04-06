package com.gamestop.order.inventory.controltower.application.sync;

import com.gamestop.order.inventory.controltower.domain.inventory.ComparisonStrategy;
import com.gamestop.order.inventory.controltower.domain.inventory.InventoryStatus;
import com.gamestop.order.inventory.controltower.domain.inventory.ReconciliationResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;

@Component
public class TimestampComparisonStrategy implements ComparisonStrategy {

    private final long thresholdMinutes;

    public TimestampComparisonStrategy(@Value("${controltower.sync.threshold-minutes:15}") long thresholdMinutes) {
        this.thresholdMinutes = thresholdMinutes;
    }

    @Override
    public ReconciliationResult compare(String locationId, Instant oracleLastUpdated, Instant ociLastSynced) {
        long lagMinutes = 0;
        if (oracleLastUpdated != null && ociLastSynced != null) {
            lagMinutes = Math.max(0, Duration.between(ociLastSynced, oracleLastUpdated).toMinutes());
        }

        boolean stale = oracleLastUpdated != null
                && Duration.between(oracleLastUpdated, Instant.now()).toMinutes() > thresholdMinutes
                && (ociLastSynced == null || oracleLastUpdated.isAfter(ociLastSynced));

        InventoryStatus status = stale ? InventoryStatus.STALE : InventoryStatus.SYNCED;

        return new ReconciliationResult(locationId, stale, lagMinutes, oracleLastUpdated, ociLastSynced, status);
    }
}
