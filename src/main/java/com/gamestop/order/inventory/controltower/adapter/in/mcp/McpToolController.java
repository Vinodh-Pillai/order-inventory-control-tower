package com.gamestop.order.inventory.controltower.adapter.in.mcp;

import com.gamestop.order.inventory.controltower.application.inventory.InventoryReconciliationService;
import com.gamestop.order.inventory.controltower.application.order.OrderQueryService;
import com.gamestop.order.inventory.controltower.application.sync.SyncService;
import com.gamestop.order.inventory.controltower.domain.inventory.ReconciliationResult;
import com.gamestop.order.inventory.controltower.domain.order.OrderLifecycle;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mcp/tools")
public class McpToolController {

    private final InventoryReconciliationService inventoryService;
    private final SyncService syncService;
    private final OrderQueryService orderQueryService;

    public McpToolController(InventoryReconciliationService inventoryService,
                             SyncService syncService,
                             OrderQueryService orderQueryService) {
        this.inventoryService = inventoryService;
        this.syncService = syncService;
        this.orderQueryService = orderQueryService;
    }

    @GetMapping("/inventory.list_locations")
    public Object listLocations() {
        return inventoryService.listLocations();
    }

    @PostMapping("/inventory.check_location")
    public ResponseEntity<ReconciliationResult> checkLocation(@RequestBody LocationRequest request) {
        return inventoryService.reconcileByLocation(request.locationId())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/inventory.sync_location")
    public void syncLocation(@RequestBody LocationRequest request) {
        syncService.syncLocation(request.locationId(), "mcp", "mcp-tool");
    }

    @GetMapping("/inventory.list_stale")
    public List<ReconciliationResult> stale() {
        return inventoryService.reconcileAll().stream().filter(ReconciliationResult::stale).toList();
    }

    @GetMapping("/orders.find_by_order_number")
    public ResponseEntity<OrderLifecycle> byOrder(@RequestParam String orderNumber) {
        return orderQueryService.findByOrderNumber(orderNumber)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/orders.find_by_fulfillment_order")
    public ResponseEntity<OrderLifecycle> byFo(@RequestParam String fulfillmentOrder) {
        return orderQueryService.findByFulfillmentOrderNumber(fulfillmentOrder)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/orders.get_lifecycle")
    public ResponseEntity<OrderLifecycle> lifecycle(@RequestParam String orderNumber) {
        return byOrder(orderNumber);
    }

    public record LocationRequest(String locationId) {
    }
}
