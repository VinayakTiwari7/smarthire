# SmartHire — Employee Onboarding & Task Tracker

A full-stack employee onboarding platform with a Spring Boot REST API backend and React frontend. Admins create onboarding batches, managers assign tasks to employees, and employees track their task status — all secured with JWT authentication and role-based access control.

![Build](https://img.shields.io/badge/build-passing-brightgreen) ![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-green) ![React](https://img.shields.io/badge/React-18-blue) ![JWT](https://img.shields.io/badge/Auth-JWT-purple)

---

## Live

| Service | URL |
|---|---|
| Frontend | https://smarthire-frontend-sooty.vercel.app |
| Backend API | https://smarthire-production-9543.up.railway.app |
| Swagger UI | https://smarthire-production-9543.up.railway.app/swagger-ui.html |

---

## Overview

SmartHire is a stateless REST API backed by a React SPA. Admins create onboarding batches and manage users. Managers assign tasks with due dates to employees within a batch. Employees update task status. Overdue tasks are surfaced automatically via a custom JPQL query. The frontend enforces role-based UI — admins see create/delete buttons, employees see read-only views with status update dropdowns.

---

## Tech stack

### Backend
| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Core language |
| Spring Boot | 3.3.5 | Application framework |
| Spring Security | 6.x | Authentication & authorization |
| jjwt | 0.12.3 | JWT token generation & validation |
| Spring Data JPA | 3.3.5 | ORM & database abstraction |
| Hibernate | 6.5.3 | JPA implementation |
| Springdoc OpenAPI | 2.5.0 | Swagger UI auto-documentation |
| MySQL | 8.x | Production database |
| H2 | 2.2.x | In-memory dev/test database |
| Lombok | 1.18.34 | Boilerplate reduction |
| Maven | 3.x | Build & dependency management |
| Railway.app | — | Cloud deployment + MySQL plugin |

### Frontend
| Technology | Version | Purpose |
|---|---|---|
| React | 18 | UI framework |
| Vite | 5.x | Build tool & dev server |
| React Router | v6 | Client-side routing |
| Axios | — | HTTP client with interceptors |
| TailwindCSS | 4.x | Utility-first styling |
| Vercel | — | Frontend hosting |

---

## Architecture

### Backend — layered architecture
Controllers handle HTTP only. Services own all business logic. Repositories handle all database interaction. Entities are never returned directly — every response goes through a DTO record.

```
Client Request
     │
     ▼
JwtAuthenticationFilter   ← validates Bearer token on every request
     │
     ▼
Controller Layer          ← routes HTTP, validates input (@Valid)
     │
     ▼
Service Layer             ← business logic, entity ↔ DTO mapping
     │
     ▼
Repository Layer          ← Spring Data JPA interfaces
     │
     ▼
Database (H2 dev / MySQL prod)
```

### Frontend — React SPA
```
AuthContext (JWT + role state)
     │
     ▼
PrivateRoute → redirects to /login if unauthenticated
     │
     ├── /dashboard  → stat cards (batches, tasks, overdue)
     ├── /batches    → table + create/delete modal (ADMIN)
     └── /tasks      → table + status badges + overdue highlight
                       + status dropdown + create/delete (ADMIN/MANAGER)
```

---

## API endpoints

| Method | Endpoint | Auth | Role | Description |
|---|---|---|---|---|
| POST | `/api/auth/register` | No | Public | Register a new user |
| POST | `/api/auth/login` | No | Public | Login, returns JWT |
| POST | `/api/batches` | Yes | ADMIN | Create onboarding batch |
| GET | `/api/batches` | Yes | ADMIN, MANAGER | Get all batches |
| GET | `/api/batches/{id}` | Yes | ADMIN, MANAGER | Get batch by ID |
| DELETE | `/api/batches/{id}` | Yes | ADMIN | Delete batch |
| POST | `/api/tasks` | Yes | ADMIN, MANAGER | Create and assign task |
| GET | `/api/tasks` | Yes | ADMIN, MANAGER | Get all tasks |
| GET | `/api/tasks/{id}` | Yes | All roles | Get task by ID |
| PATCH | `/api/tasks/{id}/status` | Yes | MANAGER, EMPLOYEE | Update task status |
| DELETE | `/api/tasks/{id}` | Yes | ADMIN, MANAGER | Delete task |
| GET | `/api/tasks/overdue` | Yes | ADMIN, MANAGER | Tasks past due, not DONE |
| GET | `/swagger-ui.html` | No | Public | Interactive API documentation |

---

## Project structure

### Backend
```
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
│   ├── Role.java
│   └── TaskStatus.java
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
    ├── ResourceNotFoundException.java
    ├── UnauthorizedAccessException.java
    ├── DuplicateResourceException.java
    ├── GlobalExceptionHandler.java
    └── ErrorResponse.java
```

### Frontend
```
smarthire-frontend/src/
├── api/
│   └── axios.js           ← configured instance + Bearer token interceptor
├── context/
│   └── AuthContext.jsx    ← JWT state, login(), logout(), localStorage
├── components/
│   └── PrivateRoute.jsx   ← redirects unauthenticated users to /login
└── pages/
    ├── Login.jsx
    ├── Dashboard.jsx
    ├── Batches.jsx
    └── Tasks.jsx
```

---

## Getting started

### Backend (local)

**Prerequisites:** Java 17, Maven

```bash
git clone https://github.com/VinayakTiwari7/smarthire.git
cd smarthire
./mvnw spring-boot:run
```

Runs on H2 in-memory database by default — no MySQL setup needed. API available at `http://localhost:8080`. Swagger UI at `http://localhost:8080/swagger-ui.html`.

### Frontend (local)

**Prerequisites:** Node 18+

```bash
git clone https://github.com/VinayakTiwari7/smarthire-frontend.git
cd smarthire-frontend
npm install
npm run dev
```

Create `.env` in the project root:
```
VITE_API_URL=https://smarthire-production-9543.up.railway.app
```

Frontend available at `http://localhost:5173`.

---

## Environment variables

### Backend (Railway)
| Variable | Description |
|---|---|
| `SPRING_PROFILES_ACTIVE` | Set to `prod` on Railway |
| `JWT_SECRET` | Base64-encoded secret key (min 256-bit) |
| `JWT_EXPIRATION` | Token expiry in ms (`86400000` = 24h) |
| `MYSQL_URL` | Injected by Railway MySQL plugin |
| `MYSQLUSER` | Injected by Railway MySQL plugin |
| `MYSQLPASSWORD` | Injected by Railway MySQL plugin |

### Frontend (Vercel)
| Variable | Description |
|---|---|
| `VITE_API_URL` | Railway backend base URL |

---

## Key features

- **JWT authentication** — stateless, token verified on every request by `JwtAuthenticationFilter`
- **Three-tier RBAC** — `ADMIN / MANAGER / EMPLOYEE` enforced via `@PreAuthorize` on every endpoint
- **Custom JPQL overdue query** — `GET /api/tasks/overdue` finds tasks past due date with status ≠ DONE
- **409 Conflict on duplicate registration** — correct HTTP semantics, not a generic 500
- **Dev/prod profile separation** — H2 locally, MySQL on Railway, zero code change needed
- **Swagger UI** — auto-generated interactive API docs at `/swagger-ui.html` via springdoc-openapi
- **Role-aware React UI** — create/delete buttons visible only to authorised roles
- **Dark theme SPA** — slate/indigo palette, overdue task red-border highlight, pill status badges
- **Overdue chip on due date** — inline "Overdue" badge next to date in Tasks table
- **Client-side status filter** — filter tasks by PENDING / IN_PROGRESS / DONE without API calls
- **GlobalExceptionHandler** — consistent JSON error envelope (`timestamp, status, message, path`)

---

## Project status

Complete and deployed.

-  JWT auth + BCrypt + Spring Security 6.x filter chain
-  Three-tier RBAC via `@PreAuthorize`
-  Onboarding batch CRUD
-  Task management with status tracking
-  Custom JPQL overdue detection
-  GlobalExceptionHandler with 404/409/403/400/500 envelopes
-  Dev/prod profile separation
-  Swagger UI at `/swagger-ui.html`
-  React frontend — dark theme, role-aware UI, batch dropdown
-  Deployed: Railway (backend + MySQL) + Vercel (frontend)

---

## Author

**Vinayak Tiwari**
- GitHub: [VinayakTiwari7](https://github.com/VinayakTiwari7)
- Portfolio: [portfolio-mu-swart-wruiirtba2.vercel.app](https://portfolio-mu-swart-wruiirtba2.vercel.app)
- Backend repo: [github.com/VinayakTiwari7/smarthire](https://github.com/VinayakTiwari7/smarthire)
- Frontend repo: [github.com/VinayakTiwari7/smarthire-frontend](https://github.com/VinayakTiwari7/smarthire-frontend)