package com.ram.fintech.production.observability;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class OperationsController {
    @GetMapping("/api/operations/status")
    public Map<String, String> status() {
        return Map.of("service", "payment-settlement", "status", "operational");
    }
}
