# Job Application Tracker

A full-stack app to track your own job applications: company, role, status
(Applied / OA / Interview / Offer / Rejected), notes, and dates.

**Phase 1 (current):** Spring Boot REST API + MySQL, no auth yet.
Auth (Spring Security + JWT) and the React frontend come in later phases.

## Tech Stack
- Java 17, Spring Boot 3.3
- Spring Data JPA + Hibernate
- MySQL (H2 for tests)
- Lombok
- Maven

## Prerequisites
- Java 17+ installed
- Maven installed (or use an IDE like IntelliJ that bundles it)
- MySQL running locally

## Setup

1. **Update database credentials** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   ```
   The database `job_tracker` is created automatically on first run - you
   don't need to create it manually in MySQL.

2. **Run the app:**
   ```bash
   mvn spring-boot:run
   ```
   The API will be available at `http://localhost:8080`.

3. **Run tests:**
   ```bash
   mvn test
   ```

## API Endpoints

| Method | Endpoint                          | Description                        |
|--------|------------------------------------|-------------------------------------|
| GET    | `/api/applications`                | List all applications (newest first)|
| GET    | `/api/applications/{id}`           | Get one application                 |
| GET    | `/api/applications/status/{status}`| Filter by status (e.g. `INTERVIEW`) |
| GET    | `/api/applications/search?company=X`| Search by company name (partial)   |
| GET    | `/api/applications/stats`          | Counts by status, for a dashboard   |
| POST   | `/api/applications`                | Create a new application            |
| PUT    | `/api/applications/{id}`           | Update an application                |
| DELETE | `/api/applications/{id}`           | Delete an application                |

### Example: create an application
```bash
curl -X POST http://localhost:8080/api/applications \
  -H "Content-Type: application/json" \
  -d '{
    "companyName": "Google",
    "jobRole": "Software Engineer",
    "status": "APPLIED",
    "appliedDate": "2026-07-01",
    "location": "Bangalore",
    "workMode": "Hybrid",
    "jobPostingUrl": "https://careers.google.com/...",
    "notes": "Referred by a senior"
  }'
```

Valid `status` values: `WISHLIST`, `APPLIED`, `ONLINE_ASSESSMENT`, `INTERVIEW`,
`OFFER`, `REJECTED`, `WITHDRAWN`.

## Project Structure
```
src/main/java/com/blesson/jobtracker/
├── model/           # JobApplication entity, ApplicationStatus enum
├── repository/       # Spring Data JPA repository
├── service/          # Business logic
├── controller/        # REST endpoints
├── dto/                # Request/response objects (API contract)
├── exception/          # Custom exceptions + @ControllerAdvice global handler
└── JobApplicationTrackerApplication.java
```

## What's Next
- **Phase 2:** Spring Security + JWT auth, multi-user support
- **Phase 3:** React frontend
- **Phase 4:** Filters, stats charts, maybe a Kanban-style status board
