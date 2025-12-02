SmartStudy (PostgreSQL-ready)

Backend (Spring Boot)
---------------------
Location: smartstudy-backend/

Requirements:
- Java 17
- Maven
- PostgreSQL running locally with the following credentials:
  - DB name: aistudyplanner
  - Username: jnguyen
  - Password: softwarequality

Create the DB & user (example, run in psql as a superuser):
  CREATE DATABASE aistudyplanner;
  CREATE USER jnguyen WITH PASSWORD 'softwarequality';
  GRANT ALL PRIVILEGES ON DATABASE aistudyplanner TO jnguyen;

Then run:
  cd smartstudy-backend
  mvn clean package
  mvn spring-boot:run

API will be at http://localhost:8080/api/tasks

Frontend (React)
----------------
Location: smartstudy-frontend/

Requirements:
- Node.js + npm

Run frontend:
  cd smartstudy-frontend
  npm install
  npm start
  npm run dev

Notes:
- JUnit 5 tests included for backend service (src/test/...)
- application.properties is configured for PostgreSQL on localhost:5432
