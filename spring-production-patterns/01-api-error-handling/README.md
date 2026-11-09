# 01 – API Error Handling and Validation

**Author:** Ramu Boya

## Overview

Defines a stable REST error contract using Bean Validation and RFC-style Problem Details.

## Concepts

- Validates payment reference, positive amount and three-character currency.
- Uses `@RestControllerAdvice` for consistent validation errors.
- Returns structured Problem Details instead of exposing stack traces.

## Run and test

```powershell
cd 01-api-error-handling
mvn clean verify
mvn spring-boot:run
```

POST `http://localhost:8101/api/payments` with JSON `{"reference":"PAY-1001","amount":1250.00,"currency":"INR"}`. Try amount `0` to see a 400 Problem Details response.

```powershell
mvn test
```



## Production considerations

Review security, scalability, failure behavior, observability and data consistency
before adapting this learning example for production.
