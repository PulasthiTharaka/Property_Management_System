# Architecture

Drawn from the current code.

## Classes

```mermaid
classDiagram
    HttpServlet <|-- LoginServlet
    HttpServlet <|-- LogoutServlet
    HttpServlet <|-- RegistrationServlet
    HttpServlet <|-- AdminPageServlet
    HttpServlet <|-- PropertySearchServlet
    AdminPageServlet <|-- ProfileServlet
    AdminPageServlet <|-- UpdateAdminServlet
    AdminPageServlet <|-- DeleteAdminServlet
    HttpFilter <|-- AuthFilter
    LoginServlet --> AdminDao
    RegistrationServlet --> AdminDao
    AdminPageServlet --> AdminDao
    AdminDao ..> Admin
    AdminDao ..> Passwords
    AdminDao ..> Database
    PropertySearchServlet --> PropertyDao
    PropertyDao ..> Property
    PropertyDao ..> Database
```

## Updating a profile

```mermaid
sequenceDiagram
    actor Admin
    participant AuthFilter
    participant UpdateAdminServlet
    participant AdminDao
    participant MySQL
    Admin->>AuthFilter: POST /update
    alt not logged in
        AuthFilter-->>Admin: Redirect to /login
    else logged in
        AuthFilter->>UpdateAdminServlet: Continue
        UpdateAdminServlet->>UpdateAdminServlet: Validate the form
        UpdateAdminServlet->>AdminDao: update(session admin id, form)
        AdminDao->>MySQL: Prepared UPDATE
        UpdateAdminServlet-->>Admin: Redirect to /profile
    end
```

## Database

The two tables are independent.

```mermaid
erDiagram
    ADMIN {
        int id PK
        varchar name UK
        varchar email
        varchar nic
        char phone
        varchar password_hash
    }
    SELL {
        int id PK
        varchar type
        varchar size
        varchar city
        varchar near
        decimal price
    }
```
