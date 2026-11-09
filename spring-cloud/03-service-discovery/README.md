# 03 – Service Discovery with Eureka

**Author:** Ramu Boya

## Overview

Demonstrates the Eureka registry role and the client-side registration settings used by services. This module boots the registry; a second service can be registered by adding the Eureka client starter and its `defaultZone` configuration.

## Features

- Eureka server enabled with `@EnableEurekaServer`.
- Registry dashboard at port 8761.
- Includes actuator-free minimal registry setup.

## Run

```powershell
cd 03-service-discovery
mvn clean verify
mvn spring-boot:run
```

Open `http://localhost:8761`. For a service client, configure `eureka.client.service-url.defaultZone=http://localhost:8761/eureka/` and `eureka.client.register-with-eureka=true`.

## Notes

This is an isolated learning module using synthetic fintech examples. Review the
root `VERSION-STRATEGY.md` before changing Spring Boot or Spring Cloud versions.
