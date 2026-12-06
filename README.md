# Expense Tracker

A REST API to track daily expenses, built with Java and Spring Boot.

## Features
- Add, view, update and delete expenses
- Filter expenses by category
- Get total spending for a month
- Input validation with clear error messages
## Screenshot
![App screenshot](c:\Users\Sadhana\OneDrive\Gambar\Screenshots\screenshot.png.png)

## Tech Stack
- Java 25
- Spring Boot 4.2.0
- Spring Data JPA (Hibernate)
- MySQL 8
- Maven

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/expenses` | List all expenses |
| POST | `/api/expenses` | Add an expense |
| PUT | `/api/expenses/{id}` | Update an expense |
| DELETE | `/api/expenses/{id}` | Delete an expense |
| GET | `/api/expenses/category/{category}` | Filter by category |
| GET | `/api/expenses/total?year=2026&month=12` | Monthly total |

### Example request body
```json
{
  "title": "Tea",
  "amount": 20,
  "category": "Food",
  "date": "2026-12-04"
}
```

## How to Run
1. Install JDK 25 and MySQL 8.
2. Create the database: `CREATE DATABASE expense_tracker;`
3. Set environment variables `DB_USERNAME` and `DB_PASSWORD`.
4. Run: `./mvnw spring-boot:run`
5. The API starts at `http://localhost:8080`.

## Project Structure
- `model`: Expense entity
- `repository`: database access (Spring Data JPA)
- `service`: business logic
- `controller`: REST endpoints
- `exception`: global error handling