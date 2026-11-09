# 02 – Observability with Actuator

**Author:** Ramu Boya

## Overview

Exposes operational health and metrics endpoints and contributes a custom settlement-rail health indicator.

## Concepts

- Spring Boot Actuator health and metrics.
- Custom `HealthIndicator` with dependency details.
- Application status endpoint for a simple service-level check.

## Run and test

```powershell
cd 02-observability
mvn clean verify
mvn spring-boot:run
```

Open `http://localhost:8102/actuator/health`, `http://localhost:8102/actuator/metrics`, and `http://localhost:8102/api/operations/status`.

```powershell
mvn test
```

Do not expose detailed health information or management endpoints publicly in production. Secure and selectively expose them.

## Production considerations

Review security, scalability, failure behavior, observability and data consistency
before adapting this learning example for production.
