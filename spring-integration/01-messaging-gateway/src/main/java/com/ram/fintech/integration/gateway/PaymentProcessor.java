package com.ram.fintech.integration.gateway;


import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.stereotype.Component;
@Component
public class PaymentProcessor {
    @ServiceActivator(inputChannel = "paymentRequestChannel")
    public String process(String reference) { return "ACCEPTED:" + reference; }
}
