# Order Workflow System
![Maven Build](https://github.com/archayasri01/order-workflow/actions/workflows/maven.yml/badge.svg)
A Java 17 multi-module order management application built using **Clean Architecture**, **Maven**, and **JUnit 5**.

## Overview

This project demonstrates an order lifecycle with business rules, domain events, dependency inversion, and independent adapters.
## Architecture Diagram

[View the Clean Architecture diagram](docs/architecture.md)
## Features

- Create and manage orders
- Add order lines with quantity and price validation
- Confirm orders
- Record payments
- Cancel orders
- Calculate order totals using `BigDecimal`
- Generate domain events
- Use in-memory repository and console notification adapters
- Inject time through a TimeProvider interface

## Order Lifecycle

`DRAFT → CONFIRMED → PAID`

An order can also be cancelled when the business rules allow it.

## Architecture

The project follows Clean Architecture with four Maven modules:

| Module | Responsibility |
|---|---|
| `order-domain` | Business rules, entities, events and ports |
| `order-application` | Application services and commands |
| `order-adapters` | Repository, notification and time adapters |
| `order-tests` | Application-level tests |

## Technologies

- Java 17
- Maven
- JUnit 5
- Git and GitHub
- Clean Architecture
- Dependency Inversion Principle

## Testing

Run all tests from the project root:

```bash
mvn clean install
```

The project currently has 10 passing tests.

## Architecture Decision Records

The `docs` folder contains architecture decisions covering:

- Architecture
- Dependency Inversion
- Repository and Testing

## Author

**Archayasri K**

GitHub: [archayasri01](https://github.com/archayasri01)