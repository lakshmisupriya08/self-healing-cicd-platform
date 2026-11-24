package com.example.selfhealing;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "UP",
            "application", "self-healing-cicd-platform"
        );
    }

    @GetMapping("/info")
    public Map<String, String> info() {
        return Map.of(
            "application", "self-healing-cicd-platform",
            "version", "1.0.0"
        );
    }
    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "message", "Welcome to Self-Healing CI/CD Platform",
            "status", "Running",
            "version", "1.0.0"
        );
    }
}