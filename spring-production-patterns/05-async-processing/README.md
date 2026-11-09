# 05 – Bounded Asynchronous Processing

**Author:** Ramu Boya

## Overview

Moves work to a dedicated bounded executor so request threads are not used for the entire processing task.

## Concepts

- `@EnableAsync` and `@Async` execute work on a named executor.
- Explicit core/max pool sizes and queue capacity.
- Graceful wait-for-tasks-on-shutdown behavior.

## Run and test

```powershell
cd 05-async-processing
mvn clean verify
mvn spring-boot:run
```

POST `http://localhost:8105/api/payment-jobs/PAY-9001`. The endpoint returns HTTP 202 and the completion result when the demo task finishes.

```powershell
mvn test
```

Monitor queue depth, active threads and rejections. For durable background work, use a message broker or persistent job store; an in-memory executor is not a durable queue.

## Production considerations

Review security, scalability, failure behavior, observability and data consistency
before adapting this learning example for production.
