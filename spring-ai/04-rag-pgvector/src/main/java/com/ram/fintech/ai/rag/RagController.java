package com.ram.fintech.ai.rag;


import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/knowledge")
public class RagController {
    private final KnowledgeIngestionService ingestionService;
    private final RagQueryService queryService;

    public RagController(KnowledgeIngestionService ingestionService, RagQueryService queryService) {
        this.ingestionService = ingestionService;
        this.queryService = queryService;
    }

    @PostMapping("/documents")
    public Map<String, Object> ingest(@RequestBody IngestRequest request) {
        return Map.of("ingestedDocuments", ingestionService.ingest(request.source(), request.content()));
    }

    @PostMapping("/ask")
    public Map<String, String> ask(@RequestBody AskRequest request) {
        return Map.of("answer", queryService.ask(request.question()));
    }

    public record IngestRequest(String source, String content) {}
    public record AskRequest(String question) {}
}
