# Design Decisions

## Application Architecture

The application follows a layered Spring Boot architecture:

Browser
→ Controller
→ Domain / Repository
→ JPA
→ Database

Spring MVC handles HTTP requests, Thymeleaf renders HTML views, Spring Data JPA provides repository access.

## User Roles

The application uses two authenticated account roles:

STUDENT
ADMIN

Finder and Claimant are contextual roles rather than permanent account roles.

## Claim Domain Model

Claim is modeled as its own entity because multiple students may submit claims for the same item.

Each claim stores:

- claimant
- item
- ownership details
- claim status
- optional administrator response

## Claim Status Workflow

Claims support:

PENDING  
MORE_INFO_REQUESTED  
APPROVED  
DECLINED

A new claim starts as PENDING.

An administrator may approve, decline, or request more information.

When a claim is approved, the associated item becomes CLAIMED.

## Authentication and Authorization

The application uses server-side session state.

After login, the user's ID is stored in HttpSession.

Admin routes load the current user and verify that the user has the ADMIN role.

BCrypt is used for password hashing through spring-security-crypto.

## Persistence

Spring Data JPA repositories provide persistence access.

SQLite is used for local development.

PostgreSQL is used in production.

## Production Database Decision

SQLite was kept for local development because it is lightweight and does not require a separate database server.

PostgreSQL was selected for Render production because Render's free web-service filesystem is ephemeral. Persistent application data is therefore stored in the managed PostgreSQL database.

## Spring Profiles

The default configuration uses SQLite.

The production profile uses PostgreSQL.

Production activates:

SPRING_PROFILES_ACTIVE=prod

Database credentials are supplied through environment variables and are not committed to Git.

## Docker

The Dockerfile uses a multi-stage build.

The build stage uses Java 17 JDK to package the application.

The runtime stage uses Java 17 JRE and contains the generated JAR and startup script.

## CI/CD

GitHub Actions performs continuous integration.

The workflow:

1. checks out the repository
2. configures Java
3. runs Maven tests
4. builds the Docker image

The Docker job depends on the test job.

Render performs continuous deployment.

The Render Blueprint uses:

autoDeployTrigger: checksPass

so deployments occur only after GitHub checks pass.

## Health Check

Spring Boot Actuator exposes:

/actuator/health

Render uses this endpoint to verify that the application started successfully.

## PoEAA Patterns

The main Patterns of Enterprise Application Architecture used are:

- Domain Model
- Repository
- Data Mapper
- Template View
- Server Session State
- Post-Redirect-Get
- Layered Application Architecture