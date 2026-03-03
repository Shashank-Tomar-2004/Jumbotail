# Jumbotail Shipping Charge Estimator

Spring Boot implementation of the assignment from the provided PDF:
- `GET /api/v1/warehouse/nearest`
- `GET /api/v1/shipping-charge`
- `POST /api/v1/shipping-charge/calculate`

Includes:
- In-memory H2 datastore with sample entities
- Extensible pricing using strategy pattern
- Validation + structured exception handling
- API response caching
- Unit/integration tests
- `sample-requests.http` for quick API demo
- `docs/ASSUMPTIONS_AND_BONUS.md` explaining bonus-point coverage

## Tech Stack
- Java 21
- Spring Boot 3.3.x
- Spring Data JPA
- Spring Validation
- Spring Cache
- H2
- JUnit 5 + Spring Test

## Run
```bash
mvn spring-boot:run
```

## Test
```bash
mvn test
```

## H2 Console
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:jumbotaildb`
- Username: `sa`
- Password: `password`

## API Samples

### 1. Nearest warehouse for seller + product
```http
GET /api/v1/warehouse/nearest?sellerId=1&productId=1
```

### 2. Shipping charge from warehouse to customer
```http
GET /api/v1/shipping-charge?warehouseId=1&customerId=1&deliverySpeed=standard&weightKg=5
```

### 3. End-to-end shipping charge calculation
```http
POST /api/v1/shipping-charge/calculate
Content-Type: application/json

{
  "sellerId": 1,
  "customerId": 1,
  "deliverySpeed": "express",
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 2, "quantity": 1 }
  ]
}
```

If `items` are omitted, service defaults to `1.0kg` total weight.
