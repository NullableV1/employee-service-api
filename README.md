# Employee Service API

A simple RESTful Employee Management API built with Spring Boot. This project demonstrates the fundamentals of building
REST APIs, including CRUD operations, request validation, exception handling, and standardized API responses.

## Features

- Create an employee
- Retrieve all employees
- Retrieve an employee by ID
- Update employee information
- Delete an employee
- Request validation using Jakarta Validation
- Global exception handling with `@RestControllerAdvice`
- Custom exceptions
- Consistent API response format
- HTTP status code handling with `ResponseEntity`

## Technologies

- Java 21
- Spring Boot
- Spring Web
- Jakarta Validation
- Lombok
- Maven

## API Endpoints

| Method | Endpoint          | Description                 |
|--------|-------------------|-----------------------------|
| GET    | `/employees`      | Get all employees           |
| GET    | `/employees/{id}` | Get employee by ID          |
| POST   | `/employees`      | Create a new employee       |
| PUT    | `/employees/{id}` | Update an existing employee |
| DELETE | `/employees/{id}` | Delete an employee          |

## Sample Request

```json
{
  "firstName": "Ayoub",
  "lastName": "Nasr",
  "email": "ayoub@example.com",
  "phoneNumber": "+213603955721",
  "hireDate": "2026-08-01",
  "position": "Software Engineer"
}
```

## Project Structure

```
src
└── main
    ├── controllers
    ├── models
    ├── shared
    └── DemoApplication.java
```

## Learning Objectives

This project was created to practice:

- REST API fundamentals
- HTTP methods (GET, POST, PUT, DELETE)
- Request and response handling
- Validation
- Exception handling
- Building clean Spring Boot controllers

## Future Improvements

- Database integration (PostgreSQL/MySQL)
- Spring Data JPA
- Service and Repository layers
- Authentication & Authorization
- Pagination and filtering
- Unit and integration testing

## License

This project is for learning and educational purposes.