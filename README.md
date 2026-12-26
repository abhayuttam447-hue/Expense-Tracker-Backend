# Expense Tracker Backend

A RESTful backend for an expense-tracking application, built with **Java 21**, **Spring Boot**, **Spring Security**, **Spring Data JPA**, and **PostgreSQL**. The API supports user registration and login with JWT authentication, transaction management, transaction filtering, and a financial summary.

> This repository contains the backend only. A frontend can call the REST endpoints over HTTP.

## Features

- **User registration and login** using email and password.
- **Password hashing** with BCrypt before passwords are stored.
- **JWT authentication** using signed HS256 tokens; tokens currently expire after 10 minutes.
- **Stateless security**: transaction endpoints require a valid `Authorization: Bearer <token>` header.
- **Transaction CRUD**: create, list, retrieve, update, and delete transactions.
- **Transaction filters** by type, category, date range, and category plus type.
- **Financial summary** containing total income, total expenses, and balance.
- **PostgreSQL persistence** through Spring Data JPA / Hibernate.

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 21 | Programming language |
| Spring Boot 4.1.2 | Application framework |
| Spring Web MVC | REST API endpoints |
| Spring Security | Authentication and endpoint protection |
| JJWT 0.11.5 | JWT creation and validation |
| Spring Data JPA / Hibernate | Database persistence and ORM |
| PostgreSQL | Relational database |
| Maven | Build and dependency management |
| Lombok | Boilerplate reduction in DTOs and entities |

## Project Structure

```text
expense-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/expense/expense_tracker/
│   │   │   ├── Config/           # JWT filter, password and security configuration
│   │   │   ├── controller/       # Authentication and transaction REST controllers
│   │   │   ├── dto/              # Request and response objects
│   │   │   ├── entity/           # AppUser and Transaction JPA entities
│   │   │   ├── repository/       # Spring Data repositories
│   │   │   ├── service/          # Authentication, JWT and transaction logic
│   │   │   └── ExpenseTrackerApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/                     # Spring Boot context test
├── .mvn/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Prerequisites

Install the following before running the application:

- Java Development Kit (JDK) **21** or later.
- PostgreSQL.
- Git (optional, for cloning the repository).

Maven is included through the Maven Wrapper scripts (`./mvnw` on macOS/Linux and `mvnw.cmd` on Windows), so a separate Maven installation is not normally required.

## Setup and Run

### 1. Get the source code

Clone the repository or download and extract this project. Open the project directory containing `pom.xml` in IntelliJ IDEA or another Java IDE.

### 2. Create a PostgreSQL database

Create a database for the application. For example, using `psql`:

```sql
CREATE DATABASE expense_tracker;
```

### 3. Configure database credentials

The application reads its database connection values from environment variables in `src/main/resources/application.properties`:

| Variable | Description | Example |
| --- | --- | --- |
| `DB_URL` | JDBC URL of your PostgreSQL database | `jdbc:postgresql://localhost:5432/expense_tracker` |
| `DB_USERNAME` | PostgreSQL username | `postgres` |
| `DB_PASSWORD` | PostgreSQL password | Your local database password |
| `JWT_SECRET` | Base64-encoded signing secret used by JWT | Generate a private key; do not commit it |

Set these variables in your IDE's Run Configuration or in your shell. Example for macOS/Linux:

```bash
export DB_URL='jdbc:postgresql://localhost:5432/expense_tracker'
export DB_USERNAME='postgres'
export DB_PASSWORD='your_database_password'
```

### 4. Configure the JWT signing secret

`JwtService` Base64-decodes the configured secret and uses it to sign HS256 tokens. Use a cryptographically random secret with at least 256 bits of key material. For example, generate one with:

```bash
openssl rand -base64 32
```

**Configuration note:** the current `application.properties` line is `jwt.secret=${JWT_SECRET}=` (it appends a literal `=` to the environment variable). For the simplest configuration, change it to:

```properties
jwt.secret=${JWT_SECRET}
```

Then set `JWT_SECRET` to the complete Base64 output from the command above. Alternatively, leave the current properties line unchanged and provide the Base64 value without its trailing `=` padding, because the file adds that character. Keep the secret private and out of source control.

### 5. Run the application

macOS/Linux:

```bash
./mvnw spring-boot:run
```

Windows Command Prompt:

```bat
mvnw.cmd spring-boot:run
```

The server starts on **http://localhost:8080** by default.

To build and run the tests (configure the database and JWT environment variables first; the current `@SpringBootTest` test loads the application context):

```bash
./mvnw clean test
```

## API Reference

Base URL: `http://localhost:8080`

### Authentication endpoints

These endpoints are public and do not require a JWT.

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/auth/register` | Register a user |
| `POST` | `/api/auth/login` | Authenticate a user and receive a JWT |

**Register request**

```http
POST /api/auth/register
Content-Type: application/json
```

```json
{
  "name": "Alex",
  "email": "alex@example.com",
  "password": "ChooseAStrongPassword"
}
```

**Login request**

```http
POST /api/auth/login
Content-Type: application/json
```

```json
{
  "email": "alex@example.com",
  "password": "ChooseAStrongPassword"
}
```

A successful login returns an `AuthResponse` containing the user's ID, name, email, a message, and the JWT token. Copy the token and send it with protected requests.

### Transaction endpoints

All `/api/transactions/**` endpoints require a valid JWT. In Postman, select **Authorization → Bearer Token** and paste the token returned by the login endpoint. Alternatively, add this header manually:

```http
Authorization: Bearer <your-jwt-token>
```

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/transactions` | Create a transaction |
| `GET` | `/api/transactions` | Get all transactions |
| `GET` | `/api/transactions/{id}` | Get a transaction by ID |
| `PUT` | `/api/transactions/{id}` | Update a transaction |
| `DELETE` | `/api/transactions/{id}` | Delete a transaction |
| `GET` | `/api/transactions/summary` | Get income, expenses, and balance totals |
| `GET` | `/api/transactions/type/{type}` | Filter by transaction type (`INCOME` or `EXPENSE`) |
| `GET` | `/api/transactions/category/{category}` | Filter by category |
| `GET` | `/api/transactions/date-range?startDate=YYYY-MM-DD&endDate=YYYY-MM-DD` | Filter by date range |
| `GET` | `/api/transactions/filter?category={category}` | Filter by category and type (see note below) |

**Create transaction request**

```http
POST /api/transactions
Content-Type: application/json
Authorization: Bearer <your-jwt-token>
```

```json
{
  "title": "Groceries",
  "amount": 500.00,
  "type": "EXPENSE",
  "category": "Food",
  "transactionDate": "2026-11-14",
  "description": "Monthly grocery shopping"
}
```

**Update transaction request**

Use the same JSON structure with `PUT /api/transactions/{id}` to update an existing transaction.

**Date range example**

```http
GET /api/transactions/date-range?startDate=2026-11-01&endDate=2026-11-30
```

**Filter endpoint implementation note:** the current controller reads `category` from a query parameter and `type` from the GET request body. GET request bodies are not consistently supported by HTTP clients and intermediaries. For a more conventional API, change `type` to `@RequestParam String type` and call `/api/transactions/filter?category=Food&type=EXPENSE`.

## Configuration Notes

- `spring.jpa.hibernate.ddl-auto=update` allows Hibernate to update the schema based on the entities during development. Review migrations and schema management before production use.
- `spring.jpa.show-sql=true` prints SQL statements to the application logs.
- JWT tokens currently have a **10-minute** expiry configured in `JwtService`.
- The transaction controller currently allows CORS requests from `http://localhost:5173`.

## Important Security and Development Notes

This README documents the implementation in the supplied source code. Before deploying the application publicly, review these areas:

1. **Registration response:** the current register endpoint returns the `AppUser` entity. Because that entity contains a password field, the JSON response can expose the stored BCrypt hash. Return a dedicated response DTO that excludes the password.
2. **Transaction ownership:** the current `Transaction` entity does not contain a relationship to `AppUser`, and transaction queries are not scoped to the authenticated user. Authentication is required, but this code does not yet provide per-user transaction isolation.
3. **Error handling and validation:** add centralized exception handling and request validation for consistent client-facing error responses.
4. **Secrets:** never commit database passwords, JWT secrets, or real bearer tokens. Use environment variables or a secrets manager.

## License

No license file was present in the supplied project archive. Add a `LICENSE` file before distributing the project under an open-source license.
