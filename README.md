# Campus Lost & Found

Campus Lost & Found is a Spring Boot web application. Sprint 1 implements a small end-to-end vertical slice: a student can create an account, log in, report a found item, and see the persisted item on the public browse page.

## Requirements
- Java 17
- Maven

## Download and open the project
1. Download the project ZIP file.
2. Open or extract the ZIP file.
3. Open Terminal.
4. Use `cd` to move into the project folder.

## Build and test
```bash
./mvnw clean test
```

## Run
```bash
./mvnw spring-boot:run
```
Open: http://localhost:8080/items

## Sprint 1 demo
1. Open `/items`.
2. Click **Create account**.
3. Register.
4. Log in.
5. Click **Report found item**.
6. Enter item name, description, location, and date.
7. Submit.
8. Verify the browser redirects to `/items` and the new item appears.
9. Restart the app and confirm the item is still present.

SQLite stores data in `lostfound.db`. No external database server is required.
