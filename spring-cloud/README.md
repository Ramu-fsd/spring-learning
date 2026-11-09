# Spring Cloud Learning – Enterprise Microservices

A practical Spring Cloud learning portfolio using Java 21, Spring Boot 4.1.2 and Spring Cloud 2025.1.4 (Oakwood).

**Author:** Ramu Boya  
[GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Learning objectives

Build and understand the infrastructure patterns commonly used in distributed fintech systems:
- Centralized external configuration with Config Server and Config Client
- Service registration and discovery with Eureka
- Declarative service-to-service communication with OpenFeign
- API routing and edge concerns with Spring Cloud Gateway
- Resilience with Circuit Breaker and Resilience4j
- Client-side load balancing with Spring Cloud LoadBalancer

## Modules

| Folder | Focus | Run order / notes |
|---|---|---|
| `01-config-server` | Centralized configuration server | Start first; serves local native config |
| `02-config-client` | Externalized config client | Start after Config Server |
| `03-service-discovery` | Eureka registry and sample service | Start registry, then service |
| `04-openfeign-client` | Declarative inter-service HTTP client | Run with the sample ledger API |
| `05-api-gateway` | Reactive API gateway and route predicates | Start downstream sample service separately |
| `06-circuit-breaker` | Resilience4j circuit breaker and fallback | Self-contained demonstration |
| `07-load-balancing` | Spring Cloud LoadBalancer concepts | Self-contained client-side selection example |

Each numbered folder is an independent Maven project with its own `pom.xml`.

## Technology baseline

- Java 21
- Spring Boot 4.1.2
- Spring Cloud 2025.1.4 (Oakwood)
- Maven 3.6.3+
- JUnit Jupiter via Spring Boot test starter

The Spring Cloud release train must match the Spring Boot generation. Spring Cloud 2025.1.x supports Spring Boot 4.0.x and 4.1.x; do not use the 2026.0 preview train for this stable Boot 4.1.2 baseline. See [Spring Cloud compatibility guidance](https://cloud.spring.io/) and [Spring Cloud release status](https://docs.spring.io/spring-cloud-release/reference/).

## Build all modules (PowerShell)

Run from this folder:

```powershell
Get-ChildItem -Directory | Where-Object {
    Test-Path (Join-Path $_.FullName "pom.xml")
} | ForEach-Object {
    Write-Host "`nBuilding $($_.Name)..." -ForegroundColor Cyan
    Push-Location $_.FullName
    try {
        mvn clean verify
        if ($LASTEXITCODE -ne 0) { throw "Build failed: $($_.Name)" }
        Write-Host "SUCCESS: $($_.Name)" -ForegroundColor Green
    }
    finally { Pop-Location }
}
```

## Engineering notes

- All services use synthetic fintech data; no real customer or employer data is included.
- Local demo credentials/secrets are not required by these modules.
- Service discovery, gateways and distributed configuration add operational dependencies; production deployments also need health checks, timeouts, observability, secure transport, secret management and failure-mode testing.
- These are focused learning modules, not a production-ready platform. Validate dependency compatibility and run the test suite in your environment before publishing.

## Suggested learning sequence

1. Understand Config Server vs `application.yml` and environment variables.
2. Run Eureka and register multiple service instances.
3. Replace hard-coded URLs with service discovery and OpenFeign.
4. Put Gateway in front of service APIs.
5. Add timeouts, retries carefully, circuit breakers and fallbacks.
6. Relate the patterns to Kubernetes/OpenShift service discovery and ingress.

## License

MIT. See [LICENSE](LICENSE).
