package com.gamestop.order.inventory.controltower;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class ControlTowerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ControlTowerApplication.class, args);
    }
}
