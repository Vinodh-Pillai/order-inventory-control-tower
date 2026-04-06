package com.gamestop.order.inventory.controltower.adapter.out.kafka;

import com.gamestop.order.inventory.controltower.application.inventory.InventoryPorts;
import com.gamestop.order.inventory.controltower.domain.inventory.SyncEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnMissingBean(KafkaSyncPublisherAdapter.class)
public class KafkaSyncPublisherFallbackAdapter implements InventoryPorts.SyncPublisherPort {

    private static final Logger logger = LoggerFactory.getLogger(KafkaSyncPublisherFallbackAdapter.class);

    @Override
    public void publish(SyncEvent event) {
        logger.info("Fallback publisher event={}", event);
    }
}
