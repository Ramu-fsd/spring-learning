# Spring Boot Learning

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.2-6DB33F?logo=springboot)
![Build](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-blue.svg)

A practical Spring Boot learning repository using fintech and banking scenarios. The projects progress from Boot fundamentals to REST APIs, configuration, persistence, transactions, security and production-readiness.

## Author

**Ramu Boya** · [GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Projects

| Project | Business scenario | Topics |
|---|---|---|
| [01 – Boot Fundamentals](01-boot-fundamentals/README.md) | Payment service startup | Auto-configuration, starters, runners |
| [02 – REST API](02-rest-api/README.md) | Payment instruction API | REST, DTOs, validation, exception handling |
| [03 – Configuration](03-configuration/README.md) | Clearing integration | `@ConfigurationProperties`, profiles |
| [04 – Data JPA](04-data-jpa/README.md) | Merchant accounts | JPA, repositories, H2 |
| [05 – Transactions](05-transactions/README.md) | Ledger transfer | `@Transactional`, rollback |
| [06 – Security](06-security/README.md) | Payment operations | Security filter chain, roles, HTTP Basic |
| [07 – Actuator](07-actuator/README.md) | Service operations | Health, info, metrics |
| [08 – Caching](08-caching/README.md) | Beneficiary lookup | Cache abstraction, eviction |
| [09 – Testing](09-testing/README.md) | Payment API quality | JUnit, MockMvc, Spring Boot tests |

## Technology baseline

| Technology | Version |
|---|---|
| Java | 21 |
| Spring Boot | 4.1.2 |
| Maven | 3.9+ recommended |
| Local database | H2 |
| Testing | Spring Boot test support / JUnit Jupiter |

Spring Boot 4.1.2 requires Java 17+ and Maven 3.6.3+. Java 21 is used consistently. Dependency versions are managed by the Spring Boot parent POM.

## Getting started

```powershell
java -version
mvn -version
cd 01-boot-fundamentals
mvn clean verify
mvn spring-boot:run
```

Each directory is an independent Maven project. In IntelliJ, open its `pom.xml`, import Maven changes, then run the class annotated with `@SpringBootApplication`.

Build an executable JAR:

```powershell
mvn clean package
java -jar target/boot-fundamentals-1.0.0-SNAPSHOT.jar
```

Build all projects from this folder:

```powershell
Get-ChildItem -Directory | Where-Object {
    Test-Path (Join-Path $_.FullName "pom.xml")
} | ForEach-Object {
    Push-Location $_.FullName
    mvn clean verify
    Pop-Location
}
```

## Recommended learning order

1. Boot fundamentals and auto-configuration.
2. REST controllers, DTOs, validation and exception mapping.
3. Externalized configuration and profiles.
4. Spring Data JPA and persistence.
5. Transaction boundaries and rollback.
6. Authentication and authorization.
7. Actuator, health and metrics.
8. Caching and invalidation.
9. Unit, slice and integration testing.

## Engineering principles

- Keep controllers thin; business rules belong in services.
- Prefer constructor injection and immutable DTOs.
- Use `BigDecimal` for money.
- Validate external input and return stable error responses.
- Define transaction boundaries at service methods.
- Do not expose secrets, stack traces or sensitive Actuator endpoints.
- Use parameterized database access and synthetic data.
- Distinguish implemented features from planned enhancements.

## Structure

```text
spring-boot/
├── .gitignore
├── .editorconfig
├── LICENSE
├── README.md
├── VERSION-STRATEGY.md
├── CONTRIBUTING.md
├── 01-boot-fundamentals/
├── 02-rest-api/
├── 03-configuration/
├── 04-data-jpa/
├── 05-transactions/
├── 06-security/
├── 07-actuator/
├── 08-caching/
└── 09-testing/
```

## Scope

Educational projects only. They use local or in-memory infrastructure and synthetic data. Production systems also need threat modelling, secrets management, migrations, resilience, observability, audit controls, CI/CD and operational runbooks.

## License

MIT – see [LICENSE](LICENSE).
