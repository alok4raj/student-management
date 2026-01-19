# Student Management System

## Setup

1.  **Database**: Ensure MySQL is running and create a database named `sms_db` (or it will be created automatically if you have permissions).
    -   Update `src/main/resources/application.properties` if your username/password differs from `root`/`alok`.
2.  **Build**: Run `mvn clean install`.
3.  **Run**: Run `mvn spring-boot:run` or run `SmsApplication.java` from your IDE.

## API Endpoints

### Authentication

**Login**
-   `POST /api/auth/login`
-   Request Body:
    ```json
    {
        "username": "admin",
        "password": "password"
    }
    ```

**Register**
-   `POST /api/auth/register`
-   Request Body:
    ```json
    {
        "username": "admin",
        "email": "admin@example.com",
        "password": "password",
        "role": ["admin"]
    }
    ```

### Students (Requires Bearer Token)

**Get All Students (with pagination & search)**
-   `GET /api/students?page=0&size=10&search=John`

**Create Student (Admin only)**
-   `POST /api/students`
-   Request Body:
    ```json
    {
        "name": "John Doe",
        "email": "john@example.com",
        "phoneNumber": "1234567890",
        "course": "Computer Science",
        "year": 2
    }
    ```

**Update Student (Admin only)**
-   `PUT /api/students/{id}`
-   Request Body:
    ```json
    {
        "name": "John Doe Updated",
        "email": "john.updated@example.com",
        "phoneNumber": "1234567890",
        "course": "Computer Science",
        "year": 3
    }
    ```

**Delete Student (Admin only)**
-   `DELETE /api/students/{id}`

## Postman Collection

Import `postman_collection.json` into Postman to test the APIs.
