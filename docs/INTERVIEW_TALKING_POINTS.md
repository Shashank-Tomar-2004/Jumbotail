# Interview And Demo Talking Points

## 60-Second Pitch
I built a Spring Boot service for a B2B kirana marketplace that calculates shipping charges based on nearest warehouse, route distance, shipment weight, transport mode, and delivery speed. I focused on production-style design with validation, error handling, extensibility through strategy patterns, caching for performance, and tests for reliability.

## 5-Minute Demo Flow
1. Show endpoint 1: nearest warehouse lookup.
2. Show endpoint 2: warehouse-to-customer shipping with `standard` and `express`.
3. Show endpoint 3: seller-to-customer end-to-end calculation using item list.
4. Trigger one error case (unsupported location / invalid param).
5. Briefly show test files and strategy classes.

## Why This Design
- Transport-mode and delivery-speed logic are isolated using strategies, so adding a new mode/speed needs a new policy class only.
- Services remain focused and composable:
  - `WarehouseService` handles nearest lookup.
  - `ShippingChargeService` handles pricing composition.
- Global exception handler keeps API contracts consistent.

## Performance Considerations
- Read-heavy endpoints are cached:
  - nearest warehouse by seller + product
  - shipping charge by warehouse + customer + speed + weight
- Cache can later be switched to Redis with minimal code change.

## Scalability Path (if asked)
- Replace H2 with PostgreSQL.
- Add warehouse capacity and inventory constraints.
- Async event for order placement.
- Add observability: metrics, logs, tracing.
- Add auth and seller/customer tenancy controls.

## Tradeoffs Acknowledged
- Current nearest-warehouse uses geographic distance only, not road/traffic time.
- Price calculation uses deterministic rules from assignment; real systems may include slab pricing, fuel surcharge, and route restrictions.
- For endpoint 3, items are optional; absent items default to `1kg` to keep API usable while still supporting realistic item-based weight.

## Common Questions You Can Answer
1. How do you add a new transport mode?
Add a new `TransportRatePolicy` implementation and threshold logic.
2. How are invalid requests handled?
Validation annotations + centralized exception mapping with clear error codes.
3. How do you ensure correctness?
Unit tests for critical math and integration tests for API behavior and edge cases.
