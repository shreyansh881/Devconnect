**Status: Lab assignment implementation in progress**

## DevConnect Spring Boot Lab 01

This project implements the Developer and Project APIs for the Spring Boot Lab 01 assignment.

## Group

Replace this line with the student's actual group:

- Group: 

## Prerequisites

- Java 17 or a compatible JDK
- Maven Wrapper included in this project
- PostgreSQL
- Postman or another HTTP client

## Database Setup

The application uses environment variables or a local properties file for database credentials.

Create a PostgreSQL database and role, then set:

```properties
DB_URL=jdbc:postgresql://localhost:5432/devconnects
DB_USERNAME=your_database_user
DB_PASSWORD=your_database_password
```

For local development, copy:

```text
src/main/resources/application-local.properties.example
```

to:

```text
src/main/resources/application-local.properties
```

and replace the placeholders. The real local properties file is excluded by `.gitignore`; never commit credentials.

## Run the Application

Windows:

```cmd
.\mvnw.cmd spring-boot:run
```

PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The server uses port `8080`.

Verify startup:

```text
http://localhost:8080/health
```

## API Endpoints

Base URLs:

```text
/api/v1/developers
/api/v1/projects
```

### Developer

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/developers` | List all developers |
| GET | `/api/v1/developers/{id}` | Retrieve a developer |
| GET | `/api/v1/developers/search?skill={skill}` | Find developers by skill |
| POST | `/api/v1/developers` | Create a developer |
| PUT | `/api/v1/developers/{id}` | Fully replace a developer |
| PATCH | `/api/v1/developers/{id}` | Partially update a developer |

Developer create/full-update fields:

```json
{
  "name": "Test Developer",
  "email": "test@example.com",
  "phoneNumber": "+919876543210",
  "bio": "Test profile",
  "githubUrl": "https://github.com/test",
  "linkedInUrl": "https://linkedin.com/in/test",
  "yearsOfExperience": 2
}
```

Developer responses include the generated `id`, profile fields, skill names, active project count, and server-managed timestamps.

### Project

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/projects` | List all projects |
| GET | `/api/v1/projects/{id}` | Retrieve a project |
| GET | `/api/v1/projects/search?skill={skill}` | Find projects by skill |
| GET | `/api/v1/projects/developers/{id}` | Find projects owned or enrolled by a developer |
| POST | `/api/v1/projects` | Create a project |
| PUT | `/api/v1/projects/{id}` | Fully replace a project |
| PATCH | `/api/v1/projects/{id}` | Partially update a project |

Project create/full-update fields:

```json
{
  "projectTitle": "Test Project",
  "description": "Test project description",
  "ownerId": 1,
  "githubUrl": "https://github.com/test/project",
  "techStackIds": []
}
```

Project responses include the generated `id`, title, description, owner ID, GitHub URL, skill names, and creation timestamp.

## PATCH Behavior

For omitted fields and fields explicitly set to `null`, PATCH leaves existing values unchanged. URL fields must contain valid URLs when supplied. Required full-update fields must be supplied for `PUT`.

## Verification Checklist

- [ ] Create a developer and receive `201 Created`
- [ ] Retrieve the created developer by ID
- [ ] List developers
- [ ] Perform a matching skill search
- [ ] Perform a nonmatching skill search
- [ ] Perform developer full update with `PUT`
- [ ] Perform developer partial update with `PATCH`
- [ ] Confirm omitted/`null` PATCH fields remain unchanged
- [ ] Create a project with a valid developer owner
- [ ] Retrieve the created project by ID
- [ ] List projects
- [ ] Perform matching and nonmatching project skill searches
- [ ] Retrieve projects for a developer
- [ ] Check unknown developer/project IDs
- [ ] Check duplicate email/phone conflict behavior
- [ ] Restart the application and confirm persisted data remains available

## Build and Test

```cmd
.\mvnw.cmd clean compile
.\mvnw.cmd test
```

The test suite should finish with `BUILD SUCCESS`.

## Submission

Before submission:

1. Push all source changes to a personal GitHub repository.
2. Do not commit database passwords or local credential files.
3. Include this README and the request checklist/collection.
4. Submit the personal repository link through the course submission form.