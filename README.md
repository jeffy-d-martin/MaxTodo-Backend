# MaxTodo — Backend REST API

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-OAuth2_%26_JWT-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Zoho Catalyst](https://img.shields.io/badge/Deployed_on-Zoho_Catalyst_AppSail-E42527?style=for-the-badge)

A secure, production-deployed **Spring Boot REST API** powering **MaxTodo**, a full-stack task management platform. Built with **Java 25**, **Spring Security**, **OAuth 2.0 (OpenID Connect)**, **JWT**, and **MySQL**, and deployed on **Zoho Catalyst AppSail**.

- **Live Frontend:** [https://maxtodo.vercel.app](https://maxtodo.vercel.app)
- **Production API Base URL:** `https://maxtodo-backend-50048605494.development.catalystappsail.in`

---

## Key Features

- **Dual Authentication System:** Supports traditional email/password registration & login alongside **Google OAuth 2.0 (OpenID Connect)** single sign-on.
- **Stateless JWT Authorization:** Issues signed JSON Web Tokens upon authentication and validates protected requests via a custom `AuthTokenFilter`.
- **Secure Credential Storage:** Passwords are encrypted using **BCrypt** (`BCryptPasswordEncoder`).
- **Custom Exception Handling:** Returns structured `401 Unauthorized` JSON responses for invalid credentials instead of triggering unwanted OAuth redirects on REST endpoints.
- **Reverse-Proxy Ready:** Configured with `server.forward-headers-strategy=framework` and explicit HTTPS OAuth2 redirect URIs for seamless cloud deployment behind Zoho Catalyst's gateway.
- **Relational Data Persistence:** Uses **Spring Data JPA (Hibernate)** with MySQL for normalized user, identity, category, and task management.

---

## Tech Stack & Tools

### Backend & Frameworks
- **Java 25:** Core programming language.
- **Spring Boot:** Core Java framework used to build the production-ready REST API with embedded Tomcat and streamlined dependency management.
- **Spring Data JPA (Hibernate):** Handles object-relational mapping (ORM), repository abstractions, and automated database schema updates.
- **Spring Security:** Manages request authorization, password hashing (BCrypt), custom security filter chains, and exception handling.

### Authentication & Authorization
- **OAuth 2.0 (OpenID Connect):** Enables secure third-party single sign-on (SSO) via Google, retrieving verified user identity claims (`openid`, `profile`, `email`).
- **JWT (JSON Web Tokens):** Provides stateless, token-based authentication for protected API endpoints using a custom request filter.

### Database & Cloud Deployment
- **MySQL:** Relational database used to persist user accounts, OAuth identities, categories, and task data.
- **Zoho Catalyst (AppSail):** Serverless PaaS platform used to host and manage the deployed Java backend service, environment variables, and CORS gateway.

### Development & Testing Tools
- **IntelliJ IDEA:** Primary IDE used for Java development, Maven builds, and debugging.
- **Postman:** Used for API testing, validating JWT-protected endpoints, and verifying request/response payloads.
- **MySQL Workbench:** Used for database design, running SQL queries, and inspecting live tables.

---

## Database Architecture

MaxTodo uses a normalized relational schema in **MySQL**, designed to support both local credentials and **OAuth 2.0 (OpenID Connect)** identities while organizing tasks cleanly under user-defined categories.

![Database Architecture](assets/db_architecture.png)

### Schema Highlights
- **`Users`:** Stores core account details with a unique `email`. The `password` column is nullable (`varchar?`) so users signing in via Google OAuth 2.0 do not require a local password.
- **`auth_identity`:** Decouples third-party authentication from the core `Users` table (1-to-Many) by mapping `provider` and `provider_subject` (OIDC `sub` claim) to `user_id`, making the system easily extensible to additional OAuth providers.
- **`Category_table`:** Links each custom task category to its owner via `user_id` (1-to-Many).
- **`TodoTask table`:** Stores individual tasks under their parent category via `category_id` (1-to-Many) along with their `isCompleted` status.

---

## Authentication Flow

1. **Standard Auth (`/api/auth/signup`, `/api/auth/signin`):**
   - Validates credentials via `AuthenticationManager` and `BCryptPasswordEncoder`.
   - Returns a signed JWT token to the client for subsequent `Authorization: Bearer <token>` requests.
2. **Google OAuth 2.0 / OpenID Connect (`/oauth2/authorization/google`):**
   - Redirects the user to Google's consent screen and handles the callback at `/login/oauth2/code/google`.
   - `OAuth2SuccessHandler` provisions or retrieves the user in MySQL, generates a JWT, and redirects back to `https://maxtodo.vercel.app/?token=<jwt>`.

---

## API Endpoints

- **Local Base URL:** `http://localhost:8080`
- **Production Base URL:** `https://maxtodo-backend-50048605494.development.catalystappsail.in`

> **Note:** All `/api/application/**` endpoints are protected and require the `Authorization: Bearer <your_jwt_token>` header.

### Public Endpoints
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/public/total` | Retrieve public application statistics/totals |
| `GET` | `/api/public/sucess` | Public health/success check endpoint |

### Authentication Endpoints
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/auth/signup` | Register a new user account |
| `POST` | `/api/auth/signin` | Authenticate user credentials and issue a JWT |
| `GET` | `/oauth2/authorization/google` | Initiate Google OAuth 2.0 (OpenID Connect) login |

### Category Management (Protected)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/application/create` | Create a new category |
| `GET` | `/api/application/categories` | Fetch all categories for the authenticated user |
| `PUT` | `/api/application/categories/update` | Update an existing category |
| `DELETE` | `/api/application/categories/delete` | Delete a category |

### Task Management (Protected)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/application/taskcreate` | Retrieve task creation metadata / tasks |
| `POST` | `/api/application/tasks` | Create a new task |
| `PUT` | `/api/application/task/{id}` | Update an existing task by ID |
| `PATCH` | `/api/application/task/{id}/toggle` | Toggle a task's completion status by ID |
| `DELETE` | `/api/application/task/delete/{id}` | Delete a task by ID |

---

## Getting Started (Local Setup)

### Prerequisites
- **Java 25** (JDK 25 or higher)
- **Maven 3.8+**
- **MySQL 8.0+** (and MySQL Workbench)
- **Google Cloud Console** OAuth 2.0 credentials (`Client ID` & `Client Secret`)

### 1. Clone the Repository
```bash
git clone [https://github.com/jeffy-d-martin/MaxTodo-Backend.git](https://github.com/jeffy-d-martin/MaxTodo-Backend.git)
cd MaxTodo-Backend
