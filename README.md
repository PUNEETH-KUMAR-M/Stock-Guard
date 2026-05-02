# Stock-Guard Backend

![Swagger UI Preview](docs/swagger-ui.png)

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
1. Copy `.env.example` to `.env`.
2. Update values in `.env` (especially `DB_PASSWORD` and `JWT_SECRET`).
3. Run:
   - `./mvnw spring-boot:run` (Linux/macOS)
   - `mvnw.cmd spring-boot:run` (Windows)

### Environment Variables

The app reads config from environment variables with local defaults:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`
- `JWT_EXPIRATION_MS`
- `JPA_DDL_AUTO`
- `JPA_SHOW_SQL`

## Docker Setup

Run app + MySQL together:

- `docker compose up --build`

Services:
- App: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

To stop:
- `docker compose down`

To stop and remove DB volume:
- `docker compose down -v`

## CI

GitHub Actions workflow is added at `.github/workflows/ci.yml`.

On every push and pull request, it:
- Starts MySQL service
- Sets required environment variables
- Runs `./mvnw test`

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
