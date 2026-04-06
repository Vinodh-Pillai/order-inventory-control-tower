package com.gamestop.order.inventory.controltower.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mock/oci")
public class OpenApiLikeMockController {

    @GetMapping("/inventory/{locationId}")
    public ResponseEntity<Void> inventory(@PathVariable String locationId) {
        return ResponseEntity.ok().build();
    }
}
