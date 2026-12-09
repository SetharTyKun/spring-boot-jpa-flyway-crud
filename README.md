# Spring Boot Dog CRUD API

A simple REST API built with Spring Boot that performs full CRUD (Create, Read, Update, Delete) operations on dogs. Built as a learning project to practice the layered architecture of a Spring Boot application, database migrations with Flyway, and persistence with JPA and Hibernate.

## Tech Stack

- Java 21
- Spring Boot 4.2
- Spring Web (REST controllers)
- Spring Data JPA with Hibernate
- Flyway (database migrations)
- H2 (in-memory database)
- Bean Validation
- Lombok
- Maven

## Features

- Full CRUD for dogs: list, get one, create, partially update (PATCH), delete
- Database schema and seed data managed by Flyway migrations
- Request validation with clear 400 responses
- 404 responses when a dog does not exist
- Layered structure: controller, service, repository, model, DTO

## Project Structure

```
src/main/java/edu/itc/simplecrud/
├── controllers/    REST endpoints (DogController)
├── services/       Business logic (DogService)
├── repositories/   Database access (DogRepository, extends JpaRepository)
├── models/         JPA entities (Dog)
├── dtos/           Request objects (CreateDogRequest, UpdateDogRequest)
└── SimpleCRUDSpringBootApplication.java

src/main/resources/
├── db/migration/   Flyway migrations (V1 create table, V2 seed data)
└── application.properties
```

## Getting Started

### Prerequisites

- JDK 21 or newer (check with `java -version`)

No database installation is needed. The app uses an in-memory H2 database that starts with the application.

### Run

Windows:

```bash
mvnw spring-boot:run
```

macOS / Linux / Git Bash:

```bash
./mvnw spring-boot:run
```

The API starts on http://localhost:8080.

Flyway creates the `dog` table and inserts three sample dogs on every startup. Because the database is in memory, data resets when the application stops.

## API Endpoints

Base URL: `/api/dogs`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dogs` | List all dogs |
| GET | `/api/dogs/{id}` | Get one dog by id |
| POST | `/api/dogs` | Create a dog |
| PATCH | `/api/dogs/{id}` | Update only the fields you send |
| DELETE | `/api/dogs/{id}` | Delete a dog |

### Request bodies

Create (`POST`), both fields required:

```json
{ "name": "Bella", "age": 3 }
```

Update (`PATCH`), every field is optional:

```json
{ "age": 5 }
```

Validation rules: `name` must not be blank and at most 100 characters; `age` must be between 0 and 30.

### Example requests (curl)

```bash
# List all dogs
curl http://localhost:8080/api/dogs

# Get one dog
curl http://localhost:8080/api/dogs/1

# Create a dog
curl -X POST http://localhost:8080/api/dogs \
  -H "Content-Type: application/json" \
  -d '{"name":"Bella","age":3}'

# Update a dog
curl -X PATCH http://localhost:8080/api/dogs/1 \
  -H "Content-Type: application/json" \
  -d '{"age":5}'

# Delete a dog
curl -X DELETE http://localhost:8080/api/dogs/2
```

On Windows cmd, escape the inner quotes of the JSON body, for example `-d "{\"name\":\"Bella\",\"age\":3}"`.

### Example responses

```json
{
  "result": { "id": 4, "name": "Bella", "age": 3 },
  "message": "Created successfully"
}
```

| Situation | Status |
|-----------|--------|
| Dog created | 201 |
| Success | 200 |
| Invalid input (blank name, negative age, and so on) | 400 |
| Dog not found | 404 |

## Database Migrations

Migrations live in `src/main/resources/db/migration` and run automatically at startup:

- `V1__create_dog_table.sql` creates the `dog` table
- `V2__insert_dogs.sql` inserts sample data

Hibernate is set to `ddl-auto=validate`, so Flyway owns the schema and Hibernate only checks that the entities match it.

## What I Learned

- How a request flows through controller, service, and repository
- Writing Flyway migrations and keeping the schema separate from Hibernate
- Mapping a class to a table with JPA annotations
- Using DTOs and Bean Validation to keep bad input out of the database
- Returning proper HTTP status codes
