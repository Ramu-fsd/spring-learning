package com.ram.fintech.integration.transform;


import org.springframework.integration.annotation.MessagingGateway;
@MessagingGateway(defaultRequestChannel = "rawPaymentChannel")
public interface PaymentNormalizationGateway {
    String normalize(String rawInstruction);
}
