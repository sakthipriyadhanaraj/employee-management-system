# Employee Management System

A basic Spring Boot REST API for managing employee records using Java, Spring Data JPA and an H2 in-memory database.

## Features

- Create, list, retrieve, update and delete employees.
- Validate employee names and departments.
- Return appropriate HTTP status codes for successful operations and invalid or missing records.
- Organize the code into controller, service, repository and entity classes.

## Tech stack

- Java 17
- Spring Boot 4.0.2, Spring MVC, Spring Data JPA
- H2 in-memory database
- Maven Wrapper, Jakarta Validation and JUnit

## Architecture

HTTP request → EmployeeController → EmployeeService → EmployeeRepository → H2

## API endpoints

| Method | Endpoint | Success |
| --- | --- | --- |
| GET | /api/employees | 200 OK |
| GET | /api/employees/{id} | 200 OK |
| POST | /api/employees | 201 Created |
| PUT | /api/employees/{id} | 200 OK |
| DELETE | /api/employees/{id} | 204 No Content |

Missing employee IDs return 404 Not Found for retrieve, update and delete. Invalid input returns 400 Bad Request.

## Run locally

Install Java 17 or a compatible JDK. Clone the repository and run the Maven Wrapper from its root.

```powershell
git clone https://github.com/sakthipriyadhanaraj/employee-management-system.git
cd employee-management-system
.\mvnw.cmd spring-boot:run
```

On macOS or Linux, run `bash ./mvnw spring-boot:run`.

Open http://localhost:8080/api/employees. The local H2 console is at http://localhost:8080/h2-console, using JDBC URL `jdbc:h2:mem:testdb`, username `sa` and the configured password in `application.properties`. The database is in memory and resets when the application stops.

## Example request

In Postman, send POST to `http://localhost:8080/api/employees` with Body → raw → JSON:

```json
{
  "name": "Ananya",
  "department": "Engineering"
}
```

Expect 201 Created with the generated employee ID. Use that ID in GET, PUT or DELETE. PUT accepts the same name and department fields.

## Run tests

```powershell
.\mvnw.cmd test
```
