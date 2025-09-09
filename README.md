# 🎓 Student Management REST API

This project is a **Student Management System REST API** built with **Spring Boot**.  
It performs **CRUD operations (Create, Read, Update, Delete)** on student data, stores data in **MySQL Database**, and uses **Swagger UI** for testing and documentation.

---

## 🚀 Features
- Add new student details (Create)
- View student details (Read)
- Update existing student details (Update)
- Delete student records (Delete)
- API documentation and testing using **Swagger UI**

---

## 🛠️ Tech Stack
- **Java** (Backend Language)
- **Spring Boot** (Framework)
- **Spring Data JPA** (Database Interaction)
- **MySQL** (Database)
- **Swagger UI / OpenAPI** (API Testing & Documentation)

---

## 📂 Project Structure
```bash
student-management-api
│── src
│   ├── main
│   │   ├── java/com/example/student
│   │   │   ├── controller   # REST Controllers (API endpoints)
│   │   │   ├── entity       # JPA Entities (Student model)
│   │   │   ├── repository   # Database Repositories (DAO Layer)
│   │   │   └── service      # Business Logic
│   │   └── resources
│   │       ├── application.properties  # Database Configuration
│   └── test   # Unit and Integration Tests
│
└── pom.xml  # Maven dependencies
