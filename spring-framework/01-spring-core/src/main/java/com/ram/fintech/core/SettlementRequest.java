package com.ram.fintech.core;

import java.math.BigDecimal;

public record SettlementRequest(String settlementId, BigDecimal amount) {
    public SettlementRequest {
        if (settlementId == null || settlementId.isBlank()) throw new IllegalArgumentException("settlementId is required");
        if (amount == null || amount.signum() <= 0) throw new IllegalArgumentException("amount must be positive");
    }
}
