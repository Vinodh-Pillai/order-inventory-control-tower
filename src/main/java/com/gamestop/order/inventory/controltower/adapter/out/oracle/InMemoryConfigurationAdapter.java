package com.gamestop.order.inventory.controltower.adapter.out.oracle;

import com.gamestop.order.inventory.controltower.application.config.ConfigurationPort;
import com.gamestop.order.inventory.controltower.shared.SystemConfiguration;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

@Component
public class InMemoryConfigurationAdapter implements ConfigurationPort {

    private final AtomicReference<SystemConfiguration> storage = new AtomicReference<>(new SystemConfiguration(
            new SystemConfiguration.Endpoint("jdbc:oracle:thin:@//oracle:1521/ORCL", "oracle_user", null),
            new SystemConfiguration.Endpoint("https://oci.example.com", "oci_user", null),
            new SystemConfiguration.Endpoint("https://sfom.example.com", "sfom_user", null),
            new SystemConfiguration.Endpoint("kafka:9092", null, "inventory.sync"),
            15,
            Map.of("syncEnabled", true, "detailedTracing", false)
    ));

    @Override
    public SystemConfiguration get() {
        return storage.get();
    }

    @Override
    public SystemConfiguration update(SystemConfiguration configuration) {
        storage.set(configuration);
        return storage.get();
    }
}
