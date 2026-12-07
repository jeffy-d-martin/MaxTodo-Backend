## Tech Stack & Tools

### Backend & Frameworks
- **Spring Boot:** Core Java framework used to build the production-ready REST API with embedded Tomcat and streamlined dependency management.
- **Spring Data JPA (Hibernate):** Handles object-relational mapping (ORM), repository abstractions, and automated database schema updates.
- **Spring Security:** Manages request authorization, password hashing (BCrypt), custom security filter chains, and exception handling.

### Authentication & Authorization
- **OAuth 2.0 (OpenID Connect):** Enables secure third-party single sign-on (SSO) via Google, retrieving verified user identity claims (`openid`, `profile`, `email`).
- **JWT (JSON Web Tokens):** Provides stateless, token-based authentication for protected API endpoints using a custom request filter.

### Database & Cloud Deployment
- **MySQL:** Relational database used to persist user accounts and task data.
- **Zoho Catalyst (AppSail):** Serverless PaaS platform used to host and manage the deployed Java backend service, environment variables, and CORS gateway.

### Development & Testing Tools
- **IntelliJ IDEA:** Primary IDE used for Java development, Maven builds, and debugging.
- **Postman:** Used for API testing, validating JWT-protected endpoints, and verifying request/response payloads.
- **MySQL Workbench:** Used for database design, running SQL queries, and inspecting live tables.

- ## API Endpoints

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

## Database Architecture

MaxTodo uses a normalized relational schema in **MySQL**, designed to support both local credentials and **OAuth 2.0 (OpenID Connect)** identities while organizing tasks cleanly under user-defined categories.

![Database Architecture](src/main/resources/assets/db_architecture.png)

## System Architecture

The following diagram illustrates the high-level
architecture of the MaxTodo backend


flowchart TB
    Client["Frontend Client"]

    subgraph AUTH["Authentication Layer"]
        Signup["Signup API"]
        Signin["Signin API"]
        Google["Google OAuth2 / OIDC"]
        JWT["JWT Generation"]
    end

    subgraph SECURITY["Spring Security Layer"]
        Config["SecurityFilterChain"]
        Filter["JWT Authentication Filter"]
        Context["SecurityContextHolder"]
        Access["Authorization"]
    end

    subgraph APP["Application Layer – Spring Boot"]
        Public["Public Controller"]
        Auth["Authentication Controller"]
        Category["Category Controller"]
        Task["Task Controller"]

        Services["Service Layer"]
        Repositories["Repository Layer – Spring Data JPA"]
    end

    subgraph DB["Database Layer"]
        MySQL[("MySQL Database")]
        Users["Users / Auth Identities"]
        Categories["Categories"]
        Tasks["Tasks"]
    end

    subgraph CLOUD["Deployment"]
        Catalyst["Zoho Catalyst – AppSail"]
    end

    Client --> Signup
    Client --> Signin
    Client --> Google

    Signup --> Auth
    Signin --> Auth
    Google --> Auth
    Auth --> JWT
    JWT --> Client

    Client --> Config
    Config --> Filter
    Filter --> Context
    Context --> Access

    Access --> Public
    Access --> Category
    Access --> Task

    Public --> Services
    Category --> Services
    Task --> Services
    Services --> Repositories
    Repositories --> MySQL

    MySQL --> Users
    MySQL --> Categories
    MySQL --> Tasks

    Catalyst -. Hosts .-> APP

