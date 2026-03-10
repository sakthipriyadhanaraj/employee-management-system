# 🗂️ Employee Management System

A production-structured Spring Boot REST API with layered architecture,
input validation, pagination, and centralized exception handling.

## ⚡ Design Decisions
**Why Controller-Service-Repository?** Each layer has a single responsibility.
Controllers handle HTTP. Services hold business logic. Repositories talk to DB.
This made it easy to swap H2 (dev) for MySQL (prod) without touching business logic.

**Why centralized exception handling?** Instead of try-catch in every controller,
one @ControllerAdvice class catches all exceptions and returns consistent
error responses. Clean, maintainable, and easy to extend.

**Why pagination?** A GET /employees endpoint that returns all records
will kill performance at scale. Pagination from day one is a good habit.

## 🏗️ Architecture
  HTTP Request → EmployeeController → EmployeeService → EmployeeRepository → H2/MySQL
                       ↕
              GlobalExceptionHandler (@ControllerAdvice)

## 📡 API Endpoints
| Method | Endpoint                  | Description                    |
|--------|---------------------------|--------------------------------|
| GET    | /api/employees?page=0&size=10 | Get paginated employee list |
| GET    | /api/employees/{id}       | Get employee by ID             |
| POST   | /api/employees            | Create new employee            |
| PUT    | /api/employees/{id}       | Update employee                |
| DELETE | /api/employees/{id}       | Delete employee                |

## 🛠️ Tech Stack
- Java 17, Spring Boot 3, Spring Data JPA
- H2 In-Memory Database (dev), easily switchable to MySQL
- Maven, JUnit 5

## 🚀 Run Locally
```bash
git clone https://github.com/sakthipriyadhanaraj/employee-management-system
cd employee-management-system
./mvnw spring-boot:run
# API available at http://localhost:8080
# H2 Console at http://localhost:8080/h2-console
```
