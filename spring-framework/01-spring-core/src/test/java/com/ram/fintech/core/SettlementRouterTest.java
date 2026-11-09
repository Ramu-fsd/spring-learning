package com.ram.fintech.core;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SettlementRouterTest {
    @Test
    void selectsLowestCapacityRailThatCanHandleAmount() {
        var router = new SettlementRouter(List.of(
                new SettlementRail("RTGS", new BigDecimal("1000000")),
                new SettlementRail("ACH", new BigDecimal("50000"))));
        assertEquals("S-1 routed to ACH", router.route(new SettlementRequest("S-1", new BigDecimal("1200"))));
    }
}
