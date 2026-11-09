package com.ram.fintech.configclient;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ConfigurationController {
    private final String message;
    private final String currency;
    private final int cutoffHour;

    public ConfigurationController(
            @Value("${service.message:Local fallback configuration}") String message,
            @Value("${payment.settlement.currency:INR}") String currency,
            @Value("${payment.settlement.cutoff-hour:17}") int cutoffHour) {
        this.message = message;
        this.currency = currency;
        this.cutoffHour = cutoffHour;
    }

    @GetMapping("/api/config")
    public Map<String, Object> configuration() {
        return Map.of("message", message, "currency", currency, "cutoffHour", cutoffHour);
    }
}
