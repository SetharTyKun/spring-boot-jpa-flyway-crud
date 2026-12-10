# Spring Boot CRUD API (Dogs and Cats)

A simple REST API built with Spring Boot that performs full CRUD (Create, Read, Update, Delete) operations on two resources: dogs and cats. Built as a learning project to practice the layered architecture of a Spring Boot application, database migrations with Flyway, and persistence with JPA and Hibernate.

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

- Full CRUD for dogs and for cats: list, get one, create, partially update (PATCH), delete
- Database schema and seed data managed by Flyway migrations
- Request validation with 400 responses
- 404 responses when a dog or cat does not exist
- Layered structure: controller, service, repository, model, DTO

## Project Structure

```
src/main/java/edu/itc/simplecrud/
├── controllers/    REST endpoints (DogController, CatController)
├── services/       Business logic (DogService, CatService)
├── repositories/   Database access (DogRepository, CatRepository, extend JpaRepository)
├── models/         JPA entities (Dog, Cat)
├── dtos/           Request objects (CreateDogRequest, UpdateDogRequest,
│                   CreateCatRequest, UpdateCatRequest)
└── SimpleCRUDSpringBootApplication.java

src/main/resources/
├── db/migration/   Flyway migrations (V1 to V4)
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

If the script is not executable on macOS or Linux, run `chmod +x mvnw` once first.

The API starts on http://localhost:8080.

Flyway creates the `dog` and `cat` tables and inserts sample data on every startup. Because the database is in memory, data resets when the application stops.

## API Endpoints

### Dogs

Base URL: `/api/dogs`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dogs` | List all dogs |
| GET | `/api/dogs/{id}` | Get one dog by id |
| POST | `/api/dogs` | Create a dog |
| PATCH | `/api/dogs/{id}` | Update only the fields you send |
| DELETE | `/api/dogs/{id}` | Delete a dog |

Create (`POST`), both fields required:

```json
{ "name": "Bella", "age": 3 }
```

Update (`PATCH`), every field is optional:

```json
{ "age": 5 }
```

Validation rules: `name` must not be blank and at most 100 characters; `age` must be between 0 and 30.

### Cats

Base URL: `/api/cats`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/cats` | List all cats |
| GET | `/api/cats/{id}` | Get one cat by id |
| POST | `/api/cats` | Create a cat |
| PATCH | `/api/cats/{id}` | Update the cat's name |
| DELETE | `/api/cats/{id}` | Delete a cat |

A cat has only an `id` and a `name`.

Create (`POST`), `name` required:

```json
{ "name": "Mochi" }
```

Update (`PATCH`):

```json
{ "name": "Juju Jr" }
```

Validation rules: `name` must not be blank, and on update it must be between 1 and 100 characters.

### Example requests (curl)

```bash
# List all dogs
curl http://localhost:8080/api/dogs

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

# List all cats
curl http://localhost:8080/api/cats

# Get one cat
curl http://localhost:8080/api/cats/1

# Create a cat
curl -X POST http://localhost:8080/api/cats \
  -H "Content-Type: application/json" \
  -d '{"name":"Mochi"}'

# Update a cat
curl -X PATCH http://localhost:8080/api/cats/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Juju Jr"}'

# Delete a cat
curl -X DELETE http://localhost:8080/api/cats/2
```

On Windows cmd, escape the inner quotes of the JSON body, for example `-d "{\"name\":\"Bella\",\"age\":3}"`.

### Example responses

Creating a dog:

```json
{
  "result": { "id": 4, "name": "Bella", "age": 3 },
  "message": "Created successfully"
}
```

Creating a cat:

```json
{ "id": 4, "name": "Mochi" }
```

| Situation | Status |
|-----------|--------|
| Resource created | 201 |
| Success | 200 |
| Invalid input (blank name, negative age, and so on) | 400 |
| Dog or cat not found | 404 |

## Database Migrations

Migrations live in `src/main/resources/db/migration` and run automatically at startup, in version order:

- `V1__create_dog_table.sql` creates the `dog` table
- `V2__insert_dogs.sql` inserts sample dogs
- `V3__create_cat_table.sql` creates the `cat` table
- `V4__insert_cats.sql` inserts sample cats

Hibernate is set to `ddl-auto=validate`, so Flyway owns the schema and Hibernate only checks that the entities match it. Schema and seed data are kept in separate migration files, and an applied migration is never edited. A change is added as a new versioned file.

## What I Learned

- How a request flows through controller, service, and repository
- Writing Flyway migrations and keeping the schema separate from Hibernate
- Mapping a class to a table with JPA annotations
- Using DTOs and Bean Validation to keep bad input out of the database
- Returning proper HTTP status codes
- Repeating the same layered pattern to add a second resource (cats) with its own migration
