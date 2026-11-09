# 03 – Controlled Tool Calling

**Author:** Ramu Boya

## Overview

Exposes a read-only payment status lookup as a model-callable tool. The tool uses synthetic in-memory payment references.

## Run

Set `OPENAI_API_KEY`, then:

```powershell
mvn clean verify
mvn spring-boot:run
```

POST `http://localhost:8113/api/ai/support/ask`:

```json
{"question":"What is the status of payment PAY-1002?"}
```

## Concepts and safety

- `@Tool` declares a callable capability.
- `.tools(...)` makes the tool available to the model.
- The example is read-only. Never expose payment execution, refund, beneficiary changes or authorization as an unrestricted LLM tool.
- Production tools need authenticated caller context, authorization checks, input validation, audit, rate limits and explicit confirmation for consequential actions.
