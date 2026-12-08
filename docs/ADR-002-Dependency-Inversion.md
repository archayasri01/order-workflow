# ADR-002: Dependency Inversion Principle

## Status
Accepted

## Context
The order workflow needs external services for:
- Saving and retrieving orders.
- Sending notifications.
- Getting the current date and time.

Directly connecting business logic to specific implementations would make the system difficult to test and maintain.

## Decision
We decided to apply the Dependency Inversion Principle.

The domain module defines interfaces (ports):

- OrderRepository
- NotificationPort
- TimeProvider

The adapters module implements these interfaces:

- InMemoryOrderRepository
- ConsoleNotificationAdapter
- SystemTimeAdapter

The application service depends on interfaces rather than concrete implementations.

## Consequences

### Positive
- Implementations can be replaced easily.
- Business logic remains independent of infrastructure.
- Unit testing becomes easier.
- Dependencies are loosely coupled.

### Negative
- Additional interfaces and implementation classes are required.
- The architecture may initially seem more complex.