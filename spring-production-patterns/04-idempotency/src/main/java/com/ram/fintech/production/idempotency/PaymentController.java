package com.ram.fintech.production.idempotency;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final IdempotentPaymentService service;
    public PaymentController(IdempotentPaymentService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public PaymentResult submit(
            @RequestHeader("Idempotency-Key") String key,
            @Valid @RequestBody PaymentCommand command) {
        return service.submit(key, command);
    }
}
