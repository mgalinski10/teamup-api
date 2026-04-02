# TeamUp API

Backend for a team sports event platform — users can create and join sports events, coordinate at facilities, and get real-time updates.

## Stack

- **Java 17** + **Spring Boot 3**
- **PostgreSQL** with Spring Data JPA
- **Spring Security** + JWT authentication
- **WebSocket** (STOMP) for real-time notifications
- **Docker** / Docker Compose for local dev

## Architecture

The project follows **Domain-Driven Design** with a clean 4-layer structure:

```
domain/         → business logic, value objects, aggregate roots, repository interfaces
application/    → use cases, DTOs, application services
api/            → REST controllers, request/response models, global error handling
infrastructure/ → JPA adapters, JWT, WebSocket publisher, file storage, Spring config
```

Domain is completely isolated from infrastructure — repositories are defined as interfaces in the domain layer and implemented in the infrastructure layer. Value objects (e.g. `EventTitle`, `PlayersLimit`, `Email`) enforce invariants at the type level.

## Running locally

```bash
docker compose up -d   # start PostgreSQL
./mvnw spring-boot:run
```

API docs available at `http://localhost:8080/swagger-ui.html`.

# Testing

TODO