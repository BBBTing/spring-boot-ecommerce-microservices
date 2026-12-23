# Spring Boot E-Commerce Microservices Suite

A multi-service e-commerce backend built with **Java 17**, **Spring Boot 3.4**, and **Spring Cloud 2024**, featuring Eureka service discovery and decoupled RESTful microservices.

## Architecture Overview

```mermaid
flowchart TB
    Eureka["Naming Server (Eureka)\nPort 8761"]
    Catalog["Product Catalog Service\nPort 8081"]
    Cart["Shopping Cart Service\nPort 8082"]
    Order["Order Processing Service\nPort 8083"]
    ExRate["Exchange Rate Service\nPort 8081 (Standalone Pair)"]
    Conv["Currency Conversion Service\nPort 8082 (Standalone Pair)"]

    Catalog --> Eureka
    Cart --> Eureka
    Order --> Eureka
    Order -.-> Cart
    Order -.-> Catalog
    Conv -.-> ExRate
```

## Services

| Directory | Spring Application Name | Default Port | Responsibility |
| :--- | :--- | :---: | :--- |
| `naming-server` | Eureka Naming Server | `8761` | Central service registry & discovery |
| `product-catalog-service` | `ProductCatalogService` | `8081` | Product catalog & inventory REST endpoints |
| `shopping-cart-service` | `ShoppingCartService` | `8082` | Shopping cart & line-item management |
| `order-processing-service` | `OrderProcessingService` | `8083` | Order creation & checkout workflow |
| `exchange-rate-service` | `exchangerate-service` | `8081` | Currency exchange rate provider |
| `currency-conversion-service` | `currencyconversion-service` | `8082` | Currency conversion client service |

> **Note**: `exchange-rate-service` and `currency-conversion-service` form a standalone currency microservice pair; if running alongside `product-catalog-service` and `shopping-cart-service`, override their ports via `--server.port=8084` / `--server.port=8085`.

## Tech Stack
- **Language**: Java 17
- **Frameworks**: Spring Boot 3.4.4, Spring Cloud 2024.0.1 (Netflix Eureka, Spring Data REST, Spring Web, Actuator)
- **Build Tool**: Apache Maven (`./mvnw` / `mvnw.cmd`)

## Running Locally

1. **Start the Naming Server first**:
   ```bash
   cd naming-server
   ./mvnw spring-boot:run
   ```
   Verify Eureka dashboard at `http://localhost:8761`.

2. **Start the E-Commerce Services** (in separate terminals):
   ```bash
   cd product-catalog-service && ./mvnw spring-boot:run
   cd shopping-cart-service && ./mvnw spring-boot:run
   cd order-processing-service && ./mvnw spring-boot:run
   ```

3. **Run Tests** (per service):
   ```bash
   ./mvnw test
   ```
