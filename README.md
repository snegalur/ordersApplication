![Learning Project](https://img.shields.io/badge/status-learning--project-orange)

```text

${AnsiColor.BLUE}
   ___          _           __  __                                                   _   
  / _ \ _ __ __| | ___ _ __|  \/  | __ _ _ __   __ _  __ _  ___ _ __ ___   ___ _ __ | |_ 
 | | | | '__/ _` |/ _ \ '__| |\/| |/ _` | '_ \ / _` |/ _` |/ _ \ '_ ` _ \ / _ \ '_ \| __|
 | |_| | | | (_| |  __/ |  | |  | | (_| | | | | (_| | (_| |  __/ | | | | |  __/ | | | |_ 
  \___/|_|  \__,_|\___|_|  |_|  |_|\__,_|_| |_|\__,_|\__, |\___|_| |_| |_|\___|_| |_|\__|
                                                     |___/                               
${AnsiStyle.NORMAL}

 :: Application: ${spring.application.name} :: 
 :: Version: ${spring.application.version} :: 
 :: Profile: ${spring.profiles.active:-default} ::

```

# 📦 Order Management API

A **Spring Boot REST API** for managing users, authentication, and orders with **JWT-based security** and **role-based access control**.

---

## 🚀 Features

* 🔐 JWT Authentication & Authorization
* 👤 User & Credential Management
* 📦 Order Management
* 🛡 Role-based access control (USER / ADMIN)
* 🐳 Docker-ready
* 📄 Clean RESTful API design

---

## 🧱 Tech Stack

* Java 17+
* Spring Boot
* Spring Security (JWT)
* Spring Data JPA
* PostgreSQL / H2 (local)
* Gradle
* Docker

---

## 🔐 Authentication Flow

1. User signs up → account is created
2. User logs in → JWT token is generated
3. JWT token must be sent in the request header:

```
Authorization: Bearer <JWT_TOKEN>
```

4. Protected APIs validate the token and user role

---

## 📌 API Endpoints

### 🔑 Credential Management

| Endpoint              | Method | Access | Description                      |
| --------------------- | ------ | ------ | -------------------------------- |
| `/v1/api/auth/signup` | POST   | Public | Register a new user              |
| `/v1/api/auth/login`  | POST   | Public | Authenticate user & generate JWT |

---

### 📦 Order Management

| Endpoint              | Method | Access             | Status   | Description        |
| --------------------- | ------ | ------------------ | -------- | ------------------ |
| `/v1/api/orders/`     | POST   | Authenticated User | ✅ Active | Submit a new order |
| `/v1/api/orders/`     | GET    | Authenticated User | 🚧 WIP   | Get all orders     |
| `/v1/api/orders/{id}` | GET    | Authenticated User | 🚧 WIP   | Get order by ID    |

---

### 👤 User Management

| Endpoint             | Method | Access          | Description    |
| -------------------- | ------ | --------------- | -------------- |
| `/v1/api/users/{id}` | GET    | Authorized User | Get user by ID |
| `/v1/api/users/`     | GET    | ADMIN only      | Get all users  |

---

## 🛡 Roles & Authorization

| Role  | Permissions                     |
| ----- | ------------------------------- |
| USER  | Place orders, view own data     |
| ADMIN | View all users, elevated access |

---

## 📥 Sample Requests

### 🔐 Login

```http
POST /v1/api/auth/login
Content-Type: application/json

{
  "username": "john.doe",
  "password": "password123"
}
```

---

### 📦 Create Order (Authorized)

```http
POST /v1/api/orders/
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json

{
  "productName": "Laptop",
  "quantity": 1,
  "price": 1200
}
```

---

## ⚙️ Configuration

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/orders
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
```

Secrets should be provided using:

* Environment variables
* Docker secrets
* Vault (production)

---

## 🐳 Running with Docker (Optional)

```bash
docker-compose up -d
```

---

## 🚧 Work in Progress

* Order listing APIs
* Pagination & filtering
* Audit logging

---

## 📄 License

MIT License

---

## 🤝 Contributions

Pull requests are welcome.
For major changes, please open an issue first to discuss what you would like to change.

---

## ⚠️ Disclaimer

This project is a personal learning and experimentation project.

The code may contain bugs, incomplete implementations, or non-production patterns

Security, performance, and best practices may not be fully implemented or validated

The project is not intended for production use

If you choose to reference or reuse this code, you do so at your own risk. The author is not responsible for any issues, damages, or losses arising from its use.

This repository is shared for educational purposes only.