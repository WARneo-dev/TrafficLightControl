# Traffic Light Control - Spring Boot

## Overview
A small Spring Boot application that simulates traffic lights at multiple intersections.  
Supports MANUAL and AUTO modes. AUTO mode cycles through RED -> GREEN -> YELLOW at a configurable interval.

## Tech stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- H2 in-memory database
- Thymeleaf dashboard
- WebSocket (STOMP)
- React frontend scaffold (Vite)
- OpenAPI (springdoc)

## Run backend locally
1. Build & run:
```bash
mvn spring-boot:run
```

2. API base: `http://localhost:8080/api/traffic-lights`

Examples:
- Get all:
  ```
  GET /api/traffic-lights
  ```

- Change mode:
  ```
  PUT /api/traffic-lights/1/mode?mode=AUTO
  ```

- Change state (manual override):
  ```
  PUT /api/traffic-lights/2/state?state=RED
  ```

3. H2 console: `http://localhost:8080/h2-console`  
   JDBC URL: `jdbc:h2:mem:trafficdb`, user: `sa`, no password.

## Frontend (Thymeleaf)
Open `http://localhost:8080/dashboard` for a simple dashboard that uses WebSocket live updates.

## Frontend (React)
There is a React+Vite scaffold in `/frontend`. To run:
```bash
cd frontend
npm install
npm run dev
```
The Vite dev server proxies `/api` and `/ws` to the backend.

## Docker
- Backend Dockerfile is at project root (builds jar and final image).
- Frontend Dockerfile is inside `/frontend`.

## OpenAPI
Swagger UI available at `/swagger-ui/index.html` once the app is running.

## CI
A GitHub Actions workflow example is at `.github/workflows/ci.yml`.

## Future enhancements
- Add authentication and role-based control for operators.
- Replace H2 with persistent DB for production.
- Deploy to Kubernetes with Helm charts.
