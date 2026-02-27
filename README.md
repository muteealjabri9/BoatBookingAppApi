## Boat Booking API

Boat Booking API is a Spring Boot RESTful service that manages user accounts for a boat booking platform.  
It provides endpoints for user registration and login, with MySQL-backed persistence and basic Spring Security configuration.

### Features

- **User registration**: Create new user accounts with persistence in a MySQL database.
- **User login**: Authenticate an existing user based on email and password.
- **Standard response wrapper**: All main endpoints return a consistent `BaseResponse<T>` payload.
- **Exception handling**: Centralized error handling with custom exceptions for common failure cases (e.g. user not found, email already registered).
- **Password encryption & security config**: Password encryption configuration and Spring Security setup to protect endpoints.

### Tech Stack

- **Language**: Java 17
- **Framework**: Spring Boot 4.0.3
- **Persistence**: Spring Data JPA
- **Database**: MySQL
- **Build tool**: Maven

---

## Project Structure (High Level)

- `src/main/java/com/muteealjabri/boatbookingapi`
  - `BoatbookingapiApplication` – Spring Boot main application class.
  - `config`
    - `security/ApplicationSecurity` – Spring Security configuration.
    - `PasswordEncryptionConfiguration` – password encoding/encryption configuration.
  - `rest`
    - `UsersApiController` – REST controller exposing user endpoints under `/api/users`.
  - `entity`
    - `UserModel` – JPA entity representing a user.
  - `repository`
    - `UserRepository` – Spring Data JPA repository for `UserModel`.
  - `dao`
    - `UserDao`, `UserDaoImpl` – data access abstraction over the repository layer.
  - `services`
    - `UserServices`, `UserServicesImpl` – business logic for registration and login.
  - `requests`
    - `LoginRequestBody` – DTO used for login requests.
  - `response`
    - `BaseResponse` – generic wrapper for API responses.
  - `exceptions`
    - `GlobalExceptionAdviser`, `UserNotFoundException`, `EmailAlreadyRegistered` – centralized exception handling and custom exceptions.

- `src/main/resources`
  - `application.properties` – application and database configuration.

- `sql`
  - `create_role_table.sql`, `insert_roles.sql`, `insert_users.sql` – sample SQL scripts for roles and users.

- `db.sql`
  - Additional SQL definitions for the database (e.g. schema or seed data).

---

## Prerequisites

- **Java 17** or higher installed.
- **Maven 3.8+** installed and available on your `PATH`.
- **MySQL** server running locally (or accessible remotely).

---

## Configuration

Application configuration is defined in `src/main/resources/application.properties`.

Key properties:

- **Application name**
  - `spring.application.name=boatbookingapi`

- **Database connection**
  - `spring.datasource.url=jdbc:mysql://localhost:3306/boatbooking`
  - `spring.datasource.username=springstudent`
  - `spring.datasource.password=springstudent`

- **In-memory security user (for basic auth / testing)**
  - `spring.security.user.name=mutee`
  - `spring.security.user.password=12345`

Update these values to match your local or production environment (especially database URL, username, and password).

---

## Database Setup

1. **Create database**
   - Create a MySQL database named `boatbooking` (or adjust the URL in `application.properties`).

2. **Run schema and seed scripts (optional)**
   - Use the SQL scripts in the `sql` directory:
     - `create_role_table.sql`
     - `insert_roles.sql`
     - `insert_users.sql`
   - Optionally use `db.sql` if it contains a consolidated schema definition.

3. **Ensure credentials match**
   - Make sure the user defined in `spring.datasource.username` / `spring.datasource.password` has access to the `boatbooking` database.

---

## Building the Project

From the project root:

```bash
mvn clean install
```

This will:

- Download all dependencies.
- Compile the source code.
- Run tests.
- Package the app as a Spring Boot executable JAR.

---

## Running the Application

After a successful build, run the application using:

```bash
mvn spring-boot:run
```

Alternatively, run the generated JAR (path may vary based on your setup):

```bash
java -jar target/boatbookingapi-0.0.1-SNAPSHOT.jar
```

By default, the application runs on `http://localhost:8080` (unless you override the `server.port` property).

---

## REST API

All user-related endpoints are exposed under the base path:  
`/api/users`

### 1. Register User

- **URL**: `/api/users/register`
- **Method**: `POST`
- **Request body**: `application/json` – `UserModel` fields (see `UserModel` entity)
- **Response**: `BaseResponse<UserModel>`

Example request body (fields may differ based on the actual entity definition):

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "password": "mySecretPassword"
}
```

Example successful response:

```json
{
  "message": "User registered successfully",
  "success": true,
  "data": {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com"
  }
}
```

### 2. Login User

- **URL**: `/api/users/login`
- **Method**: `GET` (note: the current implementation expects a request body even for GET)
- **Request body**: `application/json` – `LoginRequestBody`
  - Example:

```json
{
  "email": "john.doe@example.com",
  "password": "mySecretPassword"
}
```

- **Response**: `BaseResponse<UserModel>`

Example successful response:

```json
{
  "message": "User Login successfully",
  "success": true,
  "data": {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com"
  }
}
```

> **Note**: For a production-grade API, it is more conventional to use `POST /api/users/login` instead of `GET` with a body. The current implementation uses `@GetMapping("/login")` with a `@RequestBody`.

### 3. Test Endpoint

- **URL**: `/api/users/test`
- **Method**: `GET`
- **Request body**: `LoginRequestBody` (not required for the returned value)
- **Response**: plain text `"Test"`

This is primarily for connectivity or simple debugging checks.

---

## Error Handling

The application includes a global exception adviser and custom exceptions:

- **GlobalExceptionAdviser** – centralizes exception handling and maps exceptions to HTTP responses.
- **UserNotFoundException** – thrown when a user is not found for a given query (e.g. during login).
- **EmailAlreadyRegistered** – thrown when attempting to register with an email that already exists.

The exact response structure will still use `BaseResponse` to provide a consistent API contract (message, success flag, and optional data).

---

## Security

- Spring Security is configured via `ApplicationSecurity`.
- Credentials in `application.properties` (`spring.security.user.name` / `spring.security.user.password`) provide a default user for basic authentication and local testing.
- Password handling for users is configured in `PasswordEncryptionConfiguration` (for example, via a `PasswordEncoder` bean).

> **Important**: Do not use the default credentials (`mutee` / `12345`) in production; change them and externalize sensitive configuration using environment variables or a secrets manager.

---

## Testing

The project includes a basic test class:

- `BoatbookingapiApplicationTests` – Spring Boot test context bootstrap.

Run tests with:

```bash
mvn test
```

---

## Development Notes

- This project currently focuses on **user management** for a boat booking platform. Boat, trip, and booking entities/endpoints can be added later following the same patterns (entity → repository → DAO → service → controller).
- All responses are wrapped in `BaseResponse<T>` to provide:
  - A human-readable message.
  - A boolean `success` flag.
  - A typed `data` field when applicable.

---

## Further Reading

For framework and tool documentation, see:

- [Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/docs/4.0.3/reference/html/)
- [Spring Data JPA](https://docs.spring.io/spring-boot/4.0.3/reference/data/sql.html#data.sql.jpa-and-spring-data)
- [Spring Web MVC](https://docs.spring.io/spring-boot/4.0.3/reference/web/servlet.html)
- [Maven](https://maven.apache.org/guides/index.html)

