# Version Strategy

- Java language level: 21.
- Spring Framework: 7.0.10 (stable release line used when this repository was generated).
- JUnit Jupiter: 6.0.1.
- H2: 2.4.240 in database-backed modules.
- Maven: 3.9+.

Before upgrading, check the official Spring Framework supported-version page and confirm compatibility across Spring, Java, JUnit, H2 and Maven plugins. Keep each standalone module's versions aligned unless a module explicitly documents a reason to differ. Do not use preview or snapshot dependencies for the baseline learning path.
