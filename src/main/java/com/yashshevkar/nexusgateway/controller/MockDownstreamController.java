package com.yashshevkar.nexusgateway.controller;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mock")
public class MockDownstreamController {

    @GetMapping("/orders/health")
    public Map<String, Object> ordersHealth(@RequestParam(defaultValue = "standard") String tier) {
        return Map.of(
            "service", "orders-service",
            "status", "UP",
            "tier", tier,
            "timestamp", Instant.now().toString()
        );
    }

    @GetMapping("/payments/health")
    public Map<String, Object> paymentsHealth() {
        return Map.of(
            "service", "payments-service",
            "status", "UP",
            "timestamp", Instant.now().toString()
        );
    }
}
