# MaxTodo Backend

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-OAuth2_%26_JWT-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Zoho Catalyst](https://img.shields.io/badge/Deployed_on-Zoho_Catalyst_AppSail-E42527?style=for-the-badge)

A secure, RESTful backend application built using **Java 25** and **Spring Boot**. MaxTodo provides user authentication, Google OAuth 2.0 (OpenID Connect) login, JWT-based authorization, category management, and task management with persistent MySQL storage.

- **Live Frontend:** [https://maxtodo.vercel.app](https://maxtodo.vercel.app)
- **Production API:** `https://maxtodo-backend-50048605494.development.catalystappsail.in`

---

## 📌 Table of Contents
- [Tech Stack & Tools](#️-tech-stack--tools)
- [Backend Architecture](#️-backend-architecture)
- [Core Features](#-core-features)
- [Authentication & Security](#-authentication--security)
- [API Documentation](#-api-documentation)
- [Database Architecture](#️-database-architecture)
- [Project Setup](#️-project-setup)
- [Running the Application](#️-running-the-application)
- [API Testing](#-api-testing)
- [Deployment](#️-deployment)
- [Precautions & Project Scope](#️-precautions--project-scope)
- [Author](#-author)
- [License](#-license)

---

## 🛠️ Tech Stack & Tools

### Backend & Frameworks
- **Java 25:** Core programming language.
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
| :--- | :--- |
| **Controller Layer** | Receives HTTP requests and returns API responses. |
| **Service Layer** | Handles application business logic. |
| **Repository Layer** | Performs database operations through Spring Data JPA. |
| **Database Layer** | Stores and manages persistent application data. |

**Typical request execution:**
`Frontend → Spring Security → Controller → Service → Repository → MySQL`

---

## ✨ Core Features

### 1. User Authentication
- User registration and login.
- Password encryption using BCrypt.
- JWT token generation and validation.
- Google OAuth 2.0 / OpenID Connect login.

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

### 2. Google OAuth 2.0 / OpenID Connect Authentication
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
For protected API requests, the client must provide a valid JWT in the `Authorization` header:

```text
Authorization: Bearer <your_jwt_token>
```

The custom JWT authentication filter validates the token and establishes the authenticated user in the Spring Security context before the request reaches the protected controller.

---

## 🌐 API Documentation

### Base URLs
| Environment | Base URL |
| :--- | :--- |
| **Local** | `http://localhost:8080` |
| **Production** | `https://maxtodo-backend-50048605494.development.catalystappsail.in` |

> **Important:** All `/api/application/**` endpoints are protected and require a valid JWT token in the `Authorization` header.

### 1. Public Endpoints
These endpoints do not require JWT authentication.

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/public/total` | Retrieve public application statistics/totals |
| `GET` | `/api/public/sucess` | Public health/success check endpoint |

### 2. Authentication Endpoints
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/auth/signup` | Register a new user account |
| `POST` | `/api/auth/signin` | Authenticate credentials and issue a JWT |
| `GET` | `/oauth2/authorization/google` | Initiate Google OAuth 2.0 / OIDC login |

### 3. Category Management (Protected)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/application/create` | Create a new category |
| `GET` | `/api/application/categories` | Fetch categories for the authenticated user |
| `PUT` | `/api/application/categories/update` | Update an existing category |
| `DELETE` | `/api/application/categories/delete` | Delete a category |

### 4. Task Management (Protected)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/application/taskcreate` | Retrieve task creation metadata / tasks |
| `POST` | `/api/application/tasks` | Create a new task |
| `PUT` | `/api/application/task/{id}` | Update an existing task by ID |
| `PATCH` | `/api/application/task/{id}/toggle` | Toggle task completion status |
| `DELETE` | `/api/application/task/delete/{id}` | Delete a task by ID |

### Authorization Header Example
For all protected endpoints, include:
```http
Authorization: Bearer your_jwt_token
Content-Type: application/json
```

---

## 🗄️ Database Architecture

MaxTodo uses **MySQL** as its relational database. The database is designed to support local user credentials and Google OAuth 2.0 / OpenID Connect identities while organizing tasks under user-defined categories.

### Database Diagram
![Database Architecture](src/main/resources/assets/db_architecture.png)

### Main Database Components
| Component | Description |
| :--- | :--- |
| **Users** | Stores user account information (`user_id`, `user_name`, `email`, nullable `password`). |
| **Auth Identities** | Stores OAuth2 identity mappings (`identity_id`, `user_id`, `provider`, `provider_subject`). |
| **Categories** | Stores user-defined categories (`category_id`, `user_id`, `category_name`). |
| **Tasks** | Stores task information (`task_id`, `category_id`, `task_name`, `isCompleted`). |

Spring Data JPA and Hibernate handle entity mapping and database interactions.

---

## ⚙️ Project Setup

Follow these steps to run the MaxTodo backend locally.

### Prerequisites
Install the following tools:
- Java Development Kit (JDK 25)
- Maven
- MySQL Server
- IntelliJ IDEA (recommended)
- Git
- Postman (for API testing)

### 1. Clone the Repository
```bash
git clone [https://github.com/jeffy-d-martin/MaxTodo-Backend.git](https://github.com/jeffy-d-martin/MaxTodo-Backend.git)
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
The application uses environment variables to manage sensitive configuration. Configure the following variables in your terminal, IntelliJ IDEA Run Configuration, or deployment platform:

| Variable | Description |
| :--- | :--- |
| `DB_URL` | JDBC connection URL for MySQL (e.g., `jdbc:mysql://localhost:3306/maxtodo`) |
| `DB_USERNAME` | MySQL database username |
| `DB_PASSWORD` | MySQL database password |
| `GOOGLE_CLIENT_ID` | Google Cloud OAuth 2.0 Client ID |
| `GOOGLE_CLIENT_SECRET` | Google Cloud OAuth 2.0 Client Secret |
| `JWT_KEY` | Secret key used for signing and validating JWT tokens |
| `Re-Direct` | Frontend redirect URL after successful OAuth2 authentication |

**Example (Windows PowerShell):**
```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/maxtodo"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_database_password"
$env:GOOGLE_CLIENT_ID="your_google_client_id"
$env:GOOGLE_CLIENT_SECRET="your_google_client_secret"
$env:JWT_KEY="your_jwt_secret_key"
$env:Re-Direct="[https://maxtodo.vercel.app](https://maxtodo.vercel.app)"
```

**Example (Linux / macOS):**
```bash
export DB_URL="jdbc:mysql://localhost:3306/maxtodo"
export DB_USERNAME="root"
export DB_PASSWORD="your_database_password"
export GOOGLE_CLIENT_ID="your_google_client_id"
export GOOGLE_CLIENT_SECRET="your_google_client_secret"
export JWT_KEY="your_jwt_secret_key"
export Re-Direct="[https://maxtodo.vercel.app](https://maxtodo.vercel.app)"
```

> Make sure your `application.yml` references these environment variables instead of hardcoding credentials. Never commit Google client secrets, JWT keys, or database passwords to GitHub.

### 4. Configure Google OAuth2
To enable Google login:
1. Open the Google Cloud Console.
2. Create or select a Google Cloud project.
3. Configure the OAuth consent screen.
4. Create OAuth 2.0 Client Credentials.
5. Configure the authorized redirect URI to match your Spring Security OAuth2 configuration.
6. Add `GOOGLE_CLIENT_ID` and `GOOGLE_CLIENT_SECRET` to your environment variables.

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

Alternatively, build and run the JAR:
```bash
./mvnw clean package
java -jar target/*.jar
```

Once the application starts successfully, the local backend will be available at:
`http://localhost:8080`

---

## 🧪 API Testing

Postman is used to test the REST API endpoints.

### Recommended Testing Sequence
1. Register a new account using the signup endpoint.
2. Sign in using the registered credentials.
3. Retrieve the JWT token from the authentication response.
4. Configure the Bearer Token in Postman.
5. Test category creation and retrieval.
6. Test task creation and retrieval.
7. Test task update and completion toggle.
8. Test task deletion.
9. Test Google OAuth 2.0 authentication separately.

For protected requests, use:
`Authorization → Bearer Token → Your JWT`

---

## ☁️ Deployment

The backend application is deployed using **Zoho Catalyst AppSail**.

The deployment platform provides:
- Java backend application hosting.
- Environment variable configuration.
- Application deployment and management.
- Production API access.

**Startup Command:**
```bash
java -jar MaxTodo-0.0.1-SNAPSHOT.jar
```

**Production API:**
`https://maxtodo-backend-50048605494.development.catalystappsail.in`

---

## ⚠️ Precautions & Project Scope

> **Note on Exception Handling:** Most API endpoints in this project are built to handle valid (happy-path) requests and do not implement comprehensive global exception handling (`@ControllerAdvice`) or exhaustive input validation. This project was intentionally focused on learning and implementing **Spring Security**, **JWT**, and **OAuth 2.0 (OpenID Connect)** authentication flows. Please ensure valid request payloads and headers when testing the endpoints.

---

## 👨‍💻 Author

**Jeffy D Martin**
- **GitHub:** [jeffy-d-martin](https://github.com/jeffy-d-martin)
- **LinkedIn:** [Jeffy D Martin](https://www.linkedin.com/in/jeffy-d-martin-099702353)
- **Project Repository:** [MaxTodo Backend](https://github.com/jeffy-d-martin/MaxTodo-Backend)

---

## 📄 License

This project is developed for learning and practical application development purposes.
````[cite: 7, 9, 10]
