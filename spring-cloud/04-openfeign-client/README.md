# 04 – Declarative REST Client with OpenFeign

**Author:** Ramu Boya

## Overview

Uses a typed Feign interface to call a downstream ledger API. The downstream endpoint is intentionally external to this module so you can observe connection failures and then supply a mock or real service.

## Features

- `@EnableFeignClients` activates interface scanning.
- `@FeignClient` declares the downstream API.
- URL is externalized as `ledger.api.url`.

## Run

```powershell
cd 04-openfeign-client
mvn clean verify
mvn spring-boot:run
```

Start a ledger API on port 8090 exposing `GET /api/ledger/accounts/{accountId}`; then call `http://localhost:8084/api/lookup/ACC-1001`.

## Notes

This is an isolated learning module using synthetic fintech examples. Review the
root `VERSION-STRATEGY.md` before changing Spring Boot or Spring Cloud versions.
