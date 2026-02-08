# ApproveX – Employee Leave Management System

ApproveX is an enterprise-grade backend system built using **Spring Boot** to manage employee leave requests with **role-based approval workflow**.

---

## 🚀 Features

- Role-based users: **ADMIN, MANAGER, EMPLOYEE**
- Employee → applies for leave
- Manager → approves/rejects leave of assigned employees
- Admin → system-level control
- Leave balance validation & refund on cancellation
- Secure, transactional workflow
- Clean layered architecture (Controller, Service, Repository)

---

## 🛠 Tech Stack

- Java 21
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Hibernate
- Maven
- Lombok

---

## 📐 System Design

### User Hierarchy

- Admin has no manager
- Manager reports to Admin
- Employee reports to one Manager only

---

## 🔗 API Endpoints

### User APIs
- `POST /api/users/create`
- `GET /api/users`
- `GET /api/users/{id}`
- `PUT /api/users/update/{id}`

### Leave APIs
- `POST /api/leaves/apply/{userId}`
- `PUT /api/leaves/approve/{leaveId}/{managerId}`
- `PUT /api/leaves/reject/{leaveId}/{managerId}`
- `PUT /api/leaves/cancel/{leaveId}/{userId}`
- `GET /api/leaves/pending`
- `GET /api/leaves/user/{userId}`

---

## 🗄 Database Setup

1. Create PostgreSQL DB:
```sql
CREATE DATABASE leave_engine;
```
----

## 👩‍💻 Author

Sweta Rajak

Backend Developer | Java | Spring Boot

