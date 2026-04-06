package com.gamestop.order.inventory.controltower.adapter.out.kafka;

import com.gamestop.order.inventory.controltower.application.inventory.InventoryPorts;
import com.gamestop.order.inventory.controltower.domain.inventory.SyncEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnBean(KafkaTemplate.class)
public class KafkaSyncPublisherAdapter implements InventoryPorts.SyncPublisherPort {

    private static final Logger logger = LoggerFactory.getLogger(KafkaSyncPublisherAdapter.class);

    private final KafkaTemplate<String, SyncEvent> kafkaTemplate;
    private final String topic;

    public KafkaSyncPublisherAdapter(KafkaTemplate<String, SyncEvent> kafkaTemplate,
                                     @Value("${controltower.adapters.kafka.topic:inventory.sync}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @Override
    public void publish(SyncEvent event) {
        logger.info("Publishing sync event locationId={} correlationId={} topic={}", event.locationId(), event.correlationId(), topic);
        kafkaTemplate.send(topic, event.locationId(), event);
    }
}
