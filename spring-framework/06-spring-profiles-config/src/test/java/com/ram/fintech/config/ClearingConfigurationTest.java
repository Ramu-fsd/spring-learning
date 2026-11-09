package com.ram.fintech.config;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import static org.junit.jupiter.api.Assertions.*;

class ClearingConfigurationTest {
    @Test
    void readsClearingEndpointFromPropertySource() {
        try (var context = new AnnotationConfigApplicationContext(ClearingConfiguration.class)) {
            ClearingEndpoint endpoint = context.getBean(ClearingEndpoint.class);
            assertEquals("https://clearing.local.invalid/api", endpoint.url());
            assertEquals(2500, endpoint.timeoutMillis());
        }
    }
}
