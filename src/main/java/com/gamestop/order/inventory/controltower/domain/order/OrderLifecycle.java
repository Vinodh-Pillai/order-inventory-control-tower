package com.gamestop.order.inventory.controltower.domain.order;

import java.util.List;

public record OrderLifecycle(
        String orderNumber,
        String status,
        List<FulfillmentOrder> fulfillmentOrders
) {
}
