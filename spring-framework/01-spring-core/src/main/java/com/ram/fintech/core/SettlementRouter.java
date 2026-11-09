package com.ram.fintech.core;

import com.ram.fintech.core.SettlementRail;
import com.ram.fintech.core.SettlementRequest;

import java.util.List;

public class SettlementRouter {
    private final List<SettlementRail> rails;

    public SettlementRouter(List<SettlementRail> rails) {
        this.rails = List.copyOf(rails);
    }

    String route(SettlementRequest request) {
        return rails.stream()
                .filter(rail -> request.amount().compareTo(rail.maximumAmount()) <= 0)
                .min((left, right) -> left.maximumAmount().compareTo(right.maximumAmount()))
                .map(rail -> request.settlementId() + " routed to " + rail.name())
                .orElseThrow(() -> new IllegalStateException("No settlement rail supports this amount"));
    }
}
