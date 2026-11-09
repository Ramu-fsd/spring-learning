# Security Policy

## Scope

This repository contains learning examples and portfolio projects. Do not assume that examples are production-ready or suitable for handling confidential or regulated information without additional review.

## Reporting a vulnerability

Please do not publish exploitable details in a public issue. Contact the maintainer through the contact options available on:

https://github.com/ramu-fsd

Include the affected module, commit/version, reproduction steps, impact and any suggested mitigation.

## Secure development expectations

- Keep secrets out of source control.
- Externalize credentials and environment-specific configuration.
- Apply authentication and authorization to exposed endpoints.
- Validate inputs and encode outputs appropriately.
- Use secure transport and appropriate TLS configuration.
- Keep dependencies updated and review known vulnerabilities.
- Avoid logging passwords, tokens, personal data or other secrets.
