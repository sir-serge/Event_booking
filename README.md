# Campus Event Booking System

Campus event booking system for AUCA students. The app lets users view available events, register for one, and review their registered events with full details.

## Overview

- View all available campus events
- Register for an event from the frontend
- Prevent duplicate registrations for the same student and event
- Prevent registration when no seats remain
- See registered events with registration ID and full event details

## Tech Stack

- Backend: Spring Boot, Spring Web, Spring Data MongoDB, SpringDoc Swagger
- Frontend: Vue 3, Vite, Pinia, Tailwind CSS
- Database: MongoDB

## Getting Started

### 1. Start the Backend

```bat
cmd /c "set MAVEN_OPTS=-Duser.home=C:/Users/Serge/AppData/Local/Temp/codex-home && mvnw.cmd spring-boot:run"
```

### 2. Start the Frontend

```bat
cd frontend
npm install
npm run dev
```

### 3. Open Swagger UI

Open this in your browser:

```text
http://localhost:8080/swagger-ui/index.html
```

### 4. Open MongoDB

Open the shell:

```bat
mongosh "mongodb://localhost:27017/event_booking"
```

Useful MongoDB queries:

```javascript
show collections
db.events.find().pretty()
db.registrations.find().pretty()
db.students.find().pretty()
```

## API Endpoints

- `GET /api/event`
- `GET /api/registration`
- `GET /api/registration/student/{studentNumber}`
- `POST /api/registration`

## Example Registration Payload

```json
{
  "studentName": "Alice Johnson",
  "studentNumber": "AUCA-2026-001",
  "eventId": "event-id-here"
}
```

## Business Rules

- The event dropdown shows only events that still have seats available
- A student cannot register for the same event twice
- An event with zero seats cannot be registered for

## Seed Data

The application seeds sample events on startup, including test events for:

- duplicate registration checks
- sold out event checks
- low-seat event checks

## Swagger Testing Screenshots

These screenshots were captured while testing the API in Swagger UI.

### API Overview

<img src="test-images/img 1 webtech.png" alt="Swagger API overview" />

### GET /api/registration

<img src="test-images/img 2.png" alt="GET registration response in Swagger" />

### POST /api/registration

<img src="test-images/img 3.png" alt="POST registration request in Swagger" />

### GET /api/registration/student/{studentNumber}

<img src="test-images/img 4.png" alt="GET registration by student number in Swagger" />

### GET /api/event

<img src="test-images/img 5.png" alt="GET events response in Swagger" />

## Notes

- If port `8080` is already in use, stop the old Java process before starting the backend
- The frontend connects directly to `http://localhost:8080/api`
- Sample data is inserted automatically when the database is empty
