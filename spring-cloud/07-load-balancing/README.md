# 07 – Client-side Load Balancing

**Author:** Ramu Boya

## Overview

Demonstrates selecting a downstream service instance using Spring Cloud LoadBalancer and a static simple-discovery instance list.

## Features

- Uses `LoadBalancerClient` to choose a service instance.
- Two local ledger instance URIs are configured for demonstration.
- Returns the selected host and port.

## Run

```powershell
cd 07-load-balancing
mvn clean verify
mvn spring-boot:run
```

Call `http://localhost:8087/api/instances/ledger`. This demonstrates instance selection only; it does not require the downstream endpoints to be running.

## Notes

This is an isolated learning module using synthetic fintech examples. Review the
root `VERSION-STRATEGY.md` before changing Spring Boot or Spring Cloud versions.
