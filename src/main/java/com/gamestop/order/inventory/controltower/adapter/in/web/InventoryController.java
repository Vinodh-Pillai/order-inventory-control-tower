package com.gamestop.order.inventory.controltower.adapter.in.web;

import com.gamestop.order.inventory.controltower.application.inventory.InventoryReconciliationService;
import com.gamestop.order.inventory.controltower.application.sync.SyncService;
import com.gamestop.order.inventory.controltower.domain.inventory.InventoryLocation;
import com.gamestop.order.inventory.controltower.domain.inventory.ReconciliationResult;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@Validated
public class InventoryController {

    private final InventoryReconciliationService reconciliationService;
    private final SyncService syncService;

    public InventoryController(InventoryReconciliationService reconciliationService, SyncService syncService) {
        this.reconciliationService = reconciliationService;
        this.syncService = syncService;
    }

    @GetMapping("/locations")
    public List<InventoryLocation> listLocations() {
        return reconciliationService.listLocations();
    }

    @GetMapping("/reconciliation")
    public List<ReconciliationResult> allReconciliation() {
        return reconciliationService.reconcileAll();
    }

    @PostMapping("/reconciliation/check")
    public ResponseEntity<ReconciliationResult> checkLocation(@RequestBody CheckLocationRequest request) {
        return reconciliationService.reconcileByLocation(request.locationId())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/reconciliation/{locationId}/sync")
    @PreAuthorize("hasAnyRole('OPERATOR','ADMIN')")
    public ResponseEntity<Map<String, String>> syncLocation(@PathVariable @NotBlank String locationId) {
        syncService.syncLocation(locationId, "manual", "inventory-control-tower");
        return ResponseEntity.accepted().body(Map.of("locationId", locationId, "status", "syncing"));
    }

    @PostMapping("/reconciliation/sync/stale")
    @PreAuthorize("hasAnyRole('OPERATOR','ADMIN')")
    public Map<String, Integer> syncStale() {
        int synced = syncService.syncAllStale("bulk", "inventory-control-tower");
        return Map.of("queued", synced);
    }

    public record CheckLocationRequest(String locationId) {
    }
}
