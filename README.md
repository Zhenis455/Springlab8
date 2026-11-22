# Spring Lab 8 — Students, Teachers and Courses REST API (2025)

Educational REST backend written in **Java 21**, **Spring Boot 3.5.7**, **Spring Data JPA**, **PostgreSQL**, **Lombok**, and **MapStruct**.

## Endpoints

| Resource | List | Find one | Create | Update | Delete |
| --- | --- | --- | --- | --- | --- |
| Students | `GET /api/students` | `GET /api/students/{id}` | `POST /api/students` | `PUT /api/students/{id}` | `DELETE /api/students/{id}` |
| Teachers | `GET /api/teachers` | `GET /api/teachers/{id}` | `POST /api/teachers` | `PUT /api/teachers/{id}` | `DELETE /api/teachers/{id}` |
| Courses | `GET /api/courses` | `GET /api/courses/{id}` | `POST /api/courses` | `PUT /api/courses/{id}` | `DELETE /api/courses/{id}` |

Controller → Service → Repository architecture, with DTO and mapper classes.

## Requirements

- Java Development Kit **21**
- Maven 3.9+ (or use included Maven wrapper)
- PostgreSQL server and a dedicated development database

## Local start

1. Clone: `git clone https://github.com/Zhenis455/Springlab8.git`.
2. Create a local PostgreSQL database and configure the `spring.datasource.*` properties in `src/main/resources/application.properties`. **Do not commit real passwords or secrets.**
3. Start:

   ```cmd
   mvnw.cmd spring-boot:run
   ```

   Or with installed Maven: `mvn spring-boot:run`.

4. Open `http://localhost:8080/api/students` **if configured for port 8080**; check `server.port` in `application.properties` for the project's selected port.

## Validate

```cmd
mvn -B -ntp verify
```

GitHub Actions workflow `.github/workflows/ci.yml` runs the same Maven check. Tests that require PostgreSQL need a configured database or isolated test profile.

## Security / quality

- Original educational code; not intended as a production API.
- No authentication or authorization is implemented in the visible controllers.
- Keep any database passwords out of public configuration and Git history.
- Runtime integration with PostgreSQL has not yet been verified for this archival review.

## Local database password

Before starting on Windows CMD, run `set DB_PASSWORD=YOUR_LOCAL_POSTGRES_PASSWORD` and, if needed, `set DB_USER=YOUR_LOCAL_USER`. The password is no longer stored in source code. Older commits may still contain the previous value; rotate it if it was real. GitHub CI uses an isolated PostgreSQL service and test-only credentials.
