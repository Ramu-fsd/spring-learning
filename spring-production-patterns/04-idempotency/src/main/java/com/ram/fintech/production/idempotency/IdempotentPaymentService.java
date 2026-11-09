package com.ram.fintech.production.idempotency;


import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class IdempotentPaymentService {
    private final ConcurrentMap<String, PaymentResult> results = new ConcurrentHashMap<>();

    public PaymentResult submit(String idempotencyKey, PaymentCommand command) {
        return results.computeIfAbsent(idempotencyKey, key ->
                new PaymentResult("PAY-" + UUID.randomUUID(), "ACCEPTED", Instant.now()));
    }
}
