# Secure Employee API

One Spring Boot project, secured in 5 small steps. Each step is a Git branch that adds to the one before it.

| Step | Branch | What it adds | See the change |
|---|---|---|---|
| 1 | `step-1-no-security` | Plain Employee API, anyone can call it | Starting point |
| 2 | `step-2-default-security` | Only the Spring Security dependency | [Step 1 to 2](https://github.com/akshayshinde10x/Spring-Security-Webinar/compare/step-1-no-security...step-2-default-security) |
| 3 | `step-3-inmemory-roles` | One file, `SecurityConfig.java`: in-memory users and role rules | [Step 2 to 3](https://github.com/akshayshinde10x/Spring-Security-Webinar/compare/step-2-default-security...step-3-inmemory-roles) |
| 4 | `step-4-db-bcrypt` | Users in the database, BCrypt, register API, `@PreAuthorize` | [Step 3 to 4](https://github.com/akshayshinde10x/Spring-Security-Webinar/compare/step-3-inmemory-roles...step-4-db-bcrypt) |
| 5 | `step-5-jwt` | Login API, `JwtUtil`, `JwtFilter`, no sessions | [Step 4 to 5](https://github.com/akshayshinde10x/Spring-Security-Webinar/compare/step-4-db-bcrypt...step-5-jwt) |

The `main` branch is the same as step 5.

## Run any step

You need Java 17 or newer. Maven is not needed, the wrapper downloads it.

1. Stop the running app.
2. Switch branch: `git switch step-1-no-security` (or use the branch menu in IntelliJ).
3. In IntelliJ, click **Load Maven Changes** when it appears. Steps 2 and 5 change `pom.xml`.
4. Run `SecureEmployeeApiApplication`, or use the terminal:
   * Windows: `.\mvnw.cmd clean spring-boot:run`
   * Mac or Linux: `./mvnw clean spring-boot:run`

Going back to an earlier step in IntelliJ? Use **Build > Rebuild Project** once, so classes from the later step are removed.

The API runs at http://localhost:8080.

## Postman

Import `postman/secure-employee-api.postman_collection.json`. There is one folder per step, and every request name ends with the status code to expect. Run the requests in a folder from top to bottom, because some save a token or an id for the next one.

## APIs

| Method | URL | Who can call it in step 5 |
|---|---|---|
| GET | `/employees`, `/employees/{id}` | Any logged-in user |
| GET | `/employees/total-salary` | ADMIN (from step 4, with `@PreAuthorize`) |
| POST | `/admin/employees` | ADMIN |
| PUT, DELETE | `/admin/employees/{id}` | ADMIN |
| POST | `/register` (from step 4) | Anyone, always creates a USER |
| POST | `/login` (step 5) | Anyone |

Ready-made users from step 3 onwards: `user` / `user123` (USER) and `admin` / `admin123` (ADMIN).

## Step by step

### Step 1: no security

Open http://localhost:8080/employees in the browser. It works without any login, and so does delete from Postman. That is the problem.

### Step 2: default security

1. Open http://localhost:8080/employees again. Spring now shows a login page.
2. Log in as `user` with the password printed in the console: `Using generated security password: ...`
3. For Postman, paste that password into the collection variable `generatedPassword`. It changes at every restart.

### Step 3: in-memory users and roles

Use the Postman folder to see 200, 401 and 403. 401 means "not logged in". 403 means "logged in, but not allowed".

### Step 4: database users and BCrypt

1. Run the two register requests in Postman. Both use the same password.
2. Open http://localhost:8080/h2-console and connect with:
   * JDBC URL: `jdbc:h2:file:./data/demo`
   * User Name: `sa`
   * Password: leave it empty
3. Run `SELECT * FROM users`. The passwords are BCrypt hashes, and the same password has two different hashes.

The data is kept in the `data` folder, so it survives a restart. To start fresh, stop the app and delete that folder.

### Step 5: JWT

1. Call `POST /login`. The response has a token.
2. Paste the token into https://jwt.io to see the username, role and expiry inside it.
3. Call `/employees` with the token (200), without it (401), with a tampered token (401) and with an expired token (401). The collection already has an expired token.

A token is valid for 5 minutes. Change `jwt.expiration-ms` in `application.properties` for a shorter or longer time.

## Use PostgreSQL instead of H2

1. Add the `org.postgresql:postgresql` dependency with `runtime` scope to `pom.xml`.
2. Create a database called `employee_db`.
3. Change these lines in `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

## Before real use

This is a teaching project. In a real one, keep the JWT secret out of Git, remove the sample users and turn the H2 console off.
