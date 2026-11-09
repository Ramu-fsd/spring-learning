# Spring Integration Learning – Enterprise Fintech Patterns

Practical Spring Integration examples using Java 21 and Spring Boot 4.1.2.

**Author:** Ramu Boya  
[GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Modules

| Folder | Pattern | Demonstration |
|---|---|---|
| `01-messaging-gateway` | Messaging gateway and service activator | Decouple payment API from processing |
| `02-transform-filter` | Transformer and filter | Normalize payment instructions |
| `03-content-router` | Content-based router | Route settlement by payment rail |
| `04-file-integration` | File inbound adapter | Poll clearing CSV files |
| `05-error-handling` | Error propagation and recovery | Handle failed settlement processing |

Each folder is an independent Maven project.

## Versions

- Java 21
- Spring Boot 4.1.2
- Spring Integration 7.1.2 (managed by Spring Boot)

Spring Boot's dependency management lists Spring Integration 7.1.2. Keep the versions managed by the Boot parent rather than overriding individual Spring Integration artifacts. See the [official dependency list](https://docs.spring.io/spring-boot/appendix/dependency-versions/coordinates.html) and [Spring Integration reference](https://docs.spring.io/spring-integration/reference/).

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
    }
    finally { Pop-Location }
}
```

## Production considerations

These are focused learning examples, not production-ready integrations. Add idempotency, durable retries, dead-letter/recovery handling, security, observability and operational limits before production use. Use synthetic data only.

## License

MIT. See `LICENSE`.
