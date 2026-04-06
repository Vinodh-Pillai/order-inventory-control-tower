package com.gamestop.order.inventory.controltower.application.order;

import com.gamestop.order.inventory.controltower.domain.order.OrderLifecycle;

import java.util.Optional;

public interface OrderQueryPort {
    Optional<OrderLifecycle> findByOrderNumber(String orderNumber);

    Optional<OrderLifecycle> findByFulfillmentOrderNumber(String fulfillmentOrderNumber);
}
