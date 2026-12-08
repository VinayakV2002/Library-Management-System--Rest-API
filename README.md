# 📚 Library Management System (REST API)

A RESTful backend application for managing **books**, **members**, and **borrowing operations**, built with **Java** and **Spring Boot** using a layered architecture (Controller → Service → Repository).

---

## ✨ Features

- Complete **CRUD APIs** for books and members
- **Borrow and return workflows** with business rules:
  - Book availability checks
  - Prevention of duplicate borrowing
  - Restriction on deleting currently borrowed books
- **Search books by author**
- **Request validation**: required fields and valid email format
- **Graceful error handling** for invalid or non-existent resources
- **Swagger/OpenAPI** documentation for interactive API testing

---

## 🛠️ Tech Stack

| Category        | Technology                  |
|-----------------|-----------------------------|
| Language        | Java                        |
| Framework       | Spring Boot                 |
| Persistence     | Spring Data JPA, Hibernate  |
| Database        | MySQL                       |
| API Docs        | Swagger / OpenAPI           |
| Version Control | Git                         |

---

## 🏗️ Architecture

```
Client → Controller → Service → Repository → MySQL
```

- **Controller**: handles HTTP requests and responses
- **Service**: contains business logic and validation rules
- **Repository**: data access layer using Spring Data JPA

---

## 📁 Project Structure

```
src/main/java/com/example/library
├── controller      # REST controllers
├── service         # Business logic
├── repository      # JPA repositories
├── entity          # JPA entities (Book, Member, ...)
├── dto             # Request/response objects
└── exception       # Custom exceptions & global handler
```

---

## ⚙️ Getting Started

### Prerequisites

- Java 17 or later
- Maven 3.8+
- MySQL 8+
- Git

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/<your-repo-name>.git
cd <your-repo-name>
```

### 2. Create the database

```sql
CREATE DATABASE library_db;
```

### 3. Configure `application.properties`

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

### 4. Run the application

The app starts at `http://localhost:8080`.

---

## 📖 API Documentation

Once the application is running, open Swagger UI:

```
http://localhost:9090/swagger-ui/index.html
```

---

## 🔌 API Endpoints

> Adjust the paths below to match your controllers.

### Books

| Method | Endpoint                      | Description                |
|--------|-------------------------------|----------------------------|
| POST   | `/api/books`                  | Add a new book             |
| GET    | `/api/books`                  | Get all books              |
| GET    | `/api/books/{id}`             | Get a book by ID           |
| GET    | `/api/books/author/{author}`  | Search books by author     |
| PUT    | `/api/books/{id}`             | Update a book              |
| DELETE | `/api/books/{id}`             | Delete a book              |

### Members

| Method | Endpoint              | Description             |
|--------|-----------------------|-------------------------|
| POST   | `/api/members`        | Register a new member   |
| GET    | `/api/members`        | Get all members         |
| GET    | `/api/members/{id}`   | Get a member by ID      |
| PUT    | `/api/members/{id}`   | Update a member         |
| DELETE | `/api/members/{id}`   | Delete a member         |

### Borrowing

| Method | Endpoint                                          | Description   |
|--------|---------------------------------------------------|---------------|
| POST   | `/api/borrow/{memberId}/{bookId}`                 | Borrow a book |
| POST   | `/api/return/{memberId}/{bookId}`                 | Return a book |

---

## 📋 Business Rules

- A book can only be borrowed if it is **available**.
- A member **cannot borrow the same book twice** at the same time.
- A book that is **currently borrowed cannot be deleted**.
- Member email must be in a **valid format**, and required fields cannot be blank.
- Requests for non-existent resources return a **clear error response** (e.g., `404 Not Found`).

---

## 🧪 Sample Request

**Add a book**

```http
POST /api/books
Content-Type: application/json
```

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884"
}
```

**Sample error response**

```json
{
  "status": 404,
  "message": "Book not found with id: 99",
  "timestamp": "2026-12-05T10:30:00"
}
```

---

## 🚀 Future Improvements

- Authentication and role-based access (Admin / Member)
- Pagination and sorting
- Due dates and late fee calculation
- Docker support
- Unit and integration tests

---

## 📄 License & Usage

This project is a personal portfolio project. All rights reserved.
It is shared for viewing and reference only. Contributions and pull requests are not accepted.

---

## 👤 Author

**Your Name**
GitHub: VinayakV2002(https://github.com/VinayakV2002)
