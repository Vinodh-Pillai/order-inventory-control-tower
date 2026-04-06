package com.gamestop.order.inventory.controltower.domain.order;

import java.util.List;

public record FulfillmentOrder(String fulfillmentOrderNumber, String status, List<LifecycleEvent> events) {
}
