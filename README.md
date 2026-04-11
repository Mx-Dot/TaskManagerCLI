# JelloAPI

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
- `src/main/resources/db/migration` — Flyway migration scripts
- `src/main/resources/application.properties` — application configuration

---

## Requirements

Before running the application, make sure you have:

- **Java 17**
- **PostgreSQL 14+** or compatible version
- A PostgreSQL database named `jelloapi`
- Gradle wrapper support or a local Gradle installation

---

## Quick Start

### 1. Clone the repository
