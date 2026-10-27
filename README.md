# Campus Lost & Found

Campus Lost & Found is a Spring Boot web application that allows students to report found items, browse available items, submit ownership claims, track claim status, and allows administrators to review and resolve claims.

## Live Application

https://campus-lost-found-web.onrender.com/

## Demo Admin Account

Email: lostfound-admin@iu.edu  
Password: admin123

## Features

### Sprint 1
- Create student account
- Login and logout
- Report a found item
- Browse found items
- SQLite persistence for local development

### Sprint 2
- Submit an ownership claim
- Prevent duplicate claims for the same user and item
- View submitted claims
- Track claim status through My Claims

### Sprint 3
- Admin role
- Admin claim review page
- Approve claims
- Decline claims
- Request more information
- Approved claims mark the associated item as CLAIMED
- Docker containerization
- GitHub Actions CI
- Automated Render deployment
- PostgreSQL production database
- Health monitoring through Spring Boot Actuator

## Requirements

- Java 17
- Docker Desktop if running with Docker
- Maven is not required separately because the project includes the Maven wrapper

## Run Locally

```bash
./mvnw spring-boot:run