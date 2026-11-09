# Transaction Management – Atomic ledger transfer

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.2-6DB33F?logo=springboot)
![Build](https://img.shields.io/badge/Maven-3.9%2B-C71A36?logo=apachemaven)

## Overview

Implements an atomic debit/credit operation with a service-level transaction boundary and rollback on failure.

## Author

**Ramu Boya** · [GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Features

- `@Transactional`
- Transaction boundary at service layer
- Atomic debit and credit
- Rollback behavior

## Technology stack

- Java 21
- Spring Boot 4.1.2
- Maven and Spring Boot dependency management
- H2 in-memory database

## Project structure

```text
05-transactions/
├── pom.xml
├── README.md
├── src/main/java/com/ram/fintech/ledger/LedgerApplication.java
├── src/main/resources/application.yml
└── src/test/java/com/ram/fintech/ledger/LedgerApplicationTest.java
```

## Run and test

Prerequisites: JDK 21 and Maven 3.9+ recommended.

```powershell
mvn clean verify
mvn spring-boot:run
```

Package and run:

```powershell
mvn clean package
java -jar target/ledger-transactions-1.0.0-SNAPSHOT.jar
```



## Engineering notes

- Keep controllers thin and business rules in service components.
- Prefer constructor injection and clear DTO boundaries.
- Use `BigDecimal` for monetary values.
- Keep secrets outside source control.
- In-memory stores and sample credentials are local learning conveniences only.
- Add integration tests, security controls, migrations and observability before production use.

## Related modules

- [Spring Boot parent](../README.md)
- [Spring Framework learning](../../spring-framework/README.md)

## License

MIT – see [LICENSE](../LICENSE).
