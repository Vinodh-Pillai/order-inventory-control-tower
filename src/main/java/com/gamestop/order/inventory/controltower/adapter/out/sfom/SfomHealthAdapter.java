package com.gamestop.order.inventory.controltower.adapter.out.sfom;

import com.gamestop.order.inventory.controltower.application.config.HealthPort;
import com.gamestop.order.inventory.controltower.shared.HealthStatus;
import org.springframework.stereotype.Component;

@Component("sfom")
public class SfomHealthAdapter implements HealthPort {
    @Override
    public HealthStatus health() {
        return new HealthStatus("sfom", "UP", "SDK initialized");
    }
}
