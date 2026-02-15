# 🔐 Full Stack Role-Based Authentication System

## 📌 Description
A secure full-stack authentication system built using Spring Boot, Spring Security, JWT, and MySQL.

This project implements stateless authentication using JWT and role-based authorization for USER and ADMIN roles.

---

## 🚀 Features
- User Login with AuthenticationManager
- JWT Token Generation
- Role-Based Authorization (USER / ADMIN)
- BCrypt Password Encryption
- Custom JwtAuthenticationFilter
- MySQL Database Integration
- Simple Frontend (HTML, JavaScript)
- API Testing using Postman

---

## 🏗️ Tech Stack
- Java
- Spring Boot
- Spring Security
- JWT (io.jsonwebtoken)
- MySQL
- Maven
- HTML, CSS, JavaScript

---

## 🔑 Authentication Flow
1. User logs in using username & password.
2. JWT token is generated containing username & role.
3. Token is sent in Authorization header.
4. JwtAuthenticationFilter validates the token.
5. Spring Security authorizes access based on role.

---

## ▶️ How To Run
1. Clone the repository
2. Configure MySQL in application.properties
3. Run Spring Boot application
4. Open: http://localhost:8080/login.html

---

## 📌 Author
Diksha Bhor
