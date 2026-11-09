# 04 – File Inbound Channel Adapter

**Author:** Ramu Boya

## Overview

Polls a local clearing directory for CSV files and logs the name of each detected file.

## Key concepts

- File inbound adapter polls every three seconds.
- Filename filter accepts `*.csv`.
- Input directory is `work/inbound` under the module working directory.

## Run

```powershell
cd 04-file-integration
mvn clean verify
mvn spring-boot:run
```

Context-load smoke test is included.

## Test

```powershell
mvn test
```

Start the app, create `work/inbound/settlement-001.csv`, and inspect the application console.

Use synthetic data. For production, add idempotency, durable retries, observability,
security controls and operational recovery procedures.
