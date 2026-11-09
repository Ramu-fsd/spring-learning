package com.ram.fintech.integration.transform;


import org.springframework.web.bind.annotation.*;
@RestController
public class PaymentController {
    private final PaymentNormalizationGateway gateway;
    public PaymentController(PaymentNormalizationGateway gateway) { this.gateway = gateway; }
    @GetMapping("/api/payments/normalize")
    public String normalize(@RequestParam String instruction) {
        String result = gateway.normalize(instruction);
        return result == null ? "FILTERED" : result;
    }
}
