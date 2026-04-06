package com.gamestop.order.inventory.controltower.shared;

import java.util.Map;

public record SystemConfiguration(
        Endpoint oracle,
        Endpoint oci,
        Endpoint sfom,
        Endpoint kafka,
        long syncThresholdMinutes,
        Map<String, Boolean> featureToggles
) {
    public record Endpoint(String url, String username, String topic) {
    }
}
