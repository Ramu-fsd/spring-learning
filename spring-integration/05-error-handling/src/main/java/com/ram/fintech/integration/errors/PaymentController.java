package com.ram.fintech.integration.errors;


import org.springframework.web.bind.annotation.*;
@RestController
public class PaymentController {
    private final PaymentProcessingService service;
    public PaymentController(PaymentProcessingService service) { this.service = service; }
    @GetMapping("/api/payments/process")
    public String process(@RequestParam String reference) { return service.process(reference); }
}
