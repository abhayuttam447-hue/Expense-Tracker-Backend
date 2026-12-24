# Expense Tracker Backend

A Spring Boot REST API to manage income, expenses, and financial transactions.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | Database Access |
| PostgreSQL | Database |
| Spring Security + JWT | Authentication |
| Maven | Build Tool |
| Lombok | Boilerplate Reduction |

## ✨ Features

- User Registration and Login
- JWT Authentication
- Transaction CRUD Operations
- Income and Expense Tracking
- Financial Summary
- Category, Type and Date Filters

## 🔗 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register |
| POST | `/api/auth/login` | Login |
| POST | `/api/transactions` | Add Transaction |
| GET | `/api/transactions` | Get All |
| GET | `/api/transactions/{id}` | Get by ID |
| PUT | `/api/transactions/{id}` | Update |
| DELETE | `/api/transactions/{id}` | Delete |
| GET | `/api/transactions/summary` | Financial Summary |
| GET | `/api/transactions/type/{type}` | Filter by Type |
| GET | `/api/transactions/category/{category}` | Filter by Category |
| GET | `/api/transactions/date-range` | Filter by Date |

## 🚀 Run Locally

**Requirements**

- Java 21
- PostgreSQL
- Maven Wrapper

Configure PostgreSQL in `application.properties`, then run

```bash
./mvnw spring-boot:run
```

**Base URL**

```text
http://localhost:8080
```

## 📂 Project Structure

```text
src/
├── main/java/
│   ├── Config/
│   ├── controller/
│   ├── dto/
│   ├── entity/
│   ├── repository/
│   └── service/
├── main/resources/
└── test/
```

## 👨‍💻 Author

Abhay

⭐ Star this repository if you find it useful!
