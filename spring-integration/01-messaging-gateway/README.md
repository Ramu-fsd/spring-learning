# 01 – Messaging Gateway and Service Activator

**Author:** Ramu Boya

## Overview

Decouples an HTTP payment endpoint from processing using a typed messaging gateway and a DirectChannel.

## Key concepts

- `@MessagingGateway` provides a typed request/reply interface.
- `DirectChannel` dispatches synchronously.
- `@ServiceActivator` processes the message.

## Run

```powershell
cd 01-messaging-gateway
mvn clean verify
mvn spring-boot:run
```

Context-load smoke test is included.

## Test

```powershell
mvn test
```

Call `http://localhost:8091/api/payments/PAY-1001/submit`. Expected: `ACCEPTED:PAY-1001`.

Use synthetic data. For production, add idempotency, durable retries, observability,
security controls and operational recovery procedures.
