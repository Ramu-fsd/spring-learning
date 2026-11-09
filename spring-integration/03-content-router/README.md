# 03 – Content-Based Router

**Author:** Ramu Boya

## Overview

Routes settlement instructions to domestic or international processing channels based on a business key.

## Key concepts

- `@Router` chooses a destination channel.
- Dedicated service activators handle each rail.
- Messaging gateway exposes request/reply.

## Run

```powershell
cd 03-content-router
mvn clean verify
mvn spring-boot:run
```

Context-load smoke test is included.

## Test

```powershell
mvn test
```

Try `http://localhost:8093/api/settlements/route?instruction=DOM-3001` and `...?instruction=INT-3002`.

Use synthetic data. For production, add idempotency, durable retries, observability,
security controls and operational recovery procedures.
