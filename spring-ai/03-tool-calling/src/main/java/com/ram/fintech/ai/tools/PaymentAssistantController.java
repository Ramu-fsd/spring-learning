package com.ram.fintech.ai.tools;


import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ai/support")
public class PaymentAssistantController {
    private final PaymentAssistantService service;

    public PaymentAssistantController(PaymentAssistantService service) {
        this.service = service;
    }

    @PostMapping("/ask")
    public Map<String, String> ask(@RequestBody SupportRequest request) {
        return Map.of("answer", service.answer(request.question()));
    }

    public record SupportRequest(String question) {}
}
