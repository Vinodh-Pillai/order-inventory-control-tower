package com.gamestop.order.inventory.controltower.domain.order;

import java.time.Instant;

public record LifecycleEvent(LifecycleStage stage, Instant at, String details) {
}
