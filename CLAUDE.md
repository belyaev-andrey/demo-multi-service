# Demo Multi-Service

A microservice application to sell tickets to people. It consists of two services: person-service and ticket-service.
Each service is a separate Spring Boot application with REST API following DDD architecture.
Services use the same PostgreSQL database but different schemas.

## Tech Stack

- Java 17
- Spring Boot 4.0.2
- Spring Modulith 2.0.2
- Spring Data JDBC
- Spring Web MVC
- PostgreSQL
- Docker Compose for local development
- Testcontainers for integration testing
- Liquibase for database migrations
- MapStruct for mapping between DTOs and domain objects

## Build & Run

```bash
# Build the entire project
./mvnw clean install

# Run person-service (port 8081)
./mvnw -pl person-service spring-boot:run

# Run ticket-service (port 8082)
./mvnw -pl ticket-service spring-boot:run

# Run tests
./mvnw test
```

## Project Structure

```
demo-multi-service/
├── pom.xml                 # Parent POM
├── compose.yaml            # Docker Compose for PostgreSQL
├── person-service/         # Person management service (port 8081)
│   └── src/main/java/org/jb/person/
│       ├── domain/         # Domain layer (model, repository interface)
│       ├── application/    # Application layer (services)
│       ├── infrastructure/ # Infrastructure layer (persistence, mappers)
│       └── interfaces/     # Interface layer (REST controllers, DTOs)
└── ticket-service/         # Ticket management service (port 8082)
    └── src/main/java/org/jb/ticket/
        ├── domain/
        ├── application/
        ├── infrastructure/
        └── interfaces/
```

## REST API

### Person Service (port 8081)
- `POST /api/persons` - Create person
- `PUT /api/persons/{id}` - Update person
- `DELETE /api/persons/{id}` - Delete person
- `GET /api/persons` - Get all persons
- `GET /api/persons/{id}` - Get person by ID
- `GET /api/persons/search?name={name}` - Search by name

### Ticket Service (port 8082)
- `POST /api/tickets` - Create ticket
- `PUT /api/tickets/{id}` - Update ticket
- `DELETE /api/tickets/{id}` - Delete ticket
- `GET /api/tickets` - Get all tickets
- `GET /api/tickets/{id}` - Get ticket by ID
- `GET /api/tickets/search?performer={name}` - Search by performer

## Database

- PostgreSQL with two schemas: `person` and `ticket`
- Liquibase manages migrations for each service independently
- Docker Compose starts PostgreSQL automatically when running services
