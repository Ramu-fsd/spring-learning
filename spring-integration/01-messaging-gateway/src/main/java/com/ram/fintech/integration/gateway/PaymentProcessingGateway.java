package com.ram.fintech.integration.gateway;


import org.springframework.integration.annotation.MessagingGateway;
@MessagingGateway(defaultRequestChannel = "paymentRequestChannel")
public interface PaymentProcessingGateway {
    String submit(String paymentReference);
}
