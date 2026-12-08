# Order Workflow Architecture

```mermaid
flowchart TD
    A[Client] --> B[Application Layer]
    B --> C[Domain Layer]
    B --> D[Ports / Interfaces]
    D --> E[In-Memory Repository]
    D --> F[Console Notification Adapter]
    D --> G[System Time Adapter]

    C --> H[Order Entity]
    C --> I[Domain Events]
    C --> J[Business Rules]
``` 

## Module Responsibilities

- **Application Layer:** Coordinates order operations.
- **Domain Layer:** Contains business rules and domain events.
- **Adapters:** Provide implementations for repository, notification and time interfaces.
- **Tests:** Verify application behavior and adapter functionality.