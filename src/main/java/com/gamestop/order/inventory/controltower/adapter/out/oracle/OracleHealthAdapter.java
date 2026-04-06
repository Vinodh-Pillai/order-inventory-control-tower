package com.gamestop.order.inventory.controltower.adapter.out.oracle;

import com.gamestop.order.inventory.controltower.application.config.HealthPort;
import com.gamestop.order.inventory.controltower.shared.HealthStatus;
import org.springframework.stereotype.Component;

@Component("oracle")
public class OracleHealthAdapter implements HealthPort {
    @Override
    public HealthStatus health() {
        return new HealthStatus("oracle", "UP", "Connectivity OK");
    }
}
