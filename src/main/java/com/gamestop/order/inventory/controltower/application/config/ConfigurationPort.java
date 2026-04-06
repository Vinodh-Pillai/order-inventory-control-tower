package com.gamestop.order.inventory.controltower.application.config;

import com.gamestop.order.inventory.controltower.shared.SystemConfiguration;

public interface ConfigurationPort {
    SystemConfiguration get();

    SystemConfiguration update(SystemConfiguration configuration);
}
