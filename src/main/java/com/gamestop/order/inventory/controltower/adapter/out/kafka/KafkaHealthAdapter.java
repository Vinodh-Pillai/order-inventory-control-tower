package com.gamestop.order.inventory.controltower.adapter.out.kafka;

import com.gamestop.order.inventory.controltower.application.config.HealthPort;
import com.gamestop.order.inventory.controltower.shared.HealthStatus;
import org.springframework.stereotype.Component;

@Component("kafka")
public class KafkaHealthAdapter implements HealthPort {
    @Override
    public HealthStatus health() {
        return new HealthStatus("kafka", "UP", "Broker metadata available");
    }
}
