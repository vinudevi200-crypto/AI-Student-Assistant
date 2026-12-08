# AI Student Assistant

A full-stack responsive student dashboard built with HTML, CSS, vanilla JavaScript, Spring Boot 3, and MySQL 8.

## Structure

- `frontend/` - SPA and modular JavaScript
- `backend/` - Spring Boot REST API and JPA persistence
- `tests/manual-test-plan.md` - browser and CRUD test checklist

## Database setup

Run:

```sql
CREATE DATABASE ai_student_assistant
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

Set credentials without committing them:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/ai_student_assistant"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your-mysql-password"
```

## Run backend

```powershell
cd "C:\Users\DELL\OneDrive\Documents\AI Project\backend"
.\mvnw.cmd spring-boot:run
```

Verify: `http://localhost:8080/api/health`

## Run frontend

```powershell
cd "C:\Users\DELL\OneDrive\Documents\AI Project\frontend"
python -m http.server 5500
```

Open `http://localhost:5500`.

## Test

```powershell
cd backend
.\mvnw.cmd test
```

Tests use H2, so they do not require MySQL.

## Features

Dashboard, notes CRUD/search, predefined Java/Python quizzes with server-side scoring, study planner CRUD and overlap validation, tasks, and profile management. Quiz questions are predefined seed data, not AI-generated content.
