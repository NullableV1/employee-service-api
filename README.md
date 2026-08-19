# Employee Management API

A Spring Boot REST API for managing employees, departments, and leave requests.
The application uses PostgreSQL, UUID-based entities, Jakarta Validation, and a consistent response wrapper for both
success and error cases.

## Features

- Create, read, update, and delete employees
- Create, read, update, and delete departments
- Create leave requests for employees
- List leave requests by employee
- Request validation with Jakarta Validation
- Centralized exception handling
- Consistent API responses with `GlobalResponse`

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
- PostgreSQL running locally
- A database named `demo_db`

## Configuration

The app reads database settings from `src/main/resources/application.properties`.

Default local settings:

- URL: `jdbc:postgresql://localhost:5432/demo_db`
- Username: `demo_user`
- Password: `123456`

Update these values to match your local environment before running the application.

## Run the Application

```bash
mvn spring-boot:run
```

## API Endpoints

### Employees

| Method | Endpoint                  | Description        |
|--------|---------------------------|--------------------|
| GET    | `/employees`              | Get all employees  |
| GET    | `/employees/{employeeId}` | Get employee by ID |
| POST   | `/employees`              | Create employee    |
| PUT    | `/employees/{employeeId}` | Update employee    |
| DELETE | `/employees/{employeeId}` | Delete employee    |

### Leave Requests

| Method | Endpoint                                 | Description                            |
|--------|------------------------------------------|----------------------------------------|
| POST   | `/employees/{employeeId}/leave-request`  | Create a leave request for an employee |
| GET    | `/employees/{employeeId}/leave-requests` | Get all leave requests for an employee |

### Departments

| Method | Endpoint                      | Description          |
|--------|-------------------------------|----------------------|
| GET    | `/departments`                | Get all departments  |
| GET    | `/departments/{departmentId}` | Get department by ID |
| POST   | `/departments`                | Create department    |
| PUT    | `/departments/{departmentId}` | Update department    |
| DELETE | `/departments/{departmentId}` | Delete department    |

## Example Requests

### Create Employee

```json
{
  "firstName": "Ayoub",
  "lastName": "Nasro",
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

Successful responses use this structure:

```json
{
  "status": "success",
  "data": {}
}
```

Validation and error responses use:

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
├── controllers
├── services
├── abstracts
├── repos
├── models
├── dtos
└── shared
```

## Notes

- IDs are UUIDs
- Leave requests are linked to employees
- Employees are linked to departments
- This project uses a global exception handler for validation and application errors
