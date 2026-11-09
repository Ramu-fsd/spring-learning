package com.ram.fintech.integration.errors;

import org.springframework.integration.core.MessagingTemplate;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Service;

@Service
public class PaymentProcessingService {

    private final MessageChannel channel;

    public PaymentProcessingService(MessageChannel riskyPaymentChannel) {
        this.channel = riskyPaymentChannel;
    }

    public String process(String reference) {

        try {
            MessagingTemplate template = new MessagingTemplate();

            String reply = template.convertSendAndReceive(
                channel,
                reference,
                String.class
            );

            return reply != null ? reply : "NO_RESPONSE";

        } catch (Exception ex) {

            return "FAILED: " + ex.getMessage();
        }
    }
}
