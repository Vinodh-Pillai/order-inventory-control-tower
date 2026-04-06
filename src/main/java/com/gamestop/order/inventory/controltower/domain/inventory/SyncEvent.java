package com.gamestop.order.inventory.controltower.domain.inventory;

import java.time.Instant;

public record SyncEvent(
        String locationId,
        String correlationId,
        Instant timestamp,
        String triggerType,
        String sourceSystem
) {
}
