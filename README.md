# Stock-Guard Backend

Production-style Spring Boot backend for Smart Supply Chain Fraud & Inventory Intelligence.

## Tech Stack
- Java 21
- Spring Boot 3
- Maven
- Spring Security + JWT
- Spring Data JPA + MySQL
- Lombok
- Validation
- Swagger/OpenAPI

## Project Structure
`com.stockguard`
- `config`
- `security`
- `common` (`dto`, `exception`, `entity`, `enums`)
- `auth`
- `user`
- `product`
- `warehouse`
- `inventory`
- `order`
- `shipment`
- `fraud`
- `analytics`
- `audit`

## Setup
1. Create MySQL database (or let app auto-create): `stock_guard`.
2. Update DB credentials in `src/main/resources/application.properties`.
3. Run:
   - `./mvnw spring-boot:run` (Linux/macOS)
   - `mvnw.cmd spring-boot:run` (Windows)

## API Base
- `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Core APIs
- `POST /api/auth/register-admin`
- `POST /api/auth/login`
- `POST /api/products`
- `PUT /api/products/{id}`
- `DELETE /api/products/{id}`
- `GET /api/products`
- `POST /api/warehouses`
- `PUT /api/warehouses/{id}`
- `GET /api/warehouses`
- `POST /api/inventory/add`
- `POST /api/inventory/reserve`
- `POST /api/orders`
- `POST /api/orders/{id}/cancel`
- `POST /api/shipments`
- `PUT /api/shipments/{id}/status`
- `POST /api/returns`
- `PUT /api/returns/{id}/decision`
- `GET /api/analytics/top-products`
- `GET /api/analytics/delay-report`
- `GET /api/analytics/fraud-summary`

## Notes
- Uses DTO pattern for all APIs.
- Includes validation and global exception handling.
- Uses RBAC with roles: `ADMIN`, `MANAGER`, `ANALYST`.
- Includes seed data for fraud rules and demo customer in `data.sql`.
