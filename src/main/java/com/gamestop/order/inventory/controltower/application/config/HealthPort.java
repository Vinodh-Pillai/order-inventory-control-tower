package com.gamestop.order.inventory.controltower.application.config;

import com.gamestop.order.inventory.controltower.shared.HealthStatus;

public interface HealthPort {
    HealthStatus health();
}
