package com.ram.fintech.ai.structured;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai/payments")
public class PaymentAnalysisController {
    private final PaymentAnalysisService service;

    public PaymentAnalysisController(PaymentAnalysisService service) {
        this.service = service;
    }

    @PostMapping("/explain")
    public PaymentExplanation explain(@RequestBody AnalysisRequest request) {
        return service.explain(request.description());
    }

    public record AnalysisRequest(String description) {}
}
