# Spring Production Patterns – Enterprise Fintech

Production-oriented Spring Boot patterns demonstrated through small, independent Java 21 projects.

**Author:** Ramu Boya  
[GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Modules

| Folder | Pattern | Practical focus |
|---|---|---|
| `01-api-error-handling` | API validation and error contracts | Consistent HTTP errors with Problem Details |
| `02-observability` | Health, metrics and operational endpoints | Actuator and a custom health indicator |
| `03-caching` | Cache-aside pattern | Cache merchant profile lookups and evict updates |
| `04-idempotency` | Idempotent command handling | Prevent duplicate payment submissions using an idempotency key |
| `05-async-processing` | Bounded asynchronous execution | Separate API request handling from background processing |

Each module is an independent Maven project with its own `pom.xml`.

## Technology baseline

- Java 21
- Spring Boot 4.1.2
- Maven 3.6.3+

Dependencies are managed by the Spring Boot parent POM. Avoid overriding managed versions without checking the official dependency list and compatibility notes.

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

## Production-readiness warning

These are focused learning implementations, not production-ready platform components. In particular:
- In-memory idempotency and caches are local to one JVM and are not safe across replicas or restarts.
- A bounded executor needs capacity planning, queue monitoring, shutdown policy and overload responses.
- Actuator endpoints must be selectively exposed and protected in real deployments.
- Production APIs also need authentication/authorization, TLS, structured logs, tracing, SLOs, secrets management and deployment health checks.

Use synthetic data only. Do not add employer data, credentials or internal endpoints.

## License

MIT. See `LICENSE`.
