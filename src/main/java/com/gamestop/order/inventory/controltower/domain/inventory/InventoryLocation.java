package com.gamestop.order.inventory.controltower.domain.inventory;

import java.time.Instant;

public record InventoryLocation(String locationId, String name, Instant oracleLastUpdated) {
}
