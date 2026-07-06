# SmartHire — Employee Onboarding & Task Tracker API

A production-structured REST API for managing employee onboarding batches and task assignment, built with Java 17 and Spring Boot 3.

![Build](https://img.shields.io/badge/build-passing-brightgreen) ![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-green) ![JWT](https://img.shields.io/badge/Auth-JWT-blue)

---

## Overview

SmartHire is a stateless REST API that handles employee onboarding workflows. Admins create onboarding batches, managers assign tasks to employees, and employees track their task status. Every endpoint is secured with JWT authentication and role-based access control.

---

## Tech stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Core language |
| Spring Boot | 3.3.5 | Application framework |
| Spring Security | 6.x | Authentication & authorization |
| jjwt | 0.12.3 | JWT token generation & validation |
| Spring Data JPA | 3.3.5 | ORM & database abstraction |
| Hibernate | 6.5.3 | JPA implementation |
| MySQL | 8.x | Production database |
| H2 | 2.2.x | In-memory dev/test database |
| Lombok | 1.18.34 | Boilerplate reduction |
| Maven | 3.x | Build & dependency management |

---

## Architecture

The project follows strict layered architecture — controllers handle HTTP concerns only, services own all business logic, and repositories handle all database interaction. Entities are never exposed directly; every response goes through a DTO.
Client Request
│
▼
JwtAuthenticationFilter   ← validates Bearer token on every request
│
▼
Controller Layer          ← routes HTTP, validates input (@Valid)
│
▼
Service Layer             ← business logic, entity↔DTO mapping
│
▼
Repository Layer          ← Spring Data JPA interfaces
│
▼
Database (H2 / MySQL)

---

## API endpoints

| Method | Endpoint | Auth required | Description |
|---|---|---|---|
| POST | `/api/auth/register` | No | Register a new user |
| POST | `/api/auth/login` | No | Login, returns JWT |
| POST | `/api/batches` | Yes | Create onboarding batch |
| GET | `/api/batches` | Yes | Get all batches |
| GET | `/api/batches/{id}` | Yes | Get batch by ID |
| DELETE | `/api/batches/{id}` | Yes | Delete batch |
| POST | `/api/tasks` | Yes | Create and assign task |
| GET | `/api/tasks` | Yes | Get all tasks |
| GET | `/api/tasks/{id}` | Yes | Get task by ID |
| PATCH | `/api/tasks/{id}/status` | Yes | Update task status |
| DELETE | `/api/tasks/{id}` | Yes | Delete task |

---

## Project structure
src/main/java/com/smarthire/
├── controller/
│   ├── AuthController.java
│   ├── BatchController.java
│   └── TaskController.java
├── service/
│   ├── AuthService.java
│   ├── BatchService.java
│   └── TaskService.java
├── repository/
│   ├── UserRepository.java
│   ├── BatchRepository.java
│   └── TaskRepository.java
├── model/
│   ├── User.java
│   ├── OnboardingBatch.java
│   ├── Task.java
│   ├── Role.java          (ADMIN, MANAGER, EMPLOYEE)
│   └── TaskStatus.java    (PENDING, IN_PROGRESS, DONE)
├── dto/
│   ├── RegisterRequest.java
│   ├── LoginRequest.java
│   ├── AuthResponse.java
│   ├── BatchRequest.java
│   ├── BatchResponse.java
│   ├── TaskRequest.java
│   └── TaskResponse.java
├── security/
│   ├── JwtUtil.java
│   ├── JwtAuthenticationFilter.java
│   ├── CustomUserDetailsService.java
│   └── SecurityConfig.java
└── exception/
└── ResourceNotFoundException.java

---

## Getting started

**Prerequisites:** Java 17, Maven

1. Clone the repository
```bash
git clone https://github.com/VinayakTiwari7/smarthire.git
cd smarthire
```

2. The project runs on H2 in-memory database by default — no MySQL setup needed for local dev

3. Run the application
```bash
./mvnw spring-boot:run
```

4. API is available at `http://localhost:8080`

5. Register a user first, then use the returned JWT token in the `Authorization: Bearer <token>` header for all subsequent requests

---

## Environment variables

| Variable | Description | Example |
|---|---|---|
| `jwt.secret` | Base64-encoded secret key (min 256-bit) | `5A7134743777217A25...` |
| `jwt.expiration` | Token expiry in milliseconds | `86400000` (24h) |
| `MYSQL_URL` | MySQL connection URL (prod only) | `jdbc:mysql://host:3306/smarthire` |
| `MYSQL_USER` | MySQL username (prod only) | `root` |
| `MYSQL_PASSWORD` | MySQL password (prod only) | `yourpassword` |

---

## What's coming next

- Global exception handler with consistent JSON error envelope (`@ControllerAdvice`)
- Role-based access control (`@PreAuthorize` — ADMIN/MANAGER/EMPLOYEE restrictions per endpoint)
- Custom JPQL query for overdue task detection (`GET /api/tasks/overdue`)
- Environment-separated `application.properties` profiles (dev H2 / prod MySQL)
- Deployment to Railway.app with MySQL plugin

---

## Author

**Vinayak Tiwari**
- GitHub: [VinayakTiwari7](https://github.com/VinayakTiwari7)
- Portfolio: [portfolio-mu-swart-wruiirtba2.vercel.app](https://portfolio-mu-swart-wruiirtba2.vercel.app)