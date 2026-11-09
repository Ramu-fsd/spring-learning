# 03 – Cache-Aside Pattern

**Author:** Ramu Boya

## Overview

Demonstrates method-level caching for merchant profile reads and explicit eviction after updates.

## Concepts

- `@EnableCaching` activates Spring's cache abstraction.
- `@Cacheable` caches merchant lookup results.
- `@CacheEvict` invalidates a cached profile after update.

## Run and test

```powershell
cd 03-caching
mvn clean verify
mvn spring-boot:run
```

GET `http://localhost:8103/api/merchants/MER-1001`; PUT `/api/merchants` with `{"merchantId":"MER-1001","displayName":"Northstar Updated","tier":"PLATINUM"}`.

```powershell
mvn test
```

The demo uses a local in-memory cache. For multiple replicas, use a shared cache such as Redis and define TTL, eviction, serialization and consistency policies.

## Production considerations

Review security, scalability, failure behavior, observability and data consistency
before adapting this learning example for production.
