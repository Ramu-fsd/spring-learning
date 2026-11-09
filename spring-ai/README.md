# Spring AI Learning – Enterprise Fintech GenAI

A practical Spring AI learning module for Java backend engineers, using Java 21, Spring Boot 4.1.2 and Spring AI 2.0.2.

**Author:** Ramu Boya  
[GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Projects

| Folder | Focus | What it demonstrates |
|---|---|---|
| `01-chat-client` | LLM chat integration | Spring AI `ChatClient`, prompt construction and REST endpoint |
| `02-structured-output` | Typed AI responses | Map model output to a Java record using entity output conversion |
| `03-tool-calling` | Controlled tool calling | Expose a narrow payment lookup tool to the model |
| `04-rag-pgvector` | Retrieval-Augmented Generation | Document ingestion, chunking, embeddings, pgvector retrieval and grounded answers |

Each folder is an independent Maven project. The OpenAI model projects require an API key at runtime. The RAG module additionally requires PostgreSQL with the pgvector extension.

## Version compatibility

- Java 21
- Spring Boot 4.1.2
- Spring AI 2.0.2

Spring AI 2.0.x supports Spring Boot 4.0.x and 4.1.x. Spring AI 2.1.0-RC1 is a pre-release; this repository uses stable 2.0.2. See the [Spring AI release list](https://github.com/spring-projects/spring-ai/releases) and [Getting Started compatibility notes](https://docs.spring.io/spring-ai/reference/getting-started.html).

## API key setup (PowerShell)

Set the key only in your current PowerShell session:

```powershell
$env:OPENAI_API_KEY = "your-api-key"
```

Do not commit API keys to Git. For repeatable local development, use a secret manager or an ignored local environment file. Never paste production keys into source code or README files.

## Build all projects

Run from this folder:

```powershell
Get-ChildItem -Directory | Where-Object {
    Test-Path (Join-Path $_.FullName "pom.xml")
} | ForEach-Object {
    Write-Host "`nBuilding $($_.Name)..." -ForegroundColor Cyan
    Push-Location $_.FullName
    try {
        mvn clean verify
        if ($LASTEXITCODE -ne 0) { throw "Build failed: $($_.Name)" }
        Write-Host "SUCCESS: $($_.Name)" -ForegroundColor Green
    }
    finally { Pop-Location }
}
```

The projects use compile/unit tests that do not call a paid model endpoint. A live model call requires a valid key and may incur provider charges.

## Architecture topics to understand

- Chat model abstraction vs provider-specific API
- System, user and assistant messages; prompt templates
- Token budgets, context windows, temperature and model selection
- Structured output validation and safe deserialization
- Tool calling as a controlled capability boundary
- RAG ingestion, chunking, embeddings, vector similarity and grounding
- Prompt injection, data leakage, PII handling, authorization and audit
- Evaluation: correctness, groundedness, latency, cost and failure rate

## Production warning

These are learning examples, not production-ready financial decision systems. Never allow an LLM to approve payments, move money, change entitlements or make credit decisions without deterministic business rules, authorization, human oversight where appropriate, audit trails and independent controls. Treat model output and retrieved documents as untrusted input.

## License

MIT. See `LICENSE`.
