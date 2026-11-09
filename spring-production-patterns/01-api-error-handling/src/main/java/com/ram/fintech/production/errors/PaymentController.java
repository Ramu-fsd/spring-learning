package com.ram.fintech.production.errors;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public PaymentRequest submit(@Valid @RequestBody PaymentRequest request) {
        return request;
    }
}
