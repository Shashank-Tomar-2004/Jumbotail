# Jumbotail Internship Assignment Submission Guide

## Project Title
E-Commerce Shipping Charge Estimator

## Problem Solved
Implemented APIs for:
1. Finding the nearest warehouse for a seller and product.
2. Calculating shipping charge from warehouse to customer.
3. End-to-end shipping charge calculation for seller and customer.

## Tech Stack
- Java 21
- Spring Boot 3
- Spring Data JPA + H2
- Spring Validation
- Spring Cache
- JUnit 5 + MockMvc

## API Endpoints
1. `GET /api/v1/warehouse/nearest?sellerId={id}&productId={id}`
2. `GET /api/v1/shipping-charge?warehouseId={id}&customerId={id}&deliverySpeed={standard|express}&weightKg={value}`
3. `POST /api/v1/shipping-charge/calculate`

## Core Engineering Decisions
- Layered architecture (`api`, `service`, `repository`, `entity`, `pricing`).
- Distance computed using Haversine formula.
- Structured error handling with machine-readable error codes.
- Input validation for query params and request body.
- Seeded realistic sample data for fast demo.

## Bonus Coverage
- Design patterns:
  - Strategy pattern for transport pricing policies.
  - Strategy pattern for delivery-speed surcharge policies.
- Caching:
  - Nearest warehouse result cache.
  - Shipping charge result cache.
- Testing:
  - Unit tests for distance logic.
  - Integration tests covering all major APIs and edge cases.

## Edge Cases Handled
- Missing parameters.
- Invalid delivery speed.
- Invalid/non-positive weight.
- Seller, customer, product, or warehouse not found.
- Product-seller mismatch.
- No active warehouses.
- Unsupported delivery location (`serviceable=false`).

## Local Run Steps
1. Install Java 21, Maven, and Git.
2. Run `mvn test`.
3. Run `mvn spring-boot:run`.
4. Use `sample-requests.http` to demo endpoints.

## Files To Highlight During Review
- `src/main/java/com/jumbotail/shipping/api/*`
- `src/main/java/com/jumbotail/shipping/service/*`
- `src/main/java/com/jumbotail/shipping/pricing/*`
- `src/test/java/com/jumbotail/shipping/*`
- `docs/ASSUMPTIONS_AND_BONUS.md`

## Suggested Submission Message
Hi Team,

Please find my submission for the Shipping Charge Estimator assignment. I implemented all required APIs and included bonus improvements such as extensible pricing design (strategy pattern), caching, structured error handling, and tests for key flows and edge cases.

Project includes:
- Full Spring Boot implementation
- In-memory datastore with seeded entities
- Unit + integration tests
- API request samples and documentation

Thank you for reviewing my submission.
