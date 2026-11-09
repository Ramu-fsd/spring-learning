package com.ram.fintech.ai.chat;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String ask(String question) {
        return chatClient.prompt()
                .system("You are a careful fintech operations assistant. Do not authorize transactions or claim to execute payments.")
                .user(question)
                .call()
                .content();
    }
}
