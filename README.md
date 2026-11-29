# IPL Arena — Backend

## Overview

IPL Arena is a cricket franchise, auction and simulation platform.

The backend is responsible for the business logic, APIs, authentication, historical cricket data, auction management, squad management and future cricket match simulation.

## Technology Stack

- Java 25
- Spring Boot
- Maven
- Spring Security
- JWT Authentication
- PostgreSQL
- Supabase PostgreSQL
- Liquibase
- Spring Data JPA
- OpenAPI / Swagger
- Docker

## Architecture

The backend will follow a modular monolith architecture.

Planned modules:

- Domain
- Application
- Infrastructure
- API
- Match Engine
- Bootstrap

## Authentication

Traditional email/username and password authentication using Spring Security and JWT.

Google OAuth is not part of the initial authentication architecture.

## Database

PostgreSQL with Liquibase-managed schema migrations.

Existing historical cricket data processing and migration work will be reviewed and integrated incrementally.

## Development

The application will support local development with Docker-based PostgreSQL and environment-specific configuration.

## Deployment

The backend will be independently deployed using Render.

## Repository

ipl-arena-backend
