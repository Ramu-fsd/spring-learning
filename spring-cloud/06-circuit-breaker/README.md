# 06 – Circuit Breaker with Resilience4j

**Author:** Ramu Boya

## Overview

Protects a settlement rail call with a circuit breaker and a fallback that queues the transaction for retry when the downstream rail fails.

## Features

- Uses Spring Cloud CircuitBreaker abstraction backed by Resilience4j.
- Simulates successful and failing settlement rail calls.
- Configures a count-based sliding window and failure threshold.

## Run

```powershell
cd 06-circuit-breaker
mvn clean verify
mvn spring-boot:run
```

Try `http://localhost:8086/api/settlements/submit` and `http://localhost:8086/api/settlements/submit?fail=true`. The fallback response is `QUEUED_FOR_RETRY:...`.

## Notes

This is an isolated learning module using synthetic fintech examples. Review the
root `VERSION-STRATEGY.md` before changing Spring Boot or Spring Cloud versions.
