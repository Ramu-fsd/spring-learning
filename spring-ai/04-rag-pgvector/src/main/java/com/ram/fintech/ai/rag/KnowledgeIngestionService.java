package com.ram.fintech.ai.rag;


import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class KnowledgeIngestionService {
    private final VectorStore vectorStore;

    public KnowledgeIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public int ingest(String source, String content) {
        Document document = new Document(content, Map.of("source", source, "domain", "payment-operations"));
        vectorStore.add(List.of(document));
        return 1;
    }
}
