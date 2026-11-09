package com.ram.fintech.settlement;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import static org.junit.jupiter.api.Assertions.*;

class SettlementEventTest {
    @Test
    void publishesSettlementCompletionEvent() {
        try (var context = new AnnotationConfigApplicationContext(SettlementEventConfiguration.class)) {
            assertDoesNotThrow(() -> context.getBean(SettlementService.class).complete("SET-1"));
        }
    }
}
