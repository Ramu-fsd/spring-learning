# 04 – Idempotent Payment Submission

**Author:** Ramu Boya

## Overview

Illustrates the idempotency-key pattern so repeated submissions with the same key return the original result.

## Concepts

- Requires an `Idempotency-Key` request header.
- `computeIfAbsent` ensures one result per key within this JVM.
- Repeated requests return the same payment result.

## Run and test

```powershell
cd 04-idempotency
mvn clean verify
mvn spring-boot:run
```

POST `http://localhost:8104/api/payments` with header `Idempotency-Key: client-order-9001` and body `{"debtorAccount":"ACC-1001","creditorAccount":"ACC-2001","amount":500.00}`. Repeat the request with the same key.

```powershell
mvn test
```

This is only a single-process demonstration. Production implementations must persist keys and results transactionally, scope keys to a client/tenant, validate payload consistency, define retention, and handle concurrent requests across replicas.

## Production considerations

Review security, scalability, failure behavior, observability and data consistency
before adapting this learning example for production.
