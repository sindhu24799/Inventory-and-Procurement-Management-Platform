# Enterprise Inventory & Procurement Management Platform

Backend foundation built with **Java 21**, **Spring Boot 3**, **MySQL**, **Maven**, **Spring Data JPA**, **Spring Security**, and **JWT**.

## Folder Structure

```
inventory-procurement-platform/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/com/enterprise/ipms/
    │   │   ├── InventoryProcurementApplication.java
    │   │   ├── config/              # Application & web configuration
    │   │   ├── controller/            # REST API layer
    │   │   ├── service/               # Business contracts (interfaces)
    │   │   ├── serviceimpl/         # Business logic implementations
    │   │   ├── repository/          # Data access (Spring Data JPA)
    │   │   ├── entity/              # JPA entities
    │   │   ├── dto/
    │   │   │   ├── common/          # Shared response wrappers
    │   │   │   ├── request/         # Inbound DTOs
    │   │   │   └── response/        # Outbound DTOs
    │   │   ├── security/            # JWT & Spring Security
    │   │   └── exception/           # Global error handling
    │   └── resources/
    │       ├── application.properties
    │       ├── application-dev.properties
    │       └── application-prod.properties
    └── test/
        ├── java/com/enterprise/ipms/
        └── resources/application-test.properties
```

## Package Responsibilities

| Package | Responsibility |
|---------|----------------|
| `controller` | HTTP mapping, validation triggers, response wrapping |
| `service` | Business operation contracts |
| `serviceimpl` | Business rules, transactions, orchestration |
| `repository` | Database queries via JPA |
| `entity` | Persistence model |
| `dto` | API boundary objects (never expose entities directly) |
| `security` | Authentication, authorization, JWT |
| `config` | Beans, CORS, auditing |
| `exception` | Centralized error handling |

## Prerequisites

- **JDK 21** (required — the project does not compile on JDK 22+)
- Maven 3.9+
- MySQL 8.x

```bash
# macOS example — point JAVA_HOME to JDK 21 before building
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home
```

## Database Setup

```sql
CREATE DATABASE ipms_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## Configuration

Set environment variables or edit `application.properties`:

| Variable | Default | Description |
|----------|---------|-------------|
| `DB_HOST` | `localhost` | MySQL host |
| `DB_PORT` | `3306` | MySQL port |
| `DB_NAME` | `ipms_db` | Database name |
| `DB_USERNAME` | `root` | Database user |
| `DB_PASSWORD` | `root` | Database password |
| `JWT_SECRET` | (see properties) | HS256 secret (min 256 bits) |
| `SPRING_PROFILES_ACTIVE` | `dev` | Active profile |

## Build & Run

```bash
# Compile
mvn clean compile

# Run tests (uses in-memory H2)
mvn test

# Start application (requires MySQL)
mvn spring-boot:run
```

Health check: `GET http://localhost:8080/api/v1/health`

## Enterprise Best Practices Applied

1. **Layered architecture** — strict separation: Controller → Service → Repository
2. **DTO boundary** — entities never leak to the API layer
3. **Interface-driven services** — `service` + `serviceimpl` packages for testability
4. **Centralized exceptions** — `GlobalExceptionHandler` with structured `ErrorResponse`
5. **Audit fields** — `BaseEntity` with `createdAt`, `updatedAt`, `createdBy`, `updatedBy`
6. **Stateless security** — JWT-based, no server sessions
7. **Profile-based config** — `dev`, `prod`, `test` profiles
8. **Externalized secrets** — credentials via environment variables
9. **API versioning** — `/v1/` prefix on all endpoints
10. **Consistent responses** — `ApiResponse<T>` wrapper for success payloads
11. **Open session in view disabled** — prevents lazy-loading issues in controllers
12. **Validation ready** — `spring-boot-starter-validation` on classpath

## Next Steps

Business modules to implement:

- Authentication & User Management
- Inventory Management
- Supplier Management
- Purchase Requisition & Purchase Order
- Goods Receipt & Stock Movement
- Reporting & Audit Trail
