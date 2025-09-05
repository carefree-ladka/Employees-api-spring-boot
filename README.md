# Employee API

A RESTful Employee Management API built with Spring Boot featuring CRUD operations, validation, search, pagination, and sorting capabilities.

## Features

- Complete CRUD operations for employees
- Input validation using Bean Validation
- Search functionality across employee data
- Pagination and sorting support
- Structured API responses
- Exception handling

## Getting Started

### Prerequisites
- Java 17+
- Maven

### Run the Application
```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/employees` | Get all employees |
| GET    | `/employees/{id}` | Get employee by ID |
| POST   | `/employees` | Create new employee |
| PUT    | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |
| GET    | `/employees/search` | Search employees with pagination |

## API Examples

### Get all employees
```bash
curl http://localhost:8080/employees
```

### Get employee by ID
```bash
curl http://localhost:8080/employees/1
```

### Create a new employee
```bash
curl -X POST http://localhost:8080/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@company.com",
    "department": "Engineering",
    "position": "Software Developer"
  }'
```

### Update an employee
```bash
curl -X PUT http://localhost:8080/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Smith",
    "email": "john.smith@company.com",
    "department": "Engineering",
    "position": "Senior Software Developer"
  }'
```

### Delete an employee
```bash
curl -X DELETE http://localhost:8080/employees/1
```

### Search employees with pagination
```bash
# Basic search
curl "http://localhost:8080/employees/search?search=john"

# Search with pagination and sorting
curl "http://localhost:8080/employees/search?search=engineer&page=0&size=5&sortBy=name&direction=desc"
```

## Search & Pagination Parameters

| Parameter | Default | Description |
|-----------|---------|-------------|
| `search` | - | Search term (optional) |
| `page` | 0 | Page number |
| `size` | 10 | Items per page |
| `sortBy` | id | Field to sort by |
| `direction` | asc | Sort direction (asc/desc) |

## Response Format

### Success Response
```json
{
  "id": 1,
  "message": "Employee created successfully"
}
```

### Employee Data
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@company.com",
  "department": "Engineering",
  "position": "Software Developer"
}
```

### Paginated Response
```json
{
  "content": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john.doe@company.com"
    }
  ],
  "totalElements": 100,
  "totalPages": 10,
  "number": 0,
  "size": 10
}
```

## Tech Stack

- Spring Boot
- Spring Data JPA
- Bean Validation
- Lombok
- H2/MySQL Database (configurable)
