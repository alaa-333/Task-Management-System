# Task Management System

A RESTful API application built with Spring Boot for managing tasks. This system provides CRUD operations for tasks with status tracking and validation.

## Features

- ✅ Create, Read, Update, and Delete tasks
- ✅ Filter tasks by status (PENDING, COMPLETED)
- ✅ Input validation with detailed error messages
- ✅ Global exception handling
- ✅ RESTful API design
- ✅ JPA/Hibernate for database operations
- ✅ Oracle Database integration
- ✅ Automatic timestamp tracking (createdAt, updatedAt)

## Tech Stack

- **Java**: 17
- **Spring Boot**: 3.5.7
- **Database**: Oracle Database (ojdbc11)
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **Libraries**:
  - Lombok (for reducing boilerplate code)
  - Spring Boot Validation
  - Spring Boot Web

## Prerequisites

Before running this application, ensure you have the following installed:

- **Java JDK 17** or higher
- **Maven 3.6+**
- **Oracle Database** (with a database instance running)
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code recommended)

## Project Structure

```
Task-Management-System/
├── src/
│   ├── main/
│   │   ├── java/com/example/Task_Management_System/
│   │   │   ├── controller/          # REST controllers
│   │   │   │   └── TaskController.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── request/
│   │   │   │   │   └── TaskRequest.java
│   │   │   │   └── response/
│   │   │   │       ├── TaskResponse.java
│   │   │   │       └── ErrorResponse.java
│   │   │   ├── exception/           # Exception handling
│   │   │   │   ├── ErrorCode.java
│   │   │   │   └── GlobalExceptionHandling.java
│   │   │   ├── mapper/              # Entity-DTO mappers
│   │   │   │   └── TaskMapper.java
│   │   │   ├── model/               # Entity models
│   │   │   │   ├── Task.java
│   │   │   │   └── TaskStatus.java
│   │   │   ├── repository/          # Data access layer
│   │   │   │   └── TaskRepository.java
│   │   │   ├── service/             # Business logic
│   │   │   │   └── TaskService.java
│   │   │   └── TaskManagementSystemApplication.java
│   │   └── resources/
│   │       └── application.yaml     # Application configuration
│   └── test/                        # Test files
├── pom.xml                          # Maven dependencies
└── README.md
```

## Configuration

### Database Setup

1. Ensure Oracle Database is running on your system
2. Update the database connection details in `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:oracle:thin:@//localhost:1521/orclpdb
    username: hr
    password: hr
    driver-class-name: oracle.jdbc.OracleDriver

  jpa:
    hibernate:
      ddl-auto: create  # Creates tables automatically (use 'update' for production)
      show-sql: true    # Shows SQL queries in console
```

**Note**: Update the `url`, `username`, and `password` according to your Oracle Database configuration.

## Installation & Setup

1. **Clone the repository** (if applicable):
   ```bash
   git clone <repository-url>
   cd Task-Management-System
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```
   
   Or run the main class `TaskManagementSystemApplication` from your IDE.

4. **Verify the application is running**:
   - The application will start on `http://localhost:8080` (default Spring Boot port)
   - Check the console for any startup errors

## API Endpoints

Base URL: `http://localhost:8080/api/tasks`

### 1. Create a Task
- **Endpoint**: `POST /api/tasks`
- **Request Body**:
  ```json
  {
    "title": "Complete project documentation",
    "description": "Write comprehensive README and API documentation",
    "taskStatus": "PENDING"
  }
  ```
- **Response**: `201 Created`
  ```json
  {
    "title": "Complete project documentation",
    "description": "Write comprehensive README and API documentation",
    "status": "PENDING",
    "createdAt": "2024-01-15T10:30:00"
  }
  ```

### 2. Get All Tasks
- **Endpoint**: `GET /api/tasks`
- **Response**: `200 OK`
  ```json
  [
    {
      "title": "Complete project documentation",
      "description": "Write comprehensive README and API documentation",
      "status": "PENDING",
      "createdAt": "2024-01-15T10:30:00"
    }
  ]
  ```

### 3. Get Task by ID
- **Endpoint**: `GET /api/tasks/{id}`
- **Response**: `200 OK`
  ```json
  {
    "title": "Complete project documentation",
    "description": "Write comprehensive README and API documentation",
    "status": "PENDING",
    "createdAt": "2024-01-15T10:30:00"
  }
  ```

### 4. Update a Task
- **Endpoint**: `PUT /api/tasks/{id}`
- **Request Body**:
  ```json
  {
    "title": "Complete project documentation",
    "description": "Write comprehensive README and API documentation",
    "taskStatus": "COMPLETED"
  }
  ```
- **Response**: `200 OK`
  ```json
  {
    "title": "Complete project documentation",
    "description": "Write comprehensive README and API documentation",
    "status": "COMPLETED",
    "createdAt": "2024-01-15T10:30:00"
  }
  ```

### 5. Delete a Task
- **Endpoint**: `DELETE /api/tasks/{id}`
- **Response**: `204 No Content`

### 6. Get Tasks by Status
- **Endpoint**: `GET /api/tasks/status?status={PENDING|COMPLETED}`
- **Example**: `GET /api/tasks/status?status=PENDING`
- **Response**: `200 OK` (or `204 No Content` if no tasks found)
  ```json
  [
    {
      "title": "Complete project documentation",
      "description": "Write comprehensive README and API documentation",
      "status": "PENDING",
      "createdAt": "2024-01-15T10:30:00"
    }
  ]
  ```

## Validation Rules

The following validation rules apply to task creation and updates:

- **Title**:
  - Cannot be blank
  - Must be between 3 and 100 characters

- **Description**:
  - Cannot be blank
  - Maximum 500 characters

- **Task Status**:
  - Required field
  - Must be one of: `PENDING` or `COMPLETED`

## Error Handling

The application includes global exception handling with structured error responses:

### Validation Error Example
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "errorCode": "VAL-001",
  "message": "Validation failed",
  "path": "/api/tasks",
  "details": {
    "title": "title must be between 3-100 lenght",
    "description": "desc can be not blank"
  }
}
```

### Invalid Enum Value Example
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "path": "/api/tasks/status",
  "error": "Invalid value for field ''. Allowed values: [PENDING, COMPLETED]"
}
```

## Testing the API

You can test the API using:

- **Postman**
- **cURL**
- **HTTPie**
- **Any REST client**

### Example cURL Commands

**Create a task**:
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "description": "This is a test task",
    "taskStatus": "PENDING"
  }'
```

**Get all tasks**:
```bash
curl http://localhost:8080/api/tasks
```

**Get task by ID**:
```bash
curl http://localhost:8080/api/tasks/1
```

**Update a task**:
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Task",
    "description": "Updated description",
    "taskStatus": "COMPLETED"
  }'
```

**Delete a task**:
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

**Get tasks by status**:
```bash
curl http://localhost:8080/api/tasks/status?status=PENDING
```

## Development Notes

- The application uses **Lombok** to reduce boilerplate code (getters, setters, builders, etc.)
- Database tables are automatically created on startup (`ddl-auto: create`)
- SQL queries are logged to the console for debugging (`show-sql: true`)
- The application follows a layered architecture:
  - **Controller Layer**: Handles HTTP requests/responses
  - **Service Layer**: Contains business logic
  - **Repository Layer**: Data access operations
  - **Mapper Layer**: Converts between entities and DTOs

## Future Enhancements

Potential improvements for this project:

- [ ] Add user authentication and authorization
- [ ] Add pagination for task lists
- [ ] Add task priority levels
- [ ] Add due dates for tasks
- [ ] Add task categories/tags
- [ ] Add search functionality
- [ ] Add unit and integration tests
- [ ] Add API documentation with Swagger/OpenAPI
- [ ] Add Docker support
- [ ] Add CI/CD pipeline

## License

This project is a demo project for Spring Boot.

## Contributing

This is a demo project. Contributions and suggestions are welcome!

## Contact

For questions or issues, please open an issue in the repository.

