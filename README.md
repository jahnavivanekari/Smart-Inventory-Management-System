
# Smart Inventory Sync

**A Full-Stack Inventory Management and Stock Tracking System**

Smart Inventory Sync is a full-stack application designed to simplify inventory operations, manage product information, track stock movements, and monitor inventory levels. It uses a Spring Boot backend with RESTful APIs, a MySQL database, and an Angular frontend.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Relational database |
| Angular 16 | Frontend framework |
| TypeScript | Frontend programming |
| Maven | Dependency management |
| Postman | API testing |
| Git & GitHub | Version control |

## Key Features

- **Product Management:** Create, update, view, delete, and search products.
- **Inventory Tracking:** Monitor available stock quantities.
- **Stock Management:** Record stock additions and removals.
- **Supplier Management:** Maintain supplier information and product associations.
- **Low Stock Monitoring:** Identify products below their minimum stock threshold.
- **Transaction History:** Maintain records of inventory movements.
- **Dashboard:** View important inventory statistics.
- **RESTful APIs:** Enable communication between frontend and backend.

## Application Architecture

```text
Smart-Inventory-Sync/
│
├── backend/
│   ├── src/main/java/
│   │   └── com/inventory/
│   │       ├── controller/
│   │       ├── service/
│   │       ├── repository/
│   │       ├── entity/
│   │       ├── dto/
│   │       ├── exception/
│   │       └── config/
│   │
│   ├── src/main/resources/
│   │   └── application.properties
│   │
│   └── pom.xml
│
├── frontend/
│   └── src/app/
│       ├── components/
│       ├── services/
│       ├── models/
│       └── app-routing.module.ts
│
└── README.md
```

## Database Design

The application uses MySQL to store and manage inventory data.

| Entity | Description |
|---|---|
| User | Stores user information |
| Product | Stores product details |
| Supplier | Stores supplier information |
| Inventory | Maintains stock quantities |
| StockTransaction | Tracks stock movements |

## Getting Started

### Prerequisites

Make sure you have installed:

- JDK 21
- Maven
- MySQL 8+
- Node.js and npm
- Angular CLI 16
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/smart-inventory-sync.git

cd smart-inventory-sync
```

### 2. Create MySQL Database

```sql
CREATE DATABASE inventory_db;
```

### 3. Configure Database Connection

Update `backend/src/main/resources/application.properties`:

```properties
spring.application.name=smart-inventory-sync

spring.datasource.url=jdbc:mysql://localhost:3306/inventory_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Use environment variables for credentials and never commit passwords to GitHub.

### 4. Run Backend

```bash
cd backend

mvn clean install

mvn spring-boot:run
```

Backend runs at:

`http://localhost:8080`

### 5. Run Frontend

Open another terminal:

```bash
cd frontend

npm install

ng serve
```

Frontend runs at:

`http://localhost:4200`

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Add a product |
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve product by ID |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |
| POST | `/api/suppliers` | Add a supplier |
| GET | `/api/suppliers` | Retrieve suppliers |
| POST | `/api/inventory/stock-in` | Add stock |
| POST | `/api/inventory/stock-out` | Remove stock |
| GET | `/api/inventory/low-stock` | Retrieve low-stock products |
| GET | `/api/inventory/transactions` | View stock transactions |
