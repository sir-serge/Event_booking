# Campus Event Booking System

AUCA campus event booking app built with Spring Boot, MongoDB, Vue 3, Pinia, and Tailwind CSS.

## What It Does

- Shows all available campus events
- Lets students register for an event
- Blocks duplicate registrations for the same student and event
- Blocks registration when an event has no seats left
- Displays registered events with registration ID and full event details

## Tech Stack

- Backend: Spring Boot, Spring Web, Spring Data MongoDB, SpringDoc Swagger
- Frontend: Vue 3, Vite, Pinia, Tailwind CSS
- Database: MongoDB

## Run Commands

### Backend

```bat
cmd /c "set MAVEN_OPTS=-Duser.home=C:/Users/Serge/AppData/Local/Temp/codex-home && mvnw.cmd spring-boot:run"
```

### Frontend

```bat
cd frontend
npm install
npm run dev
```

### Swagger UI

Open:

```text
http://localhost:8080/swagger-ui/index.html
```

### MongoDB

Open the shell:

```bat
mongosh "mongodb://localhost:27017/event_booking"
```

Useful Mongo queries:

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

## Registration Payload

```json
{
  "studentName": "Alice Johnson",
  "studentNumber": "AUCA-2026-001",
  "eventId": "event-id-here"
}
```

## Important Rules

- The event dropdown shows only events that still have seats available
- A student cannot register for the same event twice
- An event with zero seats cannot be registered for

## Seed Data

The application seeds sample events on startup, including test events for:

- duplicate registration checks
- sold out event checks
- low-seat event checks

## Notes

- If port `8080` is already in use, stop the old Java process before starting the backend
- The frontend connects directly to `http://localhost:8080/api`
