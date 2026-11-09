package com.ram.fintech.resilience;


import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Service;

@Service
public class SettlementRailService {
    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    public SettlementRailService(CircuitBreakerFactory<?, ?> circuitBreakerFactory) {
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public String submit(String transactionId, boolean simulateFailure) {
        return circuitBreakerFactory.create("settlementRail").run(
                () -> callRail(transactionId, simulateFailure),
                throwable -> "QUEUED_FOR_RETRY:" + transactionId);
    }

    private String callRail(String transactionId, boolean simulateFailure) {
        if (simulateFailure) {
            throw new IllegalStateException("Settlement rail unavailable");
        }
        return "ACCEPTED:" + transactionId;
    }
}
