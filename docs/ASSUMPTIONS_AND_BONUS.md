# Assumptions And Bonus Items

## Assumptions
- `GET /api/v1/shipping-charge` accepts optional `weightKg` because rate is `Rs per km per kg`.
- `POST /api/v1/shipping-charge/calculate` supports `items` for realistic weight calculation.
- If `items` are absent, default total weight is `1.0kg`.
- A customer can be marked `serviceable=false` to represent unsupported delivery location.

## Bonus Items Covered
- Design patterns:
  - Strategy pattern for transport-mode rate policies.
  - Strategy pattern for delivery-speed surcharge policies.
  - Resolver classes for open/closed extension.
- Testing:
  - Unit test for distance calculation.
  - Integration tests for all required APIs + error edge case.
- Caching:
  - `nearestWarehouse` and `shippingCharge` responses are cached using Spring Cache.
- Clean code:
  - Layered structure (`api`, `service`, `pricing`, `repository`, `entity`).
  - Structured exception handling with machine-readable error codes.
