
package com.example.ecommerce;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StoreController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "application", "ecommerce-platform",
            "message", "Welcome to DevOps E-Commerce",
            "status", "running"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
