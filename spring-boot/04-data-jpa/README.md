# Spring Data JPA – Merchant account persistence

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.2-6DB33F?logo=springboot)
![Build](https://img.shields.io/badge/Maven-3.9%2B-C71A36?logo=apachemaven)

## Overview

Persists merchant settlement accounts with Spring Data JPA and H2, using a repository abstraction and REST read endpoint.

## Author

**Ramu Boya** · [GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Features

- JPA entity mapping
- Spring Data repository
- H2 local database
- Repository query method

## Technology stack

- Java 21
- Spring Boot 4.1.2
- Maven and Spring Boot dependency management
- H2 in-memory database

## Project structure

```text
04-data-jpa/
├── pom.xml
├── README.md
├── src/main/java/com/ram/fintech/merchant/MerchantAccountApplication.java
├── src/main/resources/application.yml
└── src/test/java/com/ram/fintech/merchant/MerchantAccountApplicationTest.java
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
java -jar target/merchant-data-jpa-1.0.0-SNAPSHOT.jar
```

Sample endpoint: `GET /api/merchants/MER-1001`.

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
