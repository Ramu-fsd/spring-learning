package com.ram.fintech.ai.tools;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class PaymentAssistantService {
    private final ChatClient chatClient;
    private final PaymentLookupTools paymentLookupTools;

    public PaymentAssistantService(ChatClient.Builder builder, PaymentLookupTools paymentLookupTools) {
        this.chatClient = builder.build();
        this.paymentLookupTools = paymentLookupTools;
    }

    public String answer(String question) {
        return chatClient.prompt()
                .system("You are a read-only payment support assistant. Use the payment lookup tool when a payment reference is provided. Never initiate, approve, reverse or modify a payment.")
                .user(question)
                .tools(paymentLookupTools)
                .call()
                .content();
    }
}
