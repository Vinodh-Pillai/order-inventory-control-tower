package com.gamestop.order.inventory.controltower.adapter.in.web;

import com.gamestop.order.inventory.controltower.application.order.OrderQueryService;
import com.gamestop.order.inventory.controltower.domain.order.OrderLifecycle;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderQueryService orderQueryService;

    public OrderController(OrderQueryService orderQueryService) {
        this.orderQueryService = orderQueryService;
    }

    @GetMapping("/query")
    public ResponseEntity<OrderLifecycle> query(
            @RequestParam(required = false) String orderNumber,
            @RequestParam(required = false) String fulfillmentOrder) {
        if (orderNumber != null) {
            return orderQueryService.findByOrderNumber(orderNumber)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        }
        if (fulfillmentOrder != null) {
            return orderQueryService.findByFulfillmentOrderNumber(fulfillmentOrder)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/{orderNumber}")
    public ResponseEntity<OrderLifecycle> byOrder(@PathVariable String orderNumber) {
        return orderQueryService.findByOrderNumber(orderNumber)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/fulfillment/{foNumber}")
    public ResponseEntity<OrderLifecycle> byFulfillmentOrder(@PathVariable String foNumber) {
        return orderQueryService.findByFulfillmentOrderNumber(foNumber)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
