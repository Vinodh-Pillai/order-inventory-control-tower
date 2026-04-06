package com.gamestop.order.inventory.controltower.adapter.in.web;

import com.gamestop.order.inventory.controltower.application.config.ConfigurationService;
import com.gamestop.order.inventory.controltower.shared.HealthStatus;
import com.gamestop.order.inventory.controltower.shared.SystemConfiguration;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ConfigurationController {

    private final ConfigurationService configurationService;

    public ConfigurationController(ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    @GetMapping("/configuration")
    public SystemConfiguration getConfiguration() {
        return configurationService.getConfiguration();
    }

    @PutMapping("/configuration")
    @PreAuthorize("hasRole('ADMIN')")
    public SystemConfiguration updateConfiguration(@RequestBody SystemConfiguration configuration) {
        return configurationService.updateConfiguration(configuration);
    }

    @GetMapping("/health")
    public Map<String, HealthStatus> healthAll() {
        return configurationService.health();
    }

    @GetMapping("/health/{component}")
    public HealthStatus healthComponent(@PathVariable String component) {
        return configurationService.health().getOrDefault(component, new HealthStatus(component, "UNKNOWN", "No probe"));
    }
}
