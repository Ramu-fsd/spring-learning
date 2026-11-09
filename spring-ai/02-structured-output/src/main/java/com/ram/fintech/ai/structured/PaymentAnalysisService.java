package com.ram.fintech.ai.structured;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class PaymentAnalysisService {
    private final ChatClient chatClient;

    public PaymentAnalysisService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public PaymentExplanation explain(String description) {
        return chatClient.prompt()
                .system("Return a concise educational classification of the payment operations description. Do not make authorization decisions.")
                .user(description)
                .call()
                .entity(PaymentExplanation.class);
    }
}
