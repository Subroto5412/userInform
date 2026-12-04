# informDemo — User Information CRUD API

A Java 21, Spring Boot 3.5.4, Spring Data JPA and PostgreSQL REST API.

## Requirements
- JDK 21
- Maven 3.6+ (or use Maven Wrapper if added)
- Docker Desktop / Docker Engine

## 1. Start PostgreSQL
```bash
docker compose up -d
```
Local development defaults:
- Database: `informdemo`
- Username: `informuser`
- Password: `informpass`
- Port: `5432`

These are demo-only credentials. Change them before any shared or production deployment.

## 2. Run the application
```bash
mvn spring-boot:run
```
Application: http://localhost:8080

## API endpoints

| Method | URL | Description |
|---|---|---|
| POST | `/api/users` | Create user |
| GET | `/api/users` | List users |
| GET | `/api/users/{id}` | Get user |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |
| GET | `/api/users/search?name=Rahim` | Search first or last name |

### Create user example
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "firstName":"Rahim",
    "lastName":"Ahmed",
    "email":"rahim@example.com",
    "phone":"01712345678",
    "age":28,
    "address":"Dhaka, Bangladesh"
  }'
```

### Read all users
```bash
curl http://localhost:8080/api/users
```

## Environment variables
- `DB_URL` (default `jdbc:postgresql://localhost:5432/informdemo`)
- `DB_USERNAME` (default `informuser`)
- `DB_PASSWORD` (default `informpass`)
- `SERVER_PORT` (default `8080`)

## Notes
- Request validation is enabled.
- Duplicate emails are rejected.
- Missing users return HTTP 404.
- Invalid request bodies return HTTP 400.
- `ddl-auto: update` is convenient for this demo. For production, use Flyway migrations and a managed secrets solution.
- Add authentication/authorization, pagination, integration tests and API documentation before production use.
