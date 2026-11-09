package com.ram.fintech.integration.gateway;


import org.springframework.web.bind.annotation.*;
@RestController
public class PaymentController {
    private final PaymentProcessingGateway gateway;
    public PaymentController(PaymentProcessingGateway gateway) { this.gateway = gateway; }
    @GetMapping("/api/payments/{reference}/submit")
    public String submit(@PathVariable String reference) { return gateway.submit(reference); }
}
