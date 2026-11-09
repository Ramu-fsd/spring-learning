# Spring Learning

A structured Java portfolio covering the Spring ecosystem, from core framework fundamentals to modern AI integration and production-ready application patterns.

This repository organizes Spring learning into focused modules so each area can evolve independently while sharing consistent coding, documentation, and engineering standards.

## Author

**Rama Boya**

- GitHub: https://github.com/ramu-fsd
- LinkedIn: https://www.linkedin.com/in/ramuboya

## Repository objectives

- Strengthen practical knowledge of the Spring ecosystem.
- Demonstrate enterprise Java application development patterns.
- Explore modern Spring capabilities, including Spring AI and Spring Cloud.
- Document integration, resilience, security, observability, and production concerns.
- Build a recruiter-friendly portfolio with focused examples and clear progression.

## Modules

| Module | Scope |
|---|---|
| [`spring-framework/`](spring-framework/) | IoC container, dependency injection, bean lifecycle, AOP, events, validation and core Spring concepts |
| [`spring-boot/`](spring-boot/) | Auto-configuration, starters, REST APIs, configuration, Actuator, testing and application development |
| [`spring-cloud/`](spring-cloud/) | Distributed systems patterns, service discovery, configuration, gateways, resilience and cloud-native integration |
| [`spring-ai/`](spring-ai/) | LLM integration, prompt engineering, chat clients, embeddings, vector stores, RAG and tool calling |
| [`spring-integration/`](spring-integration/) | Enterprise integration patterns, messaging, adapters, channels and event-driven integration |
| [`spring-production-patterns/`](spring-production-patterns/) | Security, observability, performance, resilience, deployment and production engineering patterns |

## Suggested learning order

1. **Spring Framework** — understand the container and foundational programming model.
2. **Spring Boot** — build independently deployable services and REST APIs.
3. **Spring Integration** — connect applications and external systems using integration patterns.
4. **Spring Cloud** — apply distributed-system patterns across services.
5. **Spring Production Patterns** — strengthen security, reliability, performance and operations.
6. **Spring AI** — integrate AI capabilities into Spring applications.

You can study modules independently when a project or interview topic requires it.

## Technology baseline

- Java 21
- Spring Framework and Spring Boot (use the versions declared by each module)
- Maven where applicable
- REST APIs, messaging and distributed-system concepts
- JUnit and Spring testing support
- Docker / Kubernetes / OpenShift concepts where relevant

Each module README should identify its actual Java version, Spring version, dependencies, prerequisites and run instructions. Do not assume every example uses an identical dependency set.

## Repository structure

```text
spring-learning/
├── spring-ai/
├── spring-boot/
├── spring-cloud/
├── spring-framework/
├── spring-integration/
├── spring-production-patterns/
├── docs/
├── .editorconfig
├── .gitattributes
├── .gitignore
├── CODE_OF_CONDUCT.md
├── CONTRIBUTING.md
├── LICENSE
├── README.md
└── SECURITY.md
```

## Engineering guidelines

- Prefer clear, maintainable, testable code over unnecessary complexity.
- Keep examples focused on one concept or engineering pattern.
- Include meaningful tests and explain important design decisions.
- Externalize configuration and never commit secrets.
- Document trade-offs, failure scenarios and operational considerations.
- Keep module-level documentation aligned with the implementation.

## Getting started

1. Clone this repository.
2. Choose a module from the table above.
3. Read that module's README and prerequisites.
4. Import the relevant Maven project into your IDE.
5. Build and run using the commands documented inside that module.
6. Run the tests and review the accompanying explanations.

The root repository does not prescribe a single command for all modules because each module may contain multiple independent examples.

## License

This repository is licensed under the MIT License. See [LICENSE](LICENSE).
