# Version strategy

This repository pins Spring Boot `4.1.2` and imports Spring Cloud BOM `2025.1.4`.
The Spring Cloud 2025.1 line supports Boot 4.0.x and 4.1.x. Keep the BOM aligned
with the Boot parent and upgrade both only after checking the official compatibility
matrix and release notes. Avoid mixing artifacts from different Spring Cloud trains.
