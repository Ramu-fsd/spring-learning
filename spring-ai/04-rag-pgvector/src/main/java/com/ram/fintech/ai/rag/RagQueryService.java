package com.ram.fintech.ai.rag;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class RagQueryService {
    private final ChatClient chatClient;

    public RagQueryService(ChatClient.Builder builder, VectorStore vectorStore) {
        this.chatClient = builder
                .defaultAdvisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .build();
    }

    public String ask(String question) {
        return chatClient.prompt()
                .system("Answer using the supplied retrieved context. If the context does not contain the answer, say that the knowledge base does not provide enough information. Do not invent policy.")
                .user(question)
                .call()
                .content();
    }
}
