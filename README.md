# Job Application System (Spring Boot)

Simple Job / Application REST API built with Spring Boot, Spring Data JPA and PostgreSQL.

## Features

- Manage `Job` entities (companyName, role, packageAmount, location)
- Submit `Application` for a job (studentId, applicationDate, status)
- Prevent duplicate applications (unique studentId + jobId)
- DTO + Service + Controller layers

## Entities

- Job: `id`, `companyName`, `role`, `packageAmount`, `location`
- Application: `id`, `studentId`, `applicationDate`, `status`, `job` (ManyToOne)

## Prerequisites

- Java 17
- Maven
- PostgreSQL (or run a local Docker container)
- (IDE) Lombok plugin enabled for your editor

## Quick setup (Postgres)

1. Create database and user (example):

```sql
-- in psql or pgAdmin
CREATE DATABASE employee_db;
CREATE USER employee_user WITH PASSWORD 'change_me';
GRANT ALL PRIVILEGES ON DATABASE employee_db TO employee_user;
```

2. Update `src/main/resources/application.properties` with your DB credentials:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_db
spring.datasource.username=employee_user
spring.datasource.password=change_me
spring.jpa.hibernate.ddl-auto=update
```

3. Build and run:

```powershell
mvn clean package
mvn spring-boot:run
```

The app runs on http://localhost:8080 by default.

## API Endpoints

- POST /jobs — create a job
  - JSON body:
    ```json
    {
      "companyName": "Acme",
      "role": "Developer",
      "packageAmount": 12.5,
      "location": "Remote"
    }
    ```

- GET /jobs — list jobs

- POST /applications/apply — apply to a job
  - Request format (task-compatible):
    ```json
    { "studentId": 1, "JobId": 2 }
    ```
  - Returns `409 Conflict` when the student already applied to the same job or job not found.

- GET /applications — list applications

### Example curl commands

```bash
# create a job
curl -s -X POST http://localhost:8080/jobs -H "Content-Type: application/json" -d '{"companyName":"Acme","role":"Dev","packageAmount":10.0,"location":"Remote"}'

# apply to job id 1
curl -s -X POST http://localhost:8080/applications/apply -H "Content-Type: application/json" -d '{"studentId":1,"JobId":1}'

# list applications
curl http://localhost:8080/applications
```

## Development notes

- Lombok is used for entities/DTOs — ensure your IDE has Lombok support enabled.
- The application uses `spring.jpa.hibernate.ddl-auto=update` for convenience. For production, use migrations (Flyway/Liquibase) and a safer strategy.
- Duplicate application prevention is enforced by both a unique DB constraint on `(student_id, job_id)` and a repository check.

## Tests

Run unit/integration tests with:

```bash
mvn test
```

## Optional: Run Postgres with Docker Compose

Create a `docker-compose.yml` with Postgres and run:

```bash
docker compose up -d
```

## Contributing

1. Fork
2. Create a feature branch
3. Open a PR

---
Happy coding!
