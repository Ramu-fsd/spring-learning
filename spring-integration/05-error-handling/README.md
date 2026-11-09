# 05 – Integration Error Handling

**Author:** Ramu Boya

## Overview

Demonstrates exception propagation from a synchronous service activator and controlled translation into a failure response.

## Key concepts

- Service activator simulates a downstream error for references beginning `FAIL-`.
- `MessagingTemplate` performs request/reply.
- Service catches the exception and returns an explicit failure result.

## Run

```powershell
cd 05-error-handling
mvn clean verify
mvn spring-boot:run
```

Context-load smoke test is included.

## Test

```powershell
mvn test
```

Try `/api/payments/process?reference=PAY-5001` and `/api/payments/process?reference=FAIL-5001` on port 8095.

Use synthetic data. For production, add idempotency, durable retries, observability,
security controls and operational recovery procedures.
