package com.ram.fintech.production.idempotency;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record PaymentCommand(
    @NotBlank String debtorAccount,
    @NotBlank String creditorAccount,
    @Positive BigDecimal amount
) {}
