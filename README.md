# Lingonova API

**Status:** working backend, automated tests planned · **Stack:** Java, Spring Boot, PostgreSQL

Backend for **Lingonova**, a language-learning platform. The service exposes a REST API
that powers three clients: a mobile learner app, a content-authoring desktop editor, and
an admin panel.

> Personal full-stack project. The same domain is also implemented as an Android app
> (`LingonovaApp`) and a PySide6 desktop editor (`LingonovaEditor`).

## Tech stack

- **Java 25**, **Spring Boot 3.5**
- Spring Web (MVC), Spring Data JPA / Hibernate, **PostgreSQL**
- Spring Security with a custom **JWT** filter and pre-authentication provider (stateless)
- Spring Mail (email verification codes)
- springdoc-openapi (Swagger UI), Spring Boot Actuator
- Lombok, Maven

## Architecture

The codebase is organized by **feature module**, and each module follows a
command/query (CQRS-style) flow: an HTTP controller builds a `Command` or `Query` and
delegates to a dedicated `Handler`. Persistence uses JPA entities + repositories, and
responses are produced through explicit DTO mappers.

```
io.github.paulpope.lingonova
├── auth/             # registration, login, email verification, JWT, roles
├── adminapp/         # admin endpoints (create users / creators)
├── editor/           # content authoring: courses, dictionaries, lessons, words, exercises
├── learningcontent/  # read side for learners: courses, lessons, exercises
├── core/             # security config, media (image/video) storage, global error handling
└── loading/          # misc content (e.g. random facts for loading screens)
```

### Roles & access

- `/api/auth/**`, `/api/facts/**`, Swagger — public
- `/api/editor/**` — `CREATOR`, `ADMIN`, `SUPER_ADMIN`
- `/api/admin-app/**` — `ADMIN`, `SUPER_ADMIN`
- everything else — authenticated

A super-admin account is bootstrapped on first startup.

## API documentation

With the app running, open Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

## Running locally

### Option A — Docker Compose (app + PostgreSQL)

```bash
docker compose up --build
```

The API will be available on `http://localhost:8080` and Postgres on `5432`.

### Option B — Maven + your own PostgreSQL

1. Create a database `lingonova` and a user that matches
   `src/main/resources/application-dev.yml` (or override the values via
   environment variables / your own profile).
2. Run with the `dev` profile:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Build a jar:

```bash
./mvnw clean package
```

## Configuration

- `dev` profile — local development (`application-dev.yml`)
- `prod` profile — container deployment, configured through environment variables
  (`SPRING_DATASOURCE_*`, `MEDIA_RESOURCE_DIR`, `IMAGES_DIR`, `VIDEOS_DIR`)

Database schema is managed by Hibernate (`ddl-auto=update` in dev).

## Status & roadmap

Working: auth + email verification, role-based access, content authoring and read APIs,
media upload/serving, OpenAPI docs.

Planned:

- Automated tests (unit tests for handlers, `@WebMvcTest` for controllers, repository tests)
- Refresh tokens
- Move all secrets to environment variables / a secrets manager
- CI pipeline (build + test on every push)

## Related projects

- [Lingonova (Android)](https://github.com/PaulPAdm/LingonovaApp): learner app
- [Lingonova Editor](https://github.com/PaulPAdm/LingonovaEditor): desktop content-authoring tool
