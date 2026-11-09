package com.ram.fintech.production.observability;


import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class SettlementHealthIndicator implements HealthIndicator {
    @Override
    public Health health() {
        // Replace this synthetic check with a bounded dependency probe.
        return Health.up()
                .withDetail("settlementRail", "reachable")
                .withDetail("mode", "demonstration")
                .build();
    }
}
