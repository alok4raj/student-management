# SMS API Documentation for Postman

This guide provides detailed specifications for testing the Student Management System (SMS) API using Postman.

## Getting Started

1.  **Import Collection**: Import the `postman_collection.json` file into Postman.
2.  **Environment**: The collection uses a local environment. Ensure your server is running at `http://localhost:8080`.
3.  **Authentication**: Most endpoints require a Bearer Token.
    *   The **Login** request includes a test script that automatically saves the received token to a collection variable named `token`.
    *   Subsequent requests use this variable automatically in the Authorization header (`Bearer {{token}}`).

---

## 1. Authentication

### Register User
Creates a new user account.

*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/auth/register`
*   **Auth**: None
*   **Body** (JSON):
    ```json
    {
        "username": "admin",
        "email": "admin@example.com",
        "password": "password123",
        "role": ["admin", "user"]
    }
    ```
    *   `role`: Optional. Defaults to `["user"]`. Available values: `admin`, `user`.
*   **Success Response** (200 OK):
    ```json
    {
        "message": "User registered successfully!"
    }
    ```

### Login
Authenticates a user and returns a JWT token.

*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/auth/login`
*   **Auth**: None
*   **Body** (JSON):
    ```json
    {
        "username": "admin",
        "password": "password123"
    }
    ```
*   **Success Response** (200 OK):
    ```json
    {
        "token": "eyJhbGciOiJIUzI1NiJ9...",
        "type": "Bearer",
        "id": 1,
        "username": "admin",
        "roles": ["ROLE_ADMIN", "ROLE_USER"]
    }
    ```
*   **Note**: This request writes the `token` to the Postman collection variables.

---

### Register Student
Allows students to self-register with all their information.

*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/auth/register-student`
*   **Auth**: None
*   **Body** (JSON):
    ```json
    {
        "name": "Jane Smith",
        "email": "jane@example.com",
        "phoneNumber": "9876543210",
        "course": "Computer Science",
        "year": 2,
        "username": "jane_student",
        "password": "password123"
    }
    ```
    *   All fields required: `name`, `email`, `username`, `password`
    *   Optional: `phoneNumber`, `course`, `year`
    *   Automatically assigns `ROLE_USER` (can view students, cannot update/delete)
*   **Success Response** (200 OK):
    ```json
    {
        "message": "Student registered successfully! You can now login with your username and password."
    }
    ```


---

## 2. Student Management
**Requirement**: All requests below require the `Authorization` header set to `Bearer {{token}}`.

### Get All Students
Retrieve a paginated list of students.

*   **Method**: `GET`
*   **URL**: `http://localhost:8080/api/students`
*   **Query Parameters**:
    *   `page`: Page number (default `0`).
    *   `size`: Items per page (default `10`).
    *   `search`: (Optional) Search by name or course.
    *   `sortBy`: Field to sort by (default `studentId`).
    *   `sortDir`: `asc` or `desc` (default `asc`).
*   **Example URL**: `http://localhost:8080/api/students?page=0&size=5&search=John`
*   **Success Response** (200 OK):
    ```json
    {
        "content": [
            {
                "studentId": 1,
                "name": "John Doe",
                "email": "john@example.com",
                "phoneNumber": "1234567890",
                "course": "Computer Science",
                "year": 2
            }
        ],
        "pageable": { ... },
        "totalPages": 1,
        "totalElements": 1,
        ...
    }
    ```

### Get Student by ID
Retrieve details of a specific student.

*   **Method**: `GET`
*   **URL**: `http://localhost:8080/api/students/{id}`
*   **Success Response** (200 OK):
    ```json
    {
        "studentId": 1,
        "name": "John Doe",
        "email": "john@example.com",
        ...
    }
    ```
*   **Error Response** (404 Not Found): Empty body or error status.

### Create Student
Add a new student record (Admin Only).

*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/students`
*   **Body** (JSON):
    ```json
    {
        "name": "Jane Smith",
        "email": "jane@example.com",
        "phoneNumber": "9876543210",
        "course": "Information Technology",
        "year": 1
    }
    ```
*   **Success Response** (200 OK): Returns the created student object with `studentId`.

### Update Student
Modify an existing student record (Admin Only).

*   **Method**: `PUT`
*   **URL**: `http://localhost:8080/api/students/{id}`
*   **Body** (JSON):
    ```json
    {
        "name": "Jane Doe",
        "email": "jane.doe@example.com",
        "phoneNumber": "9876543210",
        "course": "Information Technology",
        "year": 2
    }
    ```

### Delete Student
Remove a student record (Admin Only).

*   **Method**: `DELETE`
*   **URL**: `http://localhost:8080/api/students/{id}`
*   **Success Response** (200 OK): Empty body.
