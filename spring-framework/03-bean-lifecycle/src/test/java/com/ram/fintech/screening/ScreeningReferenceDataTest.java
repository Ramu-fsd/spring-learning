package com.ram.fintech.screening;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import static org.junit.jupiter.api.Assertions.*;

class ScreeningReferenceDataTest {
    @Test
    void initializesReferenceDataWhenContextStarts() {
        try (var context = new AnnotationConfigApplicationContext(ScreeningConfiguration.class)) {
            assertTrue(context.getBean(ScreeningReferenceData.class).contains("ENTITY-42"));
        }
    }
}
