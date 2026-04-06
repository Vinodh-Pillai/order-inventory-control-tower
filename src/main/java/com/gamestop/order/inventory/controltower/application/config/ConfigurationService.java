package com.gamestop.order.inventory.controltower.application.config;

import com.gamestop.order.inventory.controltower.shared.HealthStatus;
import com.gamestop.order.inventory.controltower.shared.SystemConfiguration;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ConfigurationService {

    private final ConfigurationPort configurationPort;
    private final Map<String, HealthPort> healthPorts;

    public ConfigurationService(ConfigurationPort configurationPort, Map<String, HealthPort> healthPorts) {
        this.configurationPort = configurationPort;
        this.healthPorts = healthPorts;
    }

    public SystemConfiguration getConfiguration() {
        return configurationPort.get();
    }

    public SystemConfiguration updateConfiguration(SystemConfiguration configuration) {
        return configurationPort.update(configuration);
    }

    public Map<String, HealthStatus> health() {
        return healthPorts.entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().health()));
    }
}
