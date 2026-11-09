package com.ram.fintech.audit;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import static org.junit.jupiter.api.Assertions.*;

class PaymentAuthorizationTest {
    @Test
    void authorizationServiceIsManagedBySpring() {
        try (var context = new AnnotationConfigApplicationContext(AuditConfiguration.class)) {
            assertEquals("AUTHORIZED", context.getBean(PaymentAuthorizationService.class).authorize("PAY-1"));
        }
    }
}
