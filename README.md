# File-Vault

A secure document and file storage backend built with **Java 17** and **Spring Boot 3**, featuring Spring Security authentication, AOP auditing, and Apache Tika MIME-type validation.

## Tech Stack
- **Core:** Java 17, Spring Boot 3.3, Spring Web, Spring Security, Spring AOP, Validation
- **File Validation:** Apache Tika
- **Data & Docs:** PostgreSQL, Spring Data JPA, Springdoc OpenAPI 3 (Swagger UI), Docker Compose

## Quick Start
```bash
docker compose up -d
./mvnw spring-boot:run
```