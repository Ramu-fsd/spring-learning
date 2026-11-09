package com.ram.fintech.production.idempotency;


import java.time.Instant;

public record PaymentResult(String paymentId, String status, Instant acceptedAt) {}
