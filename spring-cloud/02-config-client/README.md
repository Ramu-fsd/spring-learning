# 02 – Spring Cloud Config Client

**Author:** Ramu Boya

## Overview

Loads the `payment-service` configuration from the Config Server and exposes selected values through a small REST endpoint.

## Features

- Uses `spring.config.import` to connect to Config Server.
- Binds remote properties using `@Value`.
- Includes local defaults so the service can start if Config Server is unavailable (`fail-fast: false`).

## Run

```powershell
cd 02-config-client
mvn clean verify
mvn spring-boot:run
```

Start `01-config-server` first. Then call `http://localhost:8081/api/config`.

## Notes

This is an isolated learning module using synthetic fintech examples. Review the
root `VERSION-STRATEGY.md` before changing Spring Boot or Spring Cloud versions.
