# ADR-003: Repository Implementation and Testing Strategy

## Status
Accepted

## Context
The Order Workflow application needs to store orders and verify business rules.

Using a real database during initial development would introduce unnecessary infrastructure complexity.

## Decision
We decided to use an in-memory repository implemented using Java HashMap.

The InMemoryOrderRepository class implements the OrderRepository interface.

JUnit 5 is used to test the application and domain behavior.

The tests cover:
- Order creation.
- Order confirmation.
- Payment recording.
- Order cancellation.
- Preventing cancellation of paid orders.
- Preventing confirmation of empty orders.

## Consequences

### Positive
- Tests execute quickly.
- No external database is required.
- Business rules can be tested independently.
- Repository implementation can later be replaced with a database adapter.

### Negative
- In-memory data is lost when the application stops.
- It is not suitable for persistent production storage.