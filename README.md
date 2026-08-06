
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


## Project Structure

src/main/java/com/raja/task_manager_api

├── controller
│   └── TaskController.java
├── entity
│   └── Task.java
├── exception
│   └── GlobalExceptionhandler.java
├── repository
│   └── TaskRepository.java
├── service
│   └── TaskService.java
└── TaskManagerApiApplication.java
API Endpoints

Base URL:

http://localhost:8080/api/tasks
Method	Endpoint	Description	Status
POST	/api/tasks	Create a new task	201 Created
GET	/api/tasks	Get all tasks	200 OK
GET	/api/tasks/{id}	Get task by ID	200 OK / 404 Not Found
PUT	/api/tasks/{id}	Update a task	200 OK / 404 Not Found
DELETE	/api/tasks/{id}	Delete a task	204 No Content / 404 Not Found
Create Task

POST /api/tasks

Request body:

{
  "title": "Learn Spring Boot",
  "description": "Complete Task Manager API",
  "status": "ongoing",
  "dueDate": "2026-08-27"
}

Response:

{
  "id": 1,
  "title": "Learn Spring Boot",
  "description": "Complete Task Manager API",
  "status": "ongoing",
  "dueDate": "2026-08-27"
}
Get All Tasks

GET /api/tasks

Returns all tasks stored in the database.

Get Task By ID

GET /api/tasks/{id}

Example:

/api/tasks/1

Returns 200 OK when the task exists and 404 Not Found when the task does not exist.

Update Task

PUT /api/tasks/{id}

Example:

/api/tasks/1

Request body:

{
  "title": "Learn Spring Boot Advanced",
  "description": "Complete REST API project",
  "status": "completed",
  "dueDate": "2026-08-30"
}

Returns 200 OK when the task is successfully updated.

Delete Task

DELETE /api/tasks/{id}

Example:

/api/tasks/1

Returns 204 No Content when the task is successfully deleted.

Validation

The API validates required fields such as title and due date.

Example invalid request:

{
  "title": "",
  "description": "",
  "status": "ongoing",
  "dueDate": null
}

Response:

{
  "title": "Title is required",
  "dueDate": "Due date is required"
}

Status:

400 Bad Request
Database Setup

This project uses MySQL.

Create the database:

CREATE DATABASE task_manager_db;

Configure the application using an environment variable for the database password:

spring.datasource.url=jdbc:mysql://localhost:3306/task_manager_db

spring.datasource.username=taskuser

spring.datasource.password=${DB_PASSWORD}

Set the environment variable on Windows:

setx DB_PASSWORD "your_password"

Do not commit database passwords or other secrets to GitHub.

Running the Application

Clone the repository:

git clone YOUR_GITHUB_REPOSITORY_URL

Open the project in Eclipse or another Java IDE.

Run:

TaskManagerApiApplication.java

The API will start at:

http://localhost:8080
HTTP Status Codes
Status Code	Meaning
200	Request successful
201	Resource created
204	Resource deleted successfully
400	Invalid request
404	Resource not found
Testing

All CRUD endpoints were tested using Postman.

Tested operations:
Create task
Get all tasks
Get task by ID
Update task
Delete task
Validation errors
Not-found errors

Author:
Raja Yarlagadda
