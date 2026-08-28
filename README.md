# Employee Management API

A Spring Boot REST API for managing employees, departments, and leave requests.
It uses PostgreSQL, UUID identifiers, Jakarta Validation, and a consistent response envelope for success and error cases.

## Features

- Employee CRUD operations
- Department CRUD operations
- Leave request creation and listing per employee
- Request validation with Jakarta Validation
- Centralized exception handling
- Standardized API responses through `GlobalResponse`

## Tech Stack

- Java 25
- Spring Boot 4.1
- Spring Web MVC
- Spring Data JPA
- Jakarta Validation
- PostgreSQL
- Lombok
- Maven

## Prerequisites

- Java 25
- Maven
- PostgreSQL
- A local database named `demo_db`

## Configuration

Database settings are defined in `src/main/resources/application.properties`.

Default configuration:

- `spring.datasource.url=jdbc:postgresql://localhost:5432/demo_db`
- `spring.datasource.username=demo_user`
- `spring.datasource.password=123456`

Update these values to match your local environment before starting the application.

## Run the Application

```bash
mvn spring-boot:run
```

## API Endpoints

### Employees

| Method | Endpoint | Description |
|---|---|---|
| GET | `/employees` | Get all employees |
| GET | `/employees/{employeeId}` | Get employee by ID |
| POST | `/employees` | Create employee |
| PUT | `/employees/{employeeId}` | Update employee |
| DELETE | `/employees/{employeeId}` | Delete employee |

### Leave Requests

| Method | Endpoint | Description |
|---|---|---|
| POST | `/employees/{employeeId}/leave-request` | Create a leave request for an employee |
| GET | `/employees/{employeeId}/leave-requests` | Get all leave requests for an employee |

### Departments

| Method | Endpoint | Description |
|---|---|---|
| GET | `/departments` | Get all departments |
| GET | `/departments/{departmentId}` | Get department by ID |
| POST | `/departments` | Create department |
| PUT | `/departments/{departmentId}` | Update department |
| DELETE | `/departments/{departmentId}` | Delete department |

## Example Requests

### Create Employee

```json
{
  "firstName": "Ayoub",
  "lastName": "Nasr",
  "email": "ayoub@example.com",
  "phoneNumber": "+213603955721",
  "hireDate": "2026-08-01",
  "position": "Software Engineer",
  "departmentId": "b1f4f9b0-2c19-4a6f-9f86-8c6f3c1b3a21"
}
```

### Create Department

```json
{
  "name": "Engineering"
}
```

### Create Leave Request

```json
{
  "reason": "Annual leave",
  "startDate": "2026-08-20",
  "endDate": "2026-08-25"
}
```

## Response Format

Success response:

```json
{
  "status": "success",
  "data": {}
}
```

Validation or error response:

```json
{
  "status": "error",
  "errors": [
    {
      "message": "..."
    }
  ]
}
```

## Validation Rules

- Employee first and last names must be 2 to 50 characters
- Email must be valid
- Phone number must match the expected format
- Hire date cannot be in the future
- Department name must be 2 to 50 characters
- Leave request reason must be 2 to 100 characters
- Leave request dates must be present or future dates

## Project Structure

```text
src/main/java/com/example/demo
├── abstracts
├── controllers
├── dtos
├── models
├── repos
├── services
└── shared
```

## Notes

- All entity IDs are UUIDs
- Employees belong to departments
- Leave requests belong to employees
- Errors are handled globally through `@ControllerAdvice`
