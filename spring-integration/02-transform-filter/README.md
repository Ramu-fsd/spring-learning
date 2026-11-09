# 02 – Transformer and Filter

**Author:** Ramu Boya

## Overview

Normalizes payment instruction text and filters blank payloads in an IntegrationFlow.

## Key concepts

- Transformer trims whitespace.
- Filter rejects blank values.
- Gateway provides request/reply semantics.

## Run

```powershell
cd 02-transform-filter
mvn clean verify
mvn spring-boot:run
```

Context-load smoke test is included.

## Test

```powershell
mvn test
```

Call `http://localhost:8092/api/payments/normalize?instruction=%20%20PAY-2001%20%20`. Expected: `PAY-2001`. Blank input is filtered.

Use synthetic data. For production, add idempotency, durable retries, observability,
security controls and operational recovery procedures.
