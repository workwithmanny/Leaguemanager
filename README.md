# Five-a-side League Manager

A web application for running a five-a-side football league. Admins register teams and players, build each team's squad, schedule fixtures and enter results. The league table is worked out automatically from the results.

Built for the B7IS134 Advanced Web Development CA at Dublin Business School.

## Main functionality

- **Teams**: list, create, edit and delete teams (a team with players or fixtures can't be deleted), team details page, recently viewed teams
- **Players**: list, create, edit and delete players, with validation (e.g. shirt number 1–99)
- **Squads**: assign players to a team from the Edit Team page
- **Fixtures and results**: create fixtures between two teams, enter the score after the match
- **League table**: played, won, drawn, lost, goals and points (3 for a win, 1 for a draw)
- **Security**: login and logout, public home page, ADMIN and USER roles, admin page to create and disable users, user profile page
- **REST API**: `/api/teams` (GET, POST, PUT, DELETE) with JSON and HTTP status codes
- **Logging and error handling**: SLF4J logging, custom `TeamNotFoundException`, friendly 404 and access denied pages
- **Tests**: JUnit 5 and Mockito unit tests, repository tests on an H2 test database

## Technologies

Java 21, Spring Boot 4, Spring MVC, Thymeleaf, Spring Data JPA (Hibernate), Spring Security, PostgreSQL, Maven, JUnit 5, Mockito, H2 (tests only).

## Database setup

1. Install and start PostgreSQL (I used Postgres.app on macOS).
2. Create the database and user. Choose your own password:

```sql
CREATE USER league_dba WITH PASSWORD 'choose-a-password';
CREATE DATABASE league_manager OWNER league_dba;
```

3. You don't need to create any tables. Hibernate creates them when the app starts (`ddl-auto: update`).

## Environment variables

No passwords are stored in the code. Set these before running:

| Variable | Required | Example | Purpose |
|---|---|---|---|
| `DB_USERNAME` | yes | `league_dba` | database user |
| `DB_PASSWORD` | yes | your password | database password |
| `DB_URL` | no | `jdbc:postgresql://localhost:5432/league_manager` | defaults to this value |
| `APP_BOOTSTRAP_ADMIN_PASSWORD` | first run | your choice | password for the `admin` account, created on first start |

## Build and run from the terminal

```bash
export DB_USERNAME=league_dba
export DB_PASSWORD=your-db-password
export APP_BOOTSTRAP_ADMIN_PASSWORD=your-admin-password

./mvnw clean package
java -jar target/Leaguemanager-0.0.1-SNAPSHOT.jar
```

Then open http://localhost:8080. On Windows use `mvnw.cmd`, and `set` instead of `export`.

In IntelliJ, add the same variables under Run → Edit Configurations → Environment variables.

## Test users

- **admin**: created automatically on first start, with the password from `APP_BOOTSTRAP_ADMIN_PASSWORD`. It has full access.
- **Normal user**: log in as admin, go to **Users → + Create User**, and create a user with the role **USER**. A USER can view everything but can't create, edit or delete.

## Sample data

There is no seed script. After logging in as admin, add a few teams, players and fixtures through the app, or use the API requests in `team-api.http`.

## Testing the API

- **IntelliJ HTTP Client**: open `team-api.http` and run the requests. Create `http-client.private.env.json` (it's git-ignored) with:
  ```json
  { "dev": { "adminPassword": "your-admin-password" } }
  ```
- **Postman**: `GET http://localhost:8080/api/teams` with Basic Auth (`admin` and your password).

## Running the tests

```bash
./mvnw test
```

The tests use an in-memory H2 database (`application-test.yml`), so PostgreSQL doesn't need to be running.