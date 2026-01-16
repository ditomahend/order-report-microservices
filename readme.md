# Order & Reporting Microservices

## 📌 Overview
This project is a **mini backend system** built as part of a technical test for a **Middle Backend Developer** position.

The system demonstrates:
- Spring IoC & layered architecture
- Java Stream usage in business logic
- **Intermediate Native SQL Query** for reporting
- **Microservices architecture** (Order Service & Reporting Service)
- **Containerization using Docker & Docker Compose**

The application consists of **two independent Spring Boot microservices** that share the same PostgreSQL database.

---

## 🧱 Architecture

```
Client (Swagger / REST)
        |
        |----> Order Service (Transactional / Write)
        |
        |----> Reporting Service (Read-only / Analytics)
                  |
               PostgreSQL
```

### Design Notes
- Services are **independent** and do **not call each other directly**
- Reporting Service is **read-only** and optimized for heavy SQL queries
- Shared database is used for simplicity (acceptable for technical test scope)

---

## 🧩 Services

### 1️⃣ Order Service
**Purpose:** Handle transactional operations

**Responsibilities:**
- Create Product
- Create Order (multiple products per order)
- Calculate order total using Java Stream

**Tech:**
- Spring Boot
- Spring Data JPA
- Java Stream
- PostgreSQL

Runs on:
```
http://localhost:8080
```

---

### 2️⃣ Reporting Service
**Purpose:** Provide analytical & reporting endpoints

**Responsibilities:**
- Top selling products report
- Revenue aggregation using Native SQL

**Key Point:**
- Uses **Native SQL + Projection** (no Object[]) for type-safe reporting

Runs on:
```
http://localhost:8081
```

---

## 🛠 Tech Stack

- Java 17 (LTS)
- Spring Boot 3.x
- Spring Data JPA
- PostgreSQL 16
- Docker & Docker Compose
- Swagger / OpenAPI (springdoc)

---

## 🚀 How to Run (Docker)

### Prerequisites
- Docker Desktop installed
- Docker Compose enabled

### Steps

```bash
# From project root
docker compose up --build
```

This will start:
- PostgreSQL
- Order Service
- Reporting Service

---

## 🌐 API Documentation (Swagger)

Once containers are running:

### Order Service
```
http://localhost:8080/swagger-ui.html
```

### Reporting Service
```
http://localhost:8081/swagger-ui.html
```

---

## 🧪 Example Flow

1. Create Product
2. Create Order (with multiple products)
3. Query reports from Reporting Service

---

## 📊 Example Reporting Query (Native SQL)

```sql
SELECT
    p.id AS productId,
    p.name AS productName,
    SUM(oi.qty) AS totalSold,
    SUM(oi.qty * oi.price) AS revenue
FROM order_item oi
JOIN product p ON p.id = oi.product_id
GROUP BY p.id, p.name
ORDER BY revenue DESC;
```

This query demonstrates:
- JOIN
- GROUP BY
- Aggregate functions (SUM)
- Business-oriented reporting

---

## 🐳 Containerization

- Each service has its own `Dockerfile`
- Services are orchestrated using `docker-compose.yml`
- PostgreSQL runs as a separate container

---

## 📁 Project Structure

```
order-project/
 ├── docker-compose.yml
 ├── order-service/
 │   ├── Dockerfile
 │   └── src/
 └── report-service/
     ├── Dockerfile
     └── src/
```

---

## 📝 Notes

- Database schema is managed by Order Service
- Reporting Service disables DDL auto generation (`ddl-auto=none`)
- Java version is consistent across build & runtime (Java 17)

---

## ✅ Conclusion

This project is designed to showcase **real-world backend practices** within a reasonable technical test scope, focusing on code clarity, architecture, and production-readiness.

---

Thank you for reviewing 🙏

