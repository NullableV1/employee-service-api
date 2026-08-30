# Employee Management API

Secure Spring Boot REST API for managing employees, departments, leave requests, and user accounts with JWT-based authentication.

## Overview

This project exposes a layered backend for employee administration. It supports employee and department CRUD, leave request creation and listing, user signup/login, and role-based access control backed by Spring Security.

## Features

- Employee CRUD operations
- Department CRUD operations
- Leave request creation and employee-specific listing
- User signup linked to an existing employee record
- Login with JWT issuance
- BCrypt password hashing
- Stateless authentication with a JWT request filter
- Role-based authorization for `ADMIN` and `USER`
- Jakarta Bean Validation on request DTOs
- Centralized error handling with a consistent response wrapper
- UUID identifiers across domain entities

## Architecture

```text
Controller -> Service -> Repository -> PostgreSQL
```

Main packages:

- `controllers` exposes REST endpoints
- `services` contains business logic
- `repos` contains Spring Data JPA repositories
- `models` contains JPA entities
- `dtos` contains request payloads
- `config` contains security and JWT classes
- `shared` contains response and exception handling types
- `utils` contains ownership checks used by method security
- `abstracts` contains service interfaces

## Authentication & Security

Authentication is implemented with Spring Security, JWT, and BCrypt.

- `POST /auth/signup` creates a `UserAccount` for an existing `Employee`
- Passwords are stored using `BCryptPasswordEncoder`
- `POST /auth/login` authenticates through `AuthenticationManager`
- `UserDetailsServiceImpl` loads users from `UserAccountRepo`
- `JwtHelper` generates and validates tokens
- JWT subject is the username
- Login tokens also include a `userId` claim
- JWTs expire after 14 days
- `JwtAuthFilter` extends `OncePerRequestFilter` and reads `Authorization: Bearer <token>`
- The filter validates the token, loads `UserDetails`, and sets the `SecurityContext`
- `JwtAuthFilter` is registered before `UsernamePasswordAuthenticationFilter`
- `AuthenticationManager` is configured with `UserDetailsServiceImpl` and `BCryptPasswordEncoder`
- `SecurityConfig` uses `@EnableMethodSecurity`
- CSRF and CORS are disabled in the security configuration

JWT signing uses the `jwt.secret` property as a Base64-decoded HMAC key.

## Authorization

Method and route authorization are both used.

| Resource / Action | ADMIN | USER |
| --- | ---: | ---: |
| Sign up | ✅ | ✅ |
| Login | ✅ | ✅ |
| List all employees | ✅ | ❌ |
| Create employee | ✅ | ❌ |
| Get employee by ID | ✅ | ✅ if owner |
| Update employee | ✅ | ✅ if owner |
| Delete employee | ✅ | ❌ |
| Create leave request | ✅ | ✅ if owner |
| List leave requests for an employee | ✅ | ✅ if owner |
| List departments | ✅ | ❌ |
| Get department by ID | ✅ | ❌ |
| Create department | ✅ | ❌ |
| Update department | ✅ | ❌ |
| Delete department | ✅ | ❌ |

Ownership checks are implemented in `SecurityUtils.isOwner(...)` using the authenticated username and `UserAccountRepo.isOwner(...)`.

## API Endpoints

### Authentication

| Method | Path | Auth | Role | Request | Response |
| --- | --- | --- | --- | --- | --- |
| POST | `/auth/signup` | No | - | `SignUpRequest` | `201 Created`, `GlobalResponse<String>` with `Signed Up` |
| POST | `/auth/login` | No | - | `LoginRequest` | `200 OK`, `GlobalResponse<String>` with JWT |

### Employees

| Method | Path | Auth | Role | Request | Response |
| --- | --- | --- | --- | --- | --- |
| GET | `/employees` | Yes | `ADMIN` | - | `200 OK`, `GlobalResponse<List<Employee>>` |
| GET | `/employees/{employeeId}` | Yes | `ADMIN` or owner | Path UUID | `200 OK`, `GlobalResponse<Employee>` |
| POST | `/employees` | Yes | `ADMIN` | `EmployeeCreate` | `201 Created`, `GlobalResponse<Employee>` |
| PUT | `/employees/{employeeId}` | Yes | `ADMIN` or owner | Path UUID + `EmployeeUpdate` | `200 OK`, `GlobalResponse<Employee>` |
| DELETE | `/employees/{employeeId}` | Yes | `ADMIN` | Path UUID | `204 No Content` |

### Leave Requests

| Method | Path | Auth | Role | Request | Response |
| --- | --- | --- | --- | --- | --- |
| POST | `/employees/{employeeId}/leave-requests` | Yes | `ADMIN` or owner | Path UUID + `LeaveRequestCreate` | `201 Created`, `GlobalResponse<LeaveRequest>` |
| GET | `/employees/{employeeId}/leave-requests` | Yes | `ADMIN` or owner | Path UUID | `200 OK`, `GlobalResponse<List<LeaveRequest>>` |

### Departments

| Method | Path | Auth | Role | Request | Response |
| --- | --- | --- | --- | --- | --- |
| GET | `/departments` | Yes | `ADMIN` | - | `200 OK`, `GlobalResponse<List<Department>>` |
| GET | `/departments/{departmentId}` | Yes | `ADMIN` | Path UUID | `200 OK`, `GlobalResponse<Department>` |
| POST | `/departments` | Yes | `ADMIN` | `DepartmentCreate` | `201 Created`, `GlobalResponse<Department>` |
| PUT | `/departments/{departmentId}` | Yes | `ADMIN` | Path UUID + `DepartmentCreate` | `200 OK`, `GlobalResponse<Department>` |
| DELETE | `/departments/{departmentId}` | Yes | `ADMIN` | Path UUID | `204 No Content` |

## Data Model

The JPA mappings define these relationships:

- `UserAccount` `@OneToOne` `Employee`
- `Employee` `@ManyToOne` `Department`
- `LeaveRequest` `@ManyToOne` `Employee`

```text
UserAccount --(OneToOne)--> Employee
Employee --(ManyToOne)--> Department
LeaveRequest --(ManyToOne)--> Employee
```

All primary keys are UUIDs.

## Validation & Error Handling

Request validation is applied with Jakarta Bean Validation:

- `SignUpRequest`: required username, password, and employee ID
- `LoginRequest`: required username and password
- `EmployeeCreate`: required names, email, phone number, hire date, position, and department ID
- `EmployeeUpdate`: required names, phone number, and position
- `DepartmentCreate`: required department name
- `LeaveRequestCreate`: required reason, start date, and end date

Validation annotations used in the project include `@NotNull`, `@Size`, `@Email`, `@Pattern`, `@PastOrPresent`, and `@FutureOrPresent`.

Global error handling is implemented in `GlobalExceptionResponse`:

- `MethodArgumentNotValidException` returns field-level validation errors
- `CustomResponseException` returns application-specific errors and status codes
- `NoResourceFoundException` returns a 404 response with `Resource is Not Found`

Successful and error responses are wrapped by `GlobalResponse<T>`.

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 25 | Backend language |
| Spring Boot 4.1.0 | Application framework |
| Spring WebMVC | REST API layer |
| Spring Data JPA | Persistence |
| Spring Security | Authentication and authorization |
| JWT (`jjwt` 0.12.6) | Token-based authentication |
| Jakarta Validation | Request validation |
| PostgreSQL | Database |
| Lombok | Boilerplate reduction |
| Maven | Build and dependency management |

## Configuration

`src/main/resources/application.properties` contains the local configuration keys used by the app.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/demo_db
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
jwt.secret=YOUR_JWT_SECRET_BASE64
```

Notes:

- `jwt.secret` must be a Base64-encoded HMAC key
- `ddl-auto=none` means the schema must already exist in PostgreSQL

## Running the Project

1. Clone the repository
2. Create the PostgreSQL database and schema
3. Update `src/main/resources/application.properties`
4. Build the project with `./mvnw clean package`
5. Run the application with `./mvnw spring-boot:run`

## Example Authentication Flow

### 1. Sign up

```http
POST /auth/signup
Content-Type: application/json

{
  "username": "jdoe",
  "password": "secret123",
  "employeeId": "2c3d7a8f-1f2a-4c2e-9c1a-7d0d6f3d1111"
}
```

### 2. Login

```http
POST /auth/login
Content-Type: application/json

{
  "username": "jdoe",
  "password": "secret123"
}
```

### 3. Receive JWT

```json
{
  "status": "success",
  "data": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 4. Call a protected endpoint

```http
GET /employees/2c3d7a8f-1f2a-4c2e-9c1a-7d0d6f3d1111
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

## Project Structure

```text
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── DemoApplication.java
│   │   ├── abstracts/
│   │   │   ├── DepartmentService.java
│   │   │   ├── EmployeeService.java
│   │   │   └── LeaveRequestService.java
│   │   ├── config/
│   │   │   ├── JwtAuthFilter.java
│   │   │   ├── JwtHelper.java
│   │   │   └── SecurityConfig.java
│   │   ├── controllers/
│   │   │   ├── AuthControllers.java
│   │   │   ├── DepartmentController.java
│   │   │   └── EmployeeController.java
│   │   ├── dtos/
│   │   ├── models/
│   │   ├── repos/
│   │   ├── services/
│   │   ├── shared/
│   │   └── utils/
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/demo/DemoApplicationTests.java
```

## Engineering Highlights

- Layered REST API design
- JWT authentication with stateless security
- Role-based authorization plus ownership checks
- BCrypt password hashing
- JPA entity relationships with UUID identifiers
- Validation-driven request handling
- Centralized exception handling
- Standardized API response wrappers
