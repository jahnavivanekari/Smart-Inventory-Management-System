# Inventory Management System

A full-stack **Inventory Management System** built with **Java 21, Spring Boot, Spring Data JPA, Spring Security, MySQL, and Angular 16**.

## Tech Stack
- **Backend:** Java 21, Spring Boot 3.4.2, Spring Data JPA / Hibernate, Spring Security (Basic Auth + Role-Based Access), Bean Validation, MySQL 8+, JUnit 5 & Mockito, Maven
- **Frontend:** Angular 16, TypeScript, HTML5, CSS3, Reactive Forms, HttpClient

## Architecture
```text
inventory-management-system/
├── backend/
│   ├── src/main/java/com/inventory/
│   │   ├── config/          # SecurityConfig, CorsConfig, DataInitializer
│   │   ├── controller/      # Product, Supplier, Inventory, Dashboard, Auth controllers
│   │   ├── dto/             # Request/Response DTOs
│   │   ├── entity/          # User, Supplier, Product, Inventory, StockTransaction
│   │   ├── exception/       # GlobalExceptionHandler & custom exceptions
│   │   ├── repository/      # Spring Data JPA repositories
│   │   ├── service/         # Business logic with @Transactional
│   │   └── InventoryApplication.java
│   ├── src/main/resources/application.properties
│   ├── src/test/java/com/inventory/service/InventoryServiceTest.java
│   └── pom.xml
├── frontend/
│   ├── angular.json
│   ├── package.json
│   ├── tsconfig.json
│   └── src/app/
│       ├── components/      # dashboard, products, suppliers, inventory
│       ├── models/          # TypeScript interfaces
│       ├── services/        # HttpClient API service
│       ├── app-routing.module.ts
│       ├── app.module.ts
│       └── app.component.*
└── README.md
```

## Setup & Run

### 1. Database (MySQL 8+)
```sql
CREATE DATABASE inventory_db;
```
Set your MySQL password via environment variable or directly in `backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inventory_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD:YOUR_PASSWORD}
```

### 2. Run Backend
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
Runs at `http://localhost:8080`.

### Default Seeded Accounts
| Username | Password | Role |
|---|---|---|
| `admin` | `admin123` | `ADMIN` |
| `staff` | `staff123` | `STAFF` |

### 3. Run Frontend
```bash
cd frontend
npm install
ng serve
```
Runs at `http://localhost:4200`.

## REST API Endpoints
- `POST /api/products` — Create product (ADMIN)
- `GET /api/products` — List all products
- `GET /api/products/{id}` — Get product by ID
- `PUT /api/products/{id}` — Update product (ADMIN)
- `DELETE /api/products/{id}` — Delete product (ADMIN)
- `GET /api/products/search?name=` — Search products by name or SKU
- `POST /api/suppliers` — Create supplier (ADMIN)
- `GET /api/suppliers` — List all suppliers
- `GET /api/suppliers/{id}/products` — View supplier-specific products
- `POST /api/inventory/stock-in` — Add stock
- `POST /api/inventory/stock-out` — Remove stock (prevents negative stock)
- `GET /api/inventory/low-stock` — Low-stock products
- `GET /api/inventory/transactions` — Stock movement history
- `GET /api/dashboard/summary` — Dashboard metrics & recent transactions

## Author
**Abhiram V** — Java Backend Developer | Digital Specialist Engineer
