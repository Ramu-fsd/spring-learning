package com.ram.fintech.integration.errors;


import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.stereotype.Component;
@Component
public class RiskyPaymentProcessor {
    @ServiceActivator(inputChannel = "riskyPaymentChannel")
    public String process(String reference) {
        if (reference.startsWith("FAIL-")) {
            throw new IllegalStateException("Simulated downstream settlement failure");
        }
        return "PROCESSED:" + reference;
    }
}
