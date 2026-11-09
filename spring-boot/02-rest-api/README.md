# REST API – Payment instruction API

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.2-6DB33F?logo=springboot)
![Build](https://img.shields.io/badge/Maven-3.9%2B-C71A36?logo=apachemaven)

## Overview

REST payment creation and retrieval with DTOs, Bean Validation and centralized error mapping.

## Author

**Ramu Boya** · [GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

## Features

- REST controller and HTTP status codes
- Jakarta validation
- Request/response DTOs
- Centralized exception handling

## Technology stack

- Java 21
- Spring Boot 4.1.2
- Maven and Spring Boot dependency management


## Project structure

```text
02-rest-api/
├── pom.xml
├── README.md
├── src/main/java/com/ram/fintech/payment/PaymentApiApplication.java

└── src/test/java/com/ram/fintech/payment/PaymentApiApplicationTest.java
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
java -jar target/payment-rest-api-1.0.0-SNAPSHOT.jar
```

Base path: `/api/payments`. POST creates a payment; GET retrieves it by ID.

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
