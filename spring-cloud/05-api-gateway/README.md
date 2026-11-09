# 05 – Spring Cloud Gateway

**Author:** Ramu Boya

## Overview

Creates a reactive edge gateway that routes payment and ledger paths to downstream services. The destination URLs are environment-overridable.

## Features

- Path-based routing for payment and ledger APIs.
- Externalized downstream service URLs.
- Gateway actuator endpoint exposure for local inspection.

## Run

```powershell
cd 05-api-gateway
mvn clean verify
mvn spring-boot:run
```

Start downstream APIs on ports 8081 and 8090, then send requests through `http://localhost:8080/api/payments/...` or `/api/ledger/...`.

## Notes

This is an isolated learning module using synthetic fintech examples. Review the
root `VERSION-STRATEGY.md` before changing Spring Boot or Spring Cloud versions.
