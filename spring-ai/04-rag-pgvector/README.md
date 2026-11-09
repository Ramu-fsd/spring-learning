# 04 – RAG with PostgreSQL and pgvector

**Author:** Ramu Boya

## Overview

A minimal retrieval-augmented generation pipeline: ingest text, create embeddings, store vectors in pgvector, retrieve relevant context and generate a grounded answer.

## Prerequisites

- PostgreSQL with the `vector` extension installed.
- Database `spring_ai` created.
- `OPENAI_API_KEY` set in PowerShell.
- Database credentials supplied through `DB_USERNAME` and `DB_PASSWORD` if different from defaults.

## Run

```powershell
mvn clean verify
mvn spring-boot:run
```

Ingest a synthetic policy document:

POST `http://localhost:8114/api/knowledge/documents`

```json
{
  "source": "settlement-cutoff-policy",
  "content": "Domestic INR settlement instructions submitted before 17:00 India time are eligible for same-day processing, subject to clearing network availability and business-day calendars."
}
```

Ask a grounded question:

POST `http://localhost:8114/api/knowledge/ask`

```json
{"question":"What is the same-day submission cutoff for domestic INR settlement?"}
```

## RAG concepts

- Document ingestion and metadata
- Embedding model and vector dimensions
- Vector similarity search
- `QuestionAnswerAdvisor` retrieval augmentation
- Grounding and abstention when retrieved context is insufficient

## Production considerations

This starter stores one document per request; add a real ingestion pipeline with parsing, chunking/overlap, deduplication, source versioning, access-control metadata filters, deletion/reindexing, evaluation, prompt-injection defenses and tenant isolation. Never put confidential banking documents into an unapproved model or vector store.
