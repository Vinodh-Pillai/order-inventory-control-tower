package com.gamestop.order.inventory.controltower.domain.order;

public enum LifecycleStage {
    CREATED,
    ALLOCATED,
    RELEASED,
    FULFILLED,
    SHIPPED,
    CANCELLED,
    FAILED
}
