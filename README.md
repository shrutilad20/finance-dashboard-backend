#  Finance Dashboard Backend

A **Spring Boot-based backend application** for managing financial records with **secure role-based access control** and **dashboard analytics**.

---

# 📌 Project Overview

This project allows users to:

* Manage financial records (Income & Expense)
* Filter records based on type, category, and date
* View dashboard insights like total income, expenses, and balance
* Access APIs securely using role-based authentication

---

#  Tech Stack

* **Backend:** Spring Boot 3
* **Database:** H2 (In-Memory)
* **ORM:** Spring Data JPA 
* **Security:** Spring Security (Basic Auth)
* **Validation:** Jakarta Bean Validation
* **Build Tool:** Maven

---

#  Project Structure

```
com.shruti.finance
│
├── controller        # REST Controllers
├── service           # Business Logic
├── repository        # JPA Repositories
├── entity            # Database Entities
├── security          # Security Config & Auth
├── exception         # Global Exception Handling
├── dto               
```

---

# Database Design

## User Table

* id
* name
* email (unique)
* password
* role (ADMIN, ANALYST, VIEWER)
* active

## Financial Record Table

* id
* amount
* type (INCOME, EXPENSE)
* category
* date
* description

---

#  Role-Based Access Control

| Role    | Permissions           |
| ------- | --------------------- |
| ADMIN   | Full CRUD + Dashboard |
| ANALYST | Read + Dashboard      |
| VIEWER  | Read only             |

---

#  Authentication

* Basic Authentication is used
* Credentials are validated via database
* Passwords are stored in encoded format (BCrypt)

---

#  API Endpoints

##  User APIs

| Method | Endpoint    | Access |
| ------ | ----------- | ------ |
| POST   | /users      | Public |
| GET    | /users      | ADMIN  |
| PUT    | /users/{id} | ADMIN  |
| DELETE | /users/{id} | ADMIN  |

---

##  Financial Record APIs

| Method | Endpoint                | Access |
| ------ | ----------------------- | ------ |
| POST   | /records                | ADMIN  |
| GET    | /records                | ALL    |
| PUT    | /records/{id}           | ADMIN  |
| DELETE | /records/{id}           | ADMIN  |
| GET    | /records/type/{type}    | ALL    |
| GET    | /records/category/{cat} | ALL    |
| GET    | /records/date           | ALL    |

---

## Dashboard API 

| Method | Endpoint           | Access         |
| ------ | ------------------ | -------------- |
| GET    | /dashboard/summary | ADMIN, ANALYST |

### Sample Response:

```json
{
  "totalIncome": 5000,
  "totalExpense": 2000,
  "netBalance": 3000
}
```

---

#  Testing (Postman)

### 1. Create User (No Auth)

```
POST /users
```

### 2. Login (Basic Auth)

```
Username: admin@gmail.com
Password: 1234
```

### 3. Access APIs with Auth

* /records
* /dashboard/summary

---

#  Validation & Error Handling

* Input validation using `@Valid`
* Global error handling using `@RestControllerAdvice`
* Proper HTTP status codes returned

---

#  How to Run

### 1. Clone Repository

```
git clone <https://github.com/shrutilad20/finance-dashboard-backend.git>
```

### 2. Navigate to Project

```
cd finance-dashboard-backend
```

### 3. Run Application

```
mvn spring-boot:run
```

### 4. Access APIs

```
http://localhost:8080
```

---

# 📊 Features

✔ CRUD Operations
✔ Filtering APIs
✔ Dashboard Analytics
✔ Role-Based Security
✔ Validation & Exception Handling
✔ H2 Database Integration

---

# 🧠 Key Learnings

* Implemented **secure REST APIs**
* Applied **role-based authorization using Spring Security**
* Built **dashboard-level business logic beyond CRUD**
* Handled **validation and global exceptions**

---

#  Conclusion

This project demonstrates a **production-level backend system** with security, structured architecture, and real-world business logic suitable for financial applications.

---

# 👩‍💻 Author

**Shruti Lad**
