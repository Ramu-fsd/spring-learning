package com.ram.fintech.production.errors;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record PaymentRequest(
    @NotBlank @Size(max = 40) String reference,
    @Positive BigDecimal amount,
    @NotBlank @Size(min = 3, max = 3) String currency
) {}
