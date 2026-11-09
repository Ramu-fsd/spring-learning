# 01 – Spring Cloud Config Server

**Author:** Ramu Boya

## Overview

Hosts externalized configuration centrally. The native profile reads a checked-in classpath directory so the demo runs without Git or a remote config repository.

## Features

- `@EnableConfigServer` exposes the Config Server API.
- Native backend reads `config-repo` resources.
- Sample `payment-service` configuration is provided.

## Run

```powershell
cd 01-config-server
mvn clean verify
mvn spring-boot:run
```

Check `http://localhost:8888/payment-service/default` and `http://localhost:8888/actuator/health`.

## Notes

This is an isolated learning module using synthetic fintech examples. Review the
root `VERSION-STRATEGY.md` before changing Spring Boot or Spring Cloud versions.
