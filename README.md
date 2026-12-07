# 🚀 MaxTodo Backend

<h1 align="center">MaxTodo Backend</h1>

<p align="center">
  A Java Spring Boot REST API focused on Authentication, Authorization, JWT, Google OAuth2, and Spring Security.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring_Boot-Framework-6DB33F?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/Spring_Security-Security-6DB33F?style=for-the-badge&logo=springsecurity" />
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/JWT-Authentication-black?style=flat-square&logo=jsonwebtokens" />
  <img src="https://img.shields.io/badge/OAuth2-Google%20Login-4285F4?style=flat-square&logo=google" />
  <img src="https://img.shields.io/badge/Deployment-Zoho%20Catalyst-CC0000?style=flat-square" />
  <img src="https://img.shields.io/badge/Build-Maven-C71A36?style=flat-square&logo=apachemaven" />
</p>

---

## 📖 About the Project

**MaxTodo** is a backend application developed using Java and Spring Boot to explore and implement authentication and authorization mechanisms in real-world backend development.

The primary objective of this project is to gain practical experience with:

- JWT-based stateless authentication.
- Google OAuth2 / OpenID Connect authentication.
- Spring Security configuration and filter chains.
- Password encryption using BCrypt.
- Securing REST API endpoints.
- User-specific data management.
- Spring Data JPA and MySQL integration.
- Cloud deployment using Zoho Catalyst AppSail.

The application also provides category and task management functionality.

> 🎯 **Main Learning Objective:** Understanding how authentication, authorization, JWT, OAuth2, and Spring Security work together in a Spring Boot application.

---

## ⚠️ Project Status & Important Disclaimer

<details>
<summary><b>⚠️ Important: Project limitations and development scope</b></summary>

This project was developed primarily as a **learning and practical implementation project**, with the main focus on understanding JWT, Google OAuth2, and Spring Security.

Please consider the following limitations:

- Most API endpoints are currently implemented to work with expected or valid request data.
- Comprehensive exception handling has not been implemented across all APIs.
- Invalid inputs, missing fields, malformed requests, and unexpected scenarios may not always produce properly structured error responses.
- Request validation and edge-case handling are limited.
- Some APIs may not handle every possible failure scenario gracefully.
- This project has not undergone a complete production-level security or reliability review.

**Why are these limitations present?**

The main objective during development was to understand the internal working of JWT authentication, OAuth2 login, Spring Security filters, and authorization rather than building a fully production-hardened application.

**Important:** This project is intended for learning and demonstration purposes. It should not be considered production-ready without additional validation, exception handling, security hardening, and testing.

</details>

---

## 🛠️ Tech Stack & Tools

### Backend & Frameworks

| Technology | Purpose |
|---|---|
| ☕ Java | Primary programming language |
| 🍃 Spring Boot | Backend application framework |
| 🔐 Spring Security | Authentication and authorization |
| 🗃️ Spring Data JPA | Database access and repository abstraction |
| 🔄 Hibernate | Object-relational mapping |
| 📦 Maven | Dependency and build management |

### Authentication & Authorization

| Technology | Purpose |
|---|---|
| 🔑 JWT | Stateless authentication |
| 🌐 OAuth 2.0 | Google authentication |
| 🪪 OpenID Connect | User identity verification |
| 🔒 BCrypt | Password hashing |

### Database & Deployment

| Technology | Purpose |
|---|---|
| 🐬 MySQL | Relational database |
| ☁️ Zoho Catalyst AppSail | Backend hosting and deployment |

### Development & Testing Tools

| Tool | Purpose |
|---|---|
| 💻 IntelliJ IDEA | Java development |
| 📮 Postman | REST API testing |
| 🗄️ MySQL Workbench | Database management |
| 🐙 Git & GitHub | Version control |

---

## 🏗️ Backend Architecture

The following diagram illustrates the high-level architecture of the MaxTodo backend, including authentication, Spring Security, application layers, database interactions, and deployment.

```mermaid
flowchart TB
    Client["🌐 Frontend Client"]

    subgraph AUTH["🔐 Authentication Layer"]
        Signup["Signup API"]
        Signin["Signin API"]
        Google["Google OAuth2 / OIDC"]
        JWT["JWT Generation"]
    end

    subgraph SECURITY["🛡️ Spring Security Layer"]
        Config["SecurityFilterChain"]
        Filter["JWT Authentication Filter"]
        Context["SecurityContextHolder"]
        Access["Authorization"]
    end

    subgraph APP["🍃 Spring Boot Application"]
        Controller["Controller Layer"]
        Service["Service Layer"]
        Repository["Repository Layer"]
    end

    subgraph DB["🗄️ Database Layer"]
        MySQL[("MySQL Database")]
        Users["Users / Auth Identities"]
        Categories["Categories"]
        Tasks["Tasks"]
    end

    Catalyst["☁️ Zoho Catalyst AppSail"]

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

    Catalyst -.->|Hosts Application| Controller
```

### 📌 Application Request Flow

```text
Frontend Client
      |
      v
Spring Security
      |
      v
JWT Authentication Filter
      |
      v
Security Context
      |
      v
Controller Layer
      |
      v
Service Layer
      |
      v
Repository Layer
      |
      v
MySQL Database
```

---

## 🔐 Authentication Architecture

MaxTodo implements two authentication approaches.

### 1. Email & Password Authentication

Users can register and authenticate using their email and password.

**Registration and Login Flow**

```mermaid
sequenceDiagram
    actor User
    participant API as Spring Boot
    participant Security as Spring Security
    participant DB as MySQL

    User->>API: POST /api/auth/signup
    API->>Security: Encode password (BCrypt)
    Security-->>API: Encoded password
    API->>DB: Save user details
    DB-->>API: User saved

    User->>API: POST /api/auth/signin
    API->>Security: Authenticate credentials
    Security->>DB: Verify user
    DB-->>Security: User details
    Security-->>API: Authentication successful
    API-->>User: JWT Token
```

### 2. Google OAuth2 / OpenID Connect

Google authentication allows users to authenticate through their Google account.

**Authentication Flow**

```mermaid
sequenceDiagram
    actor User
    participant App as Spring Boot
    participant Google
    participant DB as MySQL

    User->>App: Initiate Google Login
    App->>Google: Redirect to authorization
    Google-->>User: Login and consent
    User->>Google: Authenticate
    Google-->>App: Authorization response
    App->>Google: Retrieve user identity
    Google-->>App: Verified identity claims
    App->>DB: Find or create user identity
    DB-->>App: User information
    App-->>User: Application authentication response
```

### 3. JWT Authorization Flow

The application uses a custom JWT authentication filter to authenticate requests to protected endpoints.

```mermaid
flowchart TD
    A["Client Sends API Request"] --> B["Authorization Header"]
    B --> C["JWT Authentication Filter"]
    C --> D["Extract JWT"]
    D --> E["Validate JWT"]
    E --> F["Set Authentication in SecurityContext"]
    F --> G["Spring Security Authorization"]
    G --> H["Controller"]
    H --> I["API Response"]
```

**Authorization Header Example**

```http
Authorization: Bearer <your_jwt_token>
```

---

## 🌐 API Documentation

### Base URLs

| Environment | URL |
|---|---|
| 🖥️ Local | `http://localhost:8080` |
| ☁️ Production | `https://maxtodo-backend-50048605494.development.catalystappsail.in` |

### 🔓 Public Endpoints

These endpoints do not require JWT authentication.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/public/total` | Retrieve public application statistics/totals |
| GET | `/api/public/sucess` | Public health/success check |

### 🔑 Authentication Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/signup` | Register a new user |
| POST | `/api/auth/signin` | Authenticate credentials and issue JWT |
| GET | `/oauth2/authorization/google` | Initiate Google OAuth2 login |

### 📁 Category Management

<badge>Protected APIs</badge>

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/application/create` | Create a new category |
| GET | `/api/application/categories` | Retrieve user categories |
| PUT | `/api/application/categories/update` | Update an existing category |
| DELETE | `/api/application/categories/delete` | Delete a category |

### ✅ Task Management

<badge>Protected APIs</badge>

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/application/taskcreate` | Retrieve task creation metadata / tasks |
| POST | `/api/application/tasks` | Create a new task |
| PUT | `/api/application/task/{id}` | Update a task |
| PATCH | `/api/application/task/{id}/toggle` | Toggle task completion status |
| DELETE | `/api/application/task/delete/{id}` | Delete a task |

> **Note:** The endpoint list reflects the documented API mappings. Refer to the actual controller implementation for exact request payloads and response structures.

### 🔒 Protected API Request

All `/api/application/**` endpoints require a valid JWT token.

In Postman:

1. Select the required HTTP method.
2. Enter the endpoint URL.
3. Open the **Authorization** tab.
4. Select **Bearer Token**.
5. Paste your JWT.
6. Send the request.

---

## 🗄️ Database Architecture

MaxTodo uses MySQL for persistent data storage.

The database supports user accounts, authentication identities, categories, and tasks.

### Database Diagram

![MaxTodo Database Architecture](src/main/resources/assets/db_architecture.png)

### Main Database Components

| Component | Responsibility |
|---|---|
| Users | Stores user account information |
| Auth Identities | Stores authentication identity information |
| Categories | Stores user-defined categories |
| Tasks | Stores task information |

Spring Data JPA and Hibernate handle entity mapping and database interactions.

---

## ⚙️ Project Setup & Installation

### Prerequisites

Make sure you have installed:

- ☕ JDK
- 📦 Maven
- 🐬 MySQL Server
- 💻 IntelliJ IDEA (recommended)
- 📮 Postman
- 🐙 Git

### 1. Clone the Repository

```bash
git clone https://github.com/jeffy-d-martin/MaxTodo-Backend.git
```

```bash
cd MaxTodo-Backend
```

### 2. Create the MySQL Database

Open MySQL Workbench or MySQL CLI.

```sql
CREATE DATABASE maxtodo;
```

Verify the database:

```sql
SHOW DATABASES;
```

### 3. Configure Environment Variables

Set your database password.

**Windows PowerShell**

```powershell
$env:DB_PASSWORD="your_database_password"
```

**Linux / macOS**

```bash
export DB_PASSWORD="your_database_password"
```

Ensure your `application.yml` uses the environment variable instead of a hardcoded password.

### 4. Configure Google OAuth2

To enable Google authentication:

1. Open Google Cloud Console.
2. Create or select a Google Cloud project.
3. Configure the OAuth consent screen.
4. Create OAuth 2.0 Client Credentials.
5. Configure the authorized redirect URI to match your application's OAuth2 configuration.
6. Add the client ID and client secret through environment variables.

**Security precaution:** Never commit client secrets, database passwords, or JWT signing secrets to GitHub.

---

## ▶️ Running the Application

### Run Using Maven

**Windows**

```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS**

```bash
./mvnw spring-boot:run
```

### Build the Application

```bash
./mvnw clean package
```

### Run the Generated JAR

```bash
java -jar target/*.jar
```

Once the application starts successfully:

```text
http://localhost:8080
```

---

## 🧪 API Testing

Postman is used to validate API functionality.

### Recommended Testing Sequence

1. Register a new account.
2. Sign in using email and password.
3. Retrieve the JWT token.
4. Configure Bearer Token authentication in Postman.
5. Test category creation and retrieval.
6. Test task creation and retrieval.
7. Test task update and completion toggle.
8. Test task deletion.
9. Test Google OAuth2 authentication separately.

---

## ☁️ Deployment

The backend is deployed using **Zoho Catalyst AppSail**.

Deployment provides:

- Java application hosting.
- Environment variable management.
- Cloud application deployment.
- Production API access.

**Production URL:**

[Open MaxTodo Backend](https://maxtodo-backend-50048605494.development.catalystappsail.in)

---

## 🔮 Future Improvements

The following improvements can be considered as the project evolves:

- [ ] Global exception handling using `@RestControllerAdvice`.
- [ ] Request validation using Jakarta Bean Validation.
- [ ] Consistent API error response structure.
- [ ] Improved HTTP status code handling.
- [ ] Comprehensive unit and integration testing.
- [ ] API documentation using Swagger / OpenAPI.
- [ ] Improved logging and monitoring.
- [ ] Refresh token implementation, if required.
- [ ] Production-level security hardening.

---

## 👨‍💻 Author

<p align="center">
  <b>Jeffy D Martin</b>
</p>

<p align="center">
  <a href="https://github.com/jeffy-d-martin">
    <img src="https://img.shields.io/badge/GitHub-jeffy--d--martin-181717?style=for-the-badge&logo=github" />
  </a>
</p>

---

<p align="center">
  ⭐ If you find this project useful for learning Spring Boot and Spring Security, feel free to explore the repository!
</p>

<p align="center">
  <b>Built with Java, Spring Boot, and a passion for backend engineering.</b>
</p>
