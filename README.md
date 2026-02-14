# Employee Management System (CRUD)

## 📌 Project Overview
This is a backend Employee Management System built using Spring Boot that performs CRUD (Create, Read, Update, Delete) operations on employee data. The application exposes REST APIs and uses PostgreSQL as the database.

---

## 🚀 Features
- Add new employee
- View all employees
- Get employee by ID
- Update employee details
- Delete employee
- RESTful API design
- Layered architecture (Controller → Service → Repository)

---

## 🛠 Tech Stack
- Java
- Spring Boot
- Maven
- PostgreSQL
- Spring Data JPA / Hibernate
- Postman (API testing)

---

## 🧱 Project Architecture
- Controller Layer — Handles HTTP requests and responses
- Service Layer — Contains business logic
- Repository Layer — Interacts with database
- Entity Layer — Maps Java objects to database tables

---

## ⚙️ Setup Instructions
1. Clone the repository:
   git clone https://github.com/srinith1411/backend-project

2. Open project in IDE (IntelliJ / Eclipse / VS Code)

3. Configure PostgreSQL in application.properties:

   spring.datasource.url=jdbc:postgresql://localhost:5432/your_db_name  
   spring.datasource.username=your_username  
   spring.datasource.password=your_password  
   spring.jpa.hibernate.ddl-auto=update  

4. Run the Spring Boot application

5. Test APIs using Postman

---

## 📡 Sample API Endpoints
- POST /employees — Create employee
- GET /employees — Get all employees
- GET /employees/{id} — Get employee by ID
- PUT /employees/{id} — Update employee
- DELETE /employees/{id} — Delete employee

---

## 🗄 Database
PostgreSQL is used to store employee records with fields like:
- id
- name
- email
- department
- salary

---

## 📚 Learning Outcomes
- Understanding Spring Boot project structure
- Working with REST APIs
- Database integration with PostgreSQL
- Dependency Injection and layered design
- CRUD operations implementation

---

## 👨‍💻 Author
Ailla Srinith

---

## 🔗 Repository Link
https://github.com/srinith1411/backend-project
