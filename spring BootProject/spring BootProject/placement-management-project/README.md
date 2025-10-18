# Placement Management - Spring Boot (Eclipse)

## Overview
This is a simple Spring Boot project that demonstrates CRUD operations for a Placement entity using PostgreSQL.
It contains:
- Entity class with 6-7 fields and JPA mapping
- Repository (Spring Data JPA)
- Service layer
- Controller with REST endpoints for GET (all and by id), POST, PUT, DELETE
- `application.properties` configured for PostgreSQL (password set to `Leelaa@01`)

## Steps to run in Eclipse
1. Make sure you have JDK 17 installed and Eclipse configured for Maven projects.
2. Import the project:
   - File -> Import -> Existing Maven Projects -> select the unzipped project folder (or import after unzipping).
3. Create the PostgreSQL database manually:
   - Connect to your Postgres server and run: `CREATE DATABASE placementdb;`
   - Make sure the DB server is running at localhost:5432 and a `postgres` user exists with password `Leelaa@01`.
4. Run the application:
   - Right click on the main application class `Application.java` -> Run As -> Java Application (or use `mvn spring-boot:run`).
5. Test with Postman (examples below).

## Postman (requests)
Base URL: `http://localhost:8080/api/placements`

- GET all
  GET `http://localhost:8080/api/placements`

- GET by id
  GET `http://localhost:8080/api/placements/{id}`

- POST (create)
  POST `http://localhost:8080/api/placements`
  Body (raw JSON):
  ```json
  {
    "name":"John Doe",
    "email":"john@example.com",
    "phone":"9876543210",
    "college":"ABC Institute",
    "branch":"CSE",
    "year":2025,
    "status":"Placed"
  }
  ```

- PUT (update)
  PUT `http://localhost:8080/api/placements/{id}`
  Body (raw JSON) similar to POST body.

- DELETE
  DELETE `http://localhost:8080/api/placements/{id}`

## Notes
- `spring.jpa.hibernate.ddl-auto=update` will create the table automatically.
- If you prefer a different DB user/DB name, update `src/main/resources/application.properties` accordingly.
