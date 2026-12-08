# ADR-001: Modular Architecture

## Status
Accepted

## Context
The Order Workflow application needs to manage order creation, confirmation, payment recording, and cancellation.

The business rules should remain independent of frameworks, databases, and external services.

## Decision
We decided to use a modular architecture with five Maven modules:

- order-domain
- order-application
- order-adapters
- order-tests
- order-workflow (parent module)

The domain module contains business entities, rules, events, and interfaces (ports).

The application module coordinates use cases.

The adapters module provides implementations for external dependencies.

The tests module verifies application behavior.

## Consequences

### Positive
- Business logic is independent of infrastructure.
- Modules are easier to maintain and test.
- External implementations can be replaced without changing domain rules.

### Negative
- More modules and configuration files are required.
- Dependencies between modules need to be managed carefully.