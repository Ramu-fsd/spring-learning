# 02 – Structured Output

**Author:** Ramu Boya

## Overview

Uses Spring AI entity mapping to request a typed Java record from a model, rather than parsing free-form text manually.

## Run

Set `OPENAI_API_KEY`, then run:

```powershell
mvn clean verify
mvn spring-boot:run
```

POST `http://localhost:8112/api/ai/payments/explain`:

```json
{"description":"A payment was accepted by the issuer but has not yet reached final settlement."}
```

## Concepts

- Java record as response schema
- `ChatClient.call().entity(...)`
- Structured output still requires validation; model output is not trusted business data.
