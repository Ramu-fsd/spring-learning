# Spring Core – Settlement rail routing

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring](https://img.shields.io/badge/Spring_Framework-7.0.10-6DB33F?logo=spring)
![Build](https://img.shields.io/badge/Maven-3.9%2B-C71A36?logo=apachemaven)
![Status](https://img.shields.io/badge/Status-Learning_Project-informational)

## Overview

Demonstrates the IoC container with explicit Java configuration. A settlement request is routed to a payment rail based on its amount.

## Author

**Ramu Boya**  
[GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Features

- Explicit `AnnotationConfigApplicationContext` bootstrap.
- `@Configuration` and `@Bean` registration.
- Interface-driven strategy selection.
- Small immutable request model using a Java record.

## Technology stack

- Java 21
- Spring Framework 7.0.10 (without Spring Boot)
- Maven 3.9+
- JUnit Jupiter 6.0.1


## Concepts covered

Spring IoC, bean definitions, application context, Java configuration

## Project structure

```text
01-spring-core/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/com/ram/fintech/core/
│   │   │   └── SettlementRoutingApplication
│   └── test/java/com/ram/fintech/core/
│       └── SettlementRouterTest.java
└── .gitignore
```

## Prerequisites

- JDK 21 configured as `JAVA_HOME`
- Maven 3.9+
- Internet access on the first Maven build to resolve dependencies

## Build and test

From this module directory:

```powershell
mvn clean verify
```

Run the sample application:

```powershell
mvn -q exec:java
```

The main class is `com.ram.fintech.core.SettlementRoutingApplication`.

## Engineering notes

- The module is intentionally small so that the Spring concept remains visible.
- Prefer constructor injection for collaborators.
- Keep business validation explicit and test both successful and failure paths.
- Monetary values use `BigDecimal`; do not use `double` for financial calculations.
- Database modules use an in-memory H2 database and synthetic data.
- This is a learning sample, not a production payment or settlement implementation.

## Related modules

- [Spring Framework learning parent](../README.md)
- [Dependency Injection](../02-dependency-injection/README.md)
- [Spring Transactions](../08-spring-transactions/README.md)

## License

This project is licensed under the [MIT License](../LICENSE).

## Author

**Ramu Boya** · [GitHub](https://github.com/ramu-fsd)
