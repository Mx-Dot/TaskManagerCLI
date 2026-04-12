# JelloAPI

## TODO

- [ ] Add a mapper class for converting `Task` entities to `TaskResponse` DTOs so the `user` field is not exposed in API
  responses.
- [ ] Review all response payloads to ensure sensitive entity data is never returned directly.
- [ ] Add DTOs/mappers for any remaining endpoints that still return entities.
- [ ] Add API examples for authentication and task endpoints.
- [ ] Add test coverage for mapper and response-layer behavior.
- [ ] Document environment variables and local setup more clearly.

---

A RESTful backend API for task management and authentication, built with **Spring Boot**, **Spring Security**, **Spring
Data JPA**, **Flyway**, **PostgreSQL**, and **Java 17**.

---

## Features

- User registration and login
- JWT-based authentication
- Refresh token support
- Logout and token revocation
- Task CRUD operations
- Task completion toggle
- Validation for request payloads
- Global exception handling
- Flyway database migrations
- Health and metrics support via Spring Boot Actuator

---

## Tech Stack

- **Java 17**
- **Spring Boot 4.0.5**
- **Spring MVC / Spring Web**
- **Spring Data JPA**
- **Spring Security**
- **Flyway**
- **PostgreSQL**
- **Lombok**
- **JUnit 5**
- **Gradle**

---

## Project Structure

- `src/main/java/me/mason/jelloapi/controller` — REST controllers
- `src/main/java/me/mason/jelloapi/service` — business logic
- `src/main/java/me/mason/jelloapi/repository` — database repositories
- `src/main/java/me/mason/jelloapi/model` — JPA entities
- `src/main/java/me/mason/jelloapi/dto` — request and response records
- `src/main/java/me/mason/jelloapi/configuration` — security and JWT configuration
- `src/main/java/me/mason/jelloapi/exception` — global error handling
- `src/main/java/me/mason/jelloapi/mapper` — entity-to-DTO mapping helpers
- `src/main/resources/db/migration` — Flyway migration scripts
- `src/main/resources/application.properties` — application configuration

---

## API Documentation

> Base URL: `http://localhost:8080`

### Authentication Endpoints

| Method | Path             | Auth Required | Description                                    |
|--------|------------------|--------------:|------------------------------------------------|
| POST   | `/auth/register` |            No | Register a new user                            |
| POST   | `/auth/login`    |            No | Authenticate and receive tokens                |
| POST   | `/auth/refresh`  |            No | Refresh the access token using a refresh token |
| POST   | `/auth/logout`   |            No | Revoke a refresh token                         |
| GET    | `/auth/me`       |           Yes | Get the currently authenticated user           |

### Task Endpoints

| Method | Path          | Auth Required | Description            |
|--------|---------------|--------------:|------------------------|
| GET    | `/tasks`      |           Yes | Get all tasks          |
| POST   | `/tasks`      |           Yes | Create a new task      |
| GET    | `/tasks/{id}` |           Yes | Get a task by ID       |
| PUT    | `/tasks/{id}` |           Yes | Update a task by ID    |
| PATCH  | `/tasks/{id}` |           Yes | Toggle task completion |
| DELETE | `/tasks/{id}` |           Yes | Delete a task by ID    |

---

## Requirements

Before running the application, make sure you have:

- **Java 17**
- **PostgreSQL 14+** or a compatible version
- A PostgreSQL database named `jelloapi`
- Gradle wrapper support or a local Gradle installation

---

## Quick Start

### 1. Clone the repository

bash git clone <repository-url>

### 2. Create a PostgreSQL database

There a few ways to do this; We'll use the `compose.yaml` file provided in the repository
`cd JelloAPI`, then run
`docker compose up -d`

### 3. Configure application properties

Update the `application.properties` file with your PostgreSQL database connection details.
Make sure you also change the `security.jwt.secret` property to a strong secret key.

### 4. Run the application

`bash gradlew bootRun`