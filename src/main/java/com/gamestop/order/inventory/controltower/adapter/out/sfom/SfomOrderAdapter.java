package com.gamestop.order.inventory.controltower.adapter.out.sfom;

import com.gamestop.order.inventory.controltower.application.order.OrderQueryPort;
import com.gamestop.order.inventory.controltower.domain.order.FulfillmentOrder;
import com.gamestop.order.inventory.controltower.domain.order.LifecycleEvent;
import com.gamestop.order.inventory.controltower.domain.order.LifecycleStage;
import com.gamestop.order.inventory.controltower.domain.order.OrderLifecycle;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Component
public class SfomOrderAdapter implements OrderQueryPort {

    @Override
    public Optional<OrderLifecycle> findByOrderNumber(String orderNumber) {
        return Optional.of(sample(orderNumber, "FO-9001"));
    }

    @Override
    public Optional<OrderLifecycle> findByFulfillmentOrderNumber(String fulfillmentOrderNumber) {
        return Optional.of(sample("ORDER-7001", fulfillmentOrderNumber));
    }

    private OrderLifecycle sample(String orderNumber, String foNumber) {
        List<LifecycleEvent> events = List.of(
                new LifecycleEvent(LifecycleStage.CREATED, Instant.now().minusSeconds(7200), "Order created"),
                new LifecycleEvent(LifecycleStage.ALLOCATED, Instant.now().minusSeconds(5400), "Inventory allocated"),
                new LifecycleEvent(LifecycleStage.RELEASED, Instant.now().minusSeconds(3600), "Released to warehouse"),
                new LifecycleEvent(LifecycleStage.FULFILLED, Instant.now().minusSeconds(2400), "Packed"),
                new LifecycleEvent(LifecycleStage.SHIPPED, Instant.now().minusSeconds(1200), "Carrier accepted")
        );

        return new OrderLifecycle(orderNumber, "SHIPPED", List.of(new FulfillmentOrder(foNumber, "SHIPPED", events)));
    }
}
