# Bmocode Task App

A task management REST API built with Spring Boot.

## Tech Stack

- Java 25
- Spring Boot 4.0.5
- Spring Data JPA
- H2 Database (in-memory)
- Bean Validation
- Docker Compose (frontend UI)

## API Endpoints

Base path: `/api/v1/tasks`

| Method   | Path          | Description       |
|----------|---------------|-------------------|
| `POST`   | `/`           | Create a task     |
| `GET`    | `/`           | List all tasks    |
| `PUT`    | `/{id}`       | Update a task     |
| `DELETE` | `/{id}`       | Delete a task     |

## Getting Started

### Prerequisites

- Java 25+
- Maven

### Run the application

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

### Run with the frontend UI

```bash
docker compose -f docoker-compose.yml up -d
./mvnw spring-boot:run
```

The UI will be available at `http://localhost:3000`.

## Project Structure

```
com.bmocode.task
├── controller/          # REST controllers and exception handling
├── domain/
│   ├── dto/             # Data transfer objects
│   └── entity/          # JPA entities
├── exception/           # Custom exceptions
├── mapper/              # DTO <-> Entity mappers
├── repository/          # Spring Data repositories
└── service/             # Business logic
```