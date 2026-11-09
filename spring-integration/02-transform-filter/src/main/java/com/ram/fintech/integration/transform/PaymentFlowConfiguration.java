package com.ram.fintech.integration.transform;


import org.springframework.context.annotation.*;
import org.springframework.integration.dsl.IntegrationFlow;
@Configuration
public class PaymentFlowConfiguration {
    @Bean
    public IntegrationFlow paymentNormalizationFlow() {
        return IntegrationFlow.from("rawPaymentChannel")
                .transform(String.class, String::trim)
                .filter(String.class, value -> !value.isBlank())
                .get();
    }
}
