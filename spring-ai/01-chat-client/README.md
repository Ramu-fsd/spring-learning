# 01 – Spring AI ChatClient

**Author:** Ramu Boya

## Overview

A REST API that sends a user question to an LLM through Spring AI's provider-neutral `ChatClient` abstraction.

## Run

Set `OPENAI_API_KEY` in PowerShell, then:

```powershell
mvn clean verify
mvn spring-boot:run
```

POST `http://localhost:8111/api/ai/chat` with:

```json
{"question":"Explain the difference between a payment authorization and settlement."}
```

## Concepts

- `ChatClient` fluent API
- System and user messages
- Provider configuration through `application.yml`
- Temperature and model selection

A live request requires a valid provider key and may incur charges. Unit/build verification does not require a model call.
