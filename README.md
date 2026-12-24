# 🔐 File-Vault — Secure File Storage & Download Audit Backend

**File-Vault** is a secure document vault API built with **Java 17** and **Spring Boot 3**, designed for validated file uploads, filtered search, download auditing via Spring AOP, and scheduled storage cleanup.

---

## ✨ Key Features

* **Secure File Management (`FileController`):** Upload, download, filter, and delete files with Spring Security protection (`SecurityConfig`).
* **Deep MIME-Type Validation:** Inspects actual file bytes using **Apache Tika** (`tika-core`) rather than trusting file extensions.
* **AOP Download Auditing:** Custom `@AuditLog` annotation and `FileAuditAspect` automatically log download activity into `FileDownloadAudit` (`FileDownloadAuditRepository`).
* **Dynamic Filtering & Pagination:** Flexible file search using JPA Specifications (`FileEntitySpecificationMapper`, `PagesRequest`, `FileFilterResponse`).
* **Automated Retention Cleanup:** Background `FileCleanupScheduler` cleans up expired or deleted file records automatically.
* **Centralized Error Handling:** Clean business exceptions via `MyBusinessException`, `ExceptionConstantEnum`, and `GlobalExceptionHandler`.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| **Language & Framework** | Java 17, Spring Boot 3.3, Spring Web, Spring Security, Spring AOP |
| **File Inspection** | Apache Tika (`tika-core`) |
| **Database & Docs** | PostgreSQL, Spring Data JPA, Springdoc OpenAPI 3 (Swagger UI), Lombok |
| **Infrastructure** | Docker Compose |

---

## 📂 Project Structure

```text
src/main/java/com/example/filevault/
├── config/       # SecurityConfig, @AuditLog, FileAuditAspect (AOP)
├── controller/   # FileController
├── entity/       # FileEntity, FileDownloadAudit
├── exception/    # GlobalExceptionHandler, MyBusinessException, ExceptionConstantEnum
├── mapper/       # FileEntitySpecificationMapper
├── model/        # FileRequest, FileResponse, FileDownloadResponse, FileFilterResponse, PagesRequest
├── repository/   # FileRepository, FileDownloadAuditRepository
├── scheduler/    # FileCleanupScheduler
└── service/      # FileService
```

---

## 🚀 Getting Started

### 1. Start PostgreSQL
```bash
docker compose up -d
```

### 2. Run the Application
```bash
./mvnw spring-boot:run
```

### 3. Open Swagger UI
```text
http://localhost:8080/swagger-ui/index.html
```
