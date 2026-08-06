
## API Endpoints

Base URL:
`http://localhost:8080/api/tasks`

| Method | Endpoint | Description | Status |
|---|---|---|---|
| POST | `/api/tasks` | Create a new task | 201 Created |
| GET | `/api/tasks` | Get all tasks | 200 OK |
| GET | `/api/tasks/{id}` | Get task by ID | 200 OK / 404 Not Found |
| PUT | `/api/tasks/{id}` | Update a task | 200 OK / 404 Not Found |
| DELETE | `/api/tasks/{id}` | Delete a task | 204 No Content / 404 Not Found |

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Features
- Create, read, update and delete tasks
- MySQL database integration
- Input validation
- Error handling
- Proper HTTP status codes
- RESTful API design
