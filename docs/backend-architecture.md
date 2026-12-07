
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
