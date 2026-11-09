# Spring Framework Learning

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Framework](https://img.shields.io/badge/Spring_Framework-7.0.10-6DB33F?logo=spring)
![Build](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-blue.svg)

A hands-on Spring Framework learning repository built around realistic fintech and banking use cases. Each module is an independently buildable Maven project, emphasizing the Spring Framework itself rather than Spring Boot auto-configuration.

## Author

**Ramu Boya**  
[GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Repository goals

- Understand the Spring IoC container, dependency injection, bean lifecycle, AOP, events and data access.
- Practice explicit Java configuration and framework APIs.
- Apply clean code, constructor injection, immutable value objects and testable boundaries.
- Model realistic payment, settlement, ledger and clearing workflows using synthetic data.
- Build interview-ready examples that explain not only *how* Spring works, but *why* a design is useful.

## Modules

| Module | Business scenario | Concepts |
|---|---|---|
| [01 – Spring Core](01-spring-core/README.md) | Settlement rail routing | IoC container, `@Configuration`, `@Bean` |
| [02 – Dependency Injection](02-dependency-injection/README.md) | Payment risk assessment | Constructor injection, component scanning, interfaces |
| [03 – Bean Lifecycle](03-bean-lifecycle/README.md) | Screening reference data | Initialization and destruction callbacks |
| [04 – Spring AOP](04-spring-aop/README.md) | Payment authorization audit | Proxies, advice, pointcuts, cross-cutting concerns |
| [05 – Spring Events](05-spring-events/README.md) | Settlement completion | Application events and listeners |
| [06 – Profiles & Config](06-spring-profiles-config/README.md) | Clearing endpoint configuration | Property sources and environment-specific values |
| [07 – Spring JDBC](07-spring-jdbc/README.md) | Ledger account persistence | `JdbcTemplate`, parameterized SQL, H2 |
| [08 – Spring Transactions](08-spring-transactions/README.md) | Atomic ledger transfer | Transaction boundaries, rollback, `TransactionTemplate` |
| [09 – Spring Testing](09-spring-testing/README.md) | Payment mandate validation | JUnit 6, Spring TestContext, context wiring |

## Technology baseline

| Technology | Version / choice |
|---|---|
| Java | 21 |
| Spring Framework | 7.0.10 |
| Build | Maven 3.9+ |
| Test framework | JUnit Jupiter 6.0.1 |
| Embedded database | H2 2.4.240 (modules that need persistence) |

Versions are centralized in each standalone `pom.xml` for easy inspection. Spring Framework 7.0.10 is the stable 7.0 line at the time this repository was prepared. See the [official Spring Framework documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/) and [supported-version guidance](https://github.com/spring-projects/spring-framework/wiki/Spring-Framework-Versions).

## Getting started

Prerequisites:
- JDK 21
- Maven 3.9 or later
- Git

Check your local setup:

```powershell
java -version
mvn -version
```

Build and test one module:

```powershell
cd 01-spring-core
mvn clean verify
```

Run an example with Maven's exec plugin:

```powershell
mvn -q exec:java
```

Each project declares its own main class and the Maven Exec Plugin. For test-focused modules, use:

```powershell
mvn clean test
```

To build all nine independent projects from this folder in PowerShell:

```powershell
Get-ChildItem -Directory | Where-Object { Test-Path (Join-Path $_.FullName "pom.xml") } |
  ForEach-Object { Push-Location $_.FullName; mvn clean verify; Pop-Location }
```

## Recommended learning path

1. Start with Spring Core and dependency injection.
2. Understand bean creation, initialization and destruction.
3. Learn AOP proxies and application events.
4. Externalize configuration.
5. Practice JDBC and transaction management.
6. Finish with automated tests and failure scenarios.

## Engineering standards

- Prefer constructor injection; avoid field injection.
- Keep domain logic independent of Spring wherever practical.
- Use `BigDecimal` for monetary values and explicit currency.
- Use parameterized SQL; never concatenate untrusted input into SQL.
- Keep transaction boundaries in application/service methods.
- Make failure and rollback behavior testable.
- Use synthetic data only. Never commit credentials, personal data, production URLs or employer-confidential information.
- Keep generated output (`target/`) and IDE metadata out of Git.

## Repository structure

```text
spring-framework/
├── .gitignore
├── .editorconfig
├── LICENSE
├── README.md
├── VERSION-STRATEGY.md
├── 01-spring-core/
├── 02-dependency-injection/
├── 03-bean-lifecycle/
├── 04-spring-aop/
├── 05-spring-events/
├── 06-spring-profiles-config/
├── 07-spring-jdbc/
├── 08-spring-transactions/
└── 09-spring-testing/
```

## Scope

These are focused learning projects, not production-ready banking systems. They intentionally omit real payment rails, credentials, regulatory integrations and operational infrastructure. Extend them with integration tests, observability, resilience, security controls and deployment automation as separate exercises.

## License

Released under the [MIT License](LICENSE).
