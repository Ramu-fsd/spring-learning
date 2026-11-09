package com.ram.fintech.risk;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import static org.junit.jupiter.api.Assertions.*;

class PaymentRiskAssessmentTest {
    @Test
    void injectsPolicyThroughConstructor() {
        try (var context = new AnnotationConfigApplicationContext(RiskConfiguration.class)) {
            assertEquals("PAY-1 risk=LOW", context.getBean(PaymentRiskAssessment.class)
                    .assess(new Payment("PAY-1", new java.math.BigDecimal("100.00"), "INR")));
        }
    }
}
