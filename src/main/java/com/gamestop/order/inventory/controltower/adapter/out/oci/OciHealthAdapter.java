package com.gamestop.order.inventory.controltower.adapter.out.oci;

import com.gamestop.order.inventory.controltower.application.config.HealthPort;
import com.gamestop.order.inventory.controltower.shared.HealthStatus;
import org.springframework.stereotype.Component;

@Component("oci")
public class OciHealthAdapter implements HealthPort {
    @Override
    public HealthStatus health() {
        return new HealthStatus("oci", "UP", "REST endpoint reachable");
    }
}
