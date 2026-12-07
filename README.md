# MaxTodo Backend

A secure, RESTful backend application built using **Java and Spring Boot**. MaxTodo provides user authentication, Google OAuth2 login, JWT-based authorization, category management, and task management with persistent MySQL storage.

---

## 📌 Table of Contents

- [Tech Stack & Tools](#-tech-stack--tools)
- [Backend Architecture](#-backend-architecture)
- [Core Features](#-core-features)
- [Authentication & Security](#-authentication--security)
- [API Documentation](#-api-documentation)
- [Database Architecture](#-database-architecture)
- [Project Setup](#-project-setup)
- [Running the Application](#-running-the-application)
- [API Testing](#-api-testing)
- [Deployment](#-deployment)
- [Author](#-author)

---

## 🛠️ Tech Stack & Tools

### Backend & Frameworks

- **Spring Boot:** Core Java framework used to build the REST API with embedded Tomcat and streamlined dependency management.
- **Spring Data JPA (Hibernate):** Handles object-relational mapping (ORM), repository abstractions, and database operations.
- **Spring Security:** Manages request authentication, authorization, password hashing, custom security filter chains, and security exception handling.

### Authentication & Authorization

- **OAuth 2.0 (OpenID Connect):** Enables third-party single sign-on (SSO) through Google and retrieves user identity claims (`openid`, `profile`, `email`).
- **JWT (JSON Web Tokens):** Provides stateless, token-based authentication for protected API endpoints using a custom authentication filter.
- **BCrypt:** Secure password hashing for locally registered user accounts.

### Database & Cloud Deployment

- **MySQL:** Relational database used to persist user accounts, authentication identities, categories, and tasks.
- **Zoho Catalyst (AppSail):** Cloud platform used to host and manage the deployed Java backend application, environment variables, and application gateway.

### Development & Testing Tools

- **IntelliJ IDEA:** Primary IDE for Java development, Maven builds, and debugging.
- **Postman:** Used for API testing, validating JWT-protected endpoints, and verifying request/response payloads.
- **MySQL Workbench:** Used for database inspection, SQL queries, and database management.
- **Git & GitHub:** Version control and source code management.

---

## 🏗️ Backend Architecture

The following diagram illustrates the high-level architecture of the MaxTodo backend, including authentication, Spring Security, application layers, database interactions, and cloud deployment.

```mermaid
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

    subgraph APP["Spring Boot Application"]
        Controller["Controller Layer"]
        Service["Service Layer"]
        Repository["Repository Layer"]
    end

    subgraph DB["Database Layer"]
        MySQL[("MySQL Database")]
        Users["Users / Auth Identities"]
        Categories["Categories"]
        Tasks["Tasks"]
    end

    Catalyst["Zoho Catalyst AppSail"]

    Client --> Signup
    Client --> Signin
    Client --> Google

    Signup --> JWT
    Signin --> JWT
    Google --> JWT
    JWT --> Client

    Client --> Config
    Config --> Filter
    Filter --> Context
    Context --> Access

    Access --> Controller
    Controller --> Service
    Service --> Repository
    Repository --> MySQL

    MySQL --> Users
    MySQL --> Categories
    MySQL --> Tasks

    Catalyst -.->|Hosts| Controller
```

### Application Request Flow

The backend follows a layered architecture to separate responsibilities and maintainability.

| Layer | Responsibility |
|---|---|
| Controller Layer | Receives HTTP requests and returns API responses. |
| Service Layer | Handles application business logic. |
| Repository Layer | Performs database operations through Spring Data JPA. |
| Database Layer | Stores and manages persistent application data. |

**Typical request execution:**

`Frontend → Spring Security → Controller → Service → Repository → MySQL`

---

## ✨ Core Features

### 1. User Authentication
- User registration and login.
- Password encryption using BCrypt.
- JWT token generation and validation.
- Google OAuth2 / OpenID Connect login.

### 2. Category Management
- Create new categories.
- Retrieve categories belonging to the authenticated user.
- Update existing categories.
- Delete categories.

### 3. Task Management
- Create new tasks.
- Retrieve task information.
- Update existing tasks.
- Toggle task completion status.
- Delete tasks.

### 4. Security
- JWT-based stateless authentication.
- Protected API endpoints.
- Spring Security authorization.
- Custom JWT authentication filter.
- User-specific application data access.

---

## 🔐 Authentication & Security

MaxTodo supports two authentication methods.

### 1. Email & Password Authentication

```mermaid
sequenceDiagram
    participant User
    participant API as Spring Boot API
    participant Security as Spring Security
    participant DB as MySQL

    User->>API: POST /api/auth/signup
    API->>Security: Encode password using BCrypt
    Security-->>API: Encoded password
    API->>DB: Save user
    DB-->>API: User saved

    User->>API: POST /api/auth/signin
    API->>Security: Authenticate credentials
    Security->>DB: Verify user credentials
    DB-->>Security: User details
    Security-->>API: Authentication successful
    API-->>User: JWT Token
```

### 2. Google OAuth2 / OpenID Connect Authentication

```mermaid
sequenceDiagram
    participant User
    participant Google
    participant API as Spring Boot API
    participant DB as MySQL

    User->>API: Initiate Google Login
    API->>Google: Redirect to authorization
    Google-->>User: Google Login & Consent
    User->>Google: Authenticate
    Google-->>API: Authorization Response
    API->>Google: Retrieve identity information
    Google-->>API: Verified user claims
    API->>DB: Find or create user identity
    DB-->>API: User details
    API-->>User: Application authentication response
```

### JWT Authorization Flow

For protected API requests, the client must provide a valid JWT in the Authorization header.

```http
Authorization: Bearer <your_jwt_token>
```

The custom JWT authentication filter validates the token and establishes the authenticated user in the Spring Security context before the request reaches the protected controller.

---

## 🌐 API Documentation

### Base URLs

| Environment | Base URL |
|---|---|
| Local | `http://localhost:8080` |
| Production | `https://maxtodo-backend-50048605494.development.catalystappsail.in` |

> **Important:** All `/api/application/**` endpoints are protected and require a valid JWT token in the Authorization header.

### 1. Public Endpoints

These endpoints do not require JWT authentication.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/public/total` | Retrieve public application statistics/totals |
| GET | `/api/public/sucess` | Public health/success check endpoint |

### 2. Authentication Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/signup` | Register a new user account |
| POST | `/api/auth/signin` | Authenticate credentials and issue a JWT |
| GET | `/oauth2/authorization/google` | Initiate Google OAuth2 / OIDC login |

### 3. Category Management (Protected)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/application/create` | Create a new category |
| GET | `/api/application/categories` | Fetch categories for the authenticated user |
| PUT | `/api/application/categories/update` | Update an existing category |
| DELETE | `/api/application/categories/delete` | Delete a category |

### 4. Task Management (Protected)

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/application/taskcreate` | Retrieve task creation metadata / tasks |
| POST | `/api/application/tasks` | Create a new task |
| PUT | `/api/application/task/{id}` | Update an existing task by ID |
| PATCH | `/api/application/task/{id}/toggle` | Toggle task completion status |
| DELETE | `/api/application/task/delete/{id}` | Delete a task by ID |

### Authorization Header Example

For all protected endpoints, include:

```http
Authorization: Bearer your_jwt_token
Content-Type: application/json
```

---

## 🗄️ Database Architecture

MaxTodo uses **MySQL** as its relational database.

The database is designed to support local user credentials and Google OAuth2 / OpenID Connect identities while organizing tasks under user-defined categories.

### Database Diagram

![Database Architecture](src/main/resources/assets/db_architecture.png)

### Main Database Components

| Component | Description |
|---|---|
| Users | Stores user account information. |
| Auth Identities | Stores authentication identity information. |
| Categories | Stores user-defined categories. |
| Tasks | Stores task information. |

Spring Data JPA and Hibernate handle entity mapping and database interactions.

---

## ⚙️ Project Setup

Follow these steps to run the MaxTodo backend locally.

### Prerequisites

Install the following tools:

- Java Development Kit (JDK)
- Maven
- MySQL Server
- IntelliJ IDEA (recommended)
- Git
- Postman (for API testing)

### 1. Clone the Repository

```bash
git clone https://github.com/jeffy-d-martin/MaxTodo-Backend.git
```

Navigate to the project directory:

```bash
cd MaxTodo-Backend
```

### 2. Configure MySQL

Create the application database:

```sql
CREATE DATABASE maxtodo;
```

Verify the database:

```sql
SHOW DATABASES;
```

### 3. Configure Environment Variables

The application uses environment variables to manage sensitive configuration.

Set your database password:

**Windows PowerShell:**

```powershell
$env:DB_PASSWORD="your_database_password"
```

**Linux / macOS:**

```bash
export DB_PASSWORD="your_database_password"
```

Make sure your `application.yml` references the environment variable instead of hardcoding your database password.

### 4. Configure Google OAuth2

To enable Google login:

1. Open the Google Cloud Console.
2. Create or select a Google Cloud project.
3. Configure the OAuth consent screen.
4. Create OAuth 2.0 Client Credentials.
5. Configure the authorized redirect URI to match your Spring Security OAuth2 configuration.
6. Add the client ID and client secret to your local application configuration using environment variables.

Never commit Google client secrets or database credentials to GitHub.

---

## ▶️ Running the Application

### Using Maven

On Windows:

```bash
mvnw.cmd spring-boot:run
```

On Linux / macOS:

```bash
./mvnw spring-boot:run
```

Alternatively, build the application:

```bash
./mvnw clean package
```

Run the generated JAR:

```bash
java -jar target/*.jar
```

Once the application starts successfully, the local backend will be available at:

`http://localhost:8080`

---

## 🧪 API Testing

Postman is used to test the REST API endpoints.

Recommended testing sequence:

1. Register a new account using the signup endpoint.
2. Sign in using the registered credentials.
3. Retrieve the JWT token from the authentication response.
4. Configure the Bearer Token in Postman.
5. Test category creation and retrieval.
6. Test task creation and retrieval.
7. Test task update and completion toggle.
8. Test task deletion.
9. Test Google OAuth2 authentication separately.

For protected requests, use:

**Authorization → Bearer Token → Your JWT**

---

## ☁️ Deployment

The backend application is deployed using **Zoho Catalyst AppSail**.

The deployment platform provides:

- Java backend application hosting.
- Environment variable configuration.
- Application deployment and management.
- Production API access.

**Production API:**

https://maxtodo-backend-50048605494.development.catalystappsail.in

---

## 👨‍💻 Author

**Jeffy D Martin**

- GitHub: [jeffy-d-martin](https://github.com/jeffy-d-martin)
- Project Repository: [MaxTodo Backend](https://github.com/jeffy-d-martin/MaxTodo-Backend)

---

## 📄 License

This project is developed for learning and practical application development purposes.
