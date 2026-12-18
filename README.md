# ShortLink — Full Stack URL Shortener

A full-stack URL shortening application built using Spring Boot, React and PostgreSQL. It supports custom aliases, unique short code generation, URL redirection and live click tracking.

## Live Demo

- Frontend: https://url-shortner-seven-murex.vercel.app
- Backend: https://url-shortener-backend-d4of.onrender.com

## Features

- Generate unique six-character short codes.
- Create custom URL aliases.
- Validate HTTP and HTTPS URLs.
- Prevent duplicate short codes and custom aliases.
- Redirect users to original URLs.
- Track clicks using atomic database updates.
- Display live click statistics through periodic polling.
- Copy shortened URLs to the clipboard.
- Responsive dark-themed user interface.
- Environment-based configuration and restricted CORS.

## Tech Stack

| Layer | Technology |
|---|---|
| Frontend | React, Vite, Axios, CSS |
| Backend | Java 21, Spring Boot |
| ORM | Spring Data JPA, Hibernate |
| Database | PostgreSQL |
| Testing | JUnit 5, Mockito |
| Containerization | Docker |
| Frontend Hosting | Vercel |
| Backend Hosting | Render |
| Database Hosting | Aiven |

## System Architecture

```text
React Frontend (Vercel)
         |
      REST API
         |
Spring Boot Backend (Render)
         |
  Spring Data JPA
         |
PostgreSQL Database (Aiven)
```

The backend follows a layered architecture with separate controller, service, repository, entity, DTO, utility and configuration packages.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/urls | Create a shortened URL |
| GET | /{shortCode} | Redirect to the original URL |
| GET | /api/urls/{shortCode}/stats | Retrieve URL statistics |

### Example Request

```json
{
  "originalUrl": "https://www.google.com",
  "customAlias": "mygoogle"
}
```

The custom alias is optional. If omitted, the application generates a random short code.

### Example Response

```json
{
  "id": 1,
  "originalUrl": "https://www.google.com",
  "shortCode": "mygoogle",
  "shortUrl": "https://url-shortener-backend-d4of.onrender.com/mygoogle",
  "createdAt": "2026-12-18T12:00:00",
  "clickCount": 0
}
```

## Database Design

The `urls` table contains:

| Column | Purpose |
|---|---|
| id | Primary key |
| original_url | Original destination URL |
| short_code | Unique short code or custom alias |
| created_at | Creation timestamp |
| click_count | Number of recorded redirects |

A database-level unique constraint prevents duplicate short codes.

## Running Locally

### Prerequisites

- Java 21
- Node.js and npm
- PostgreSQL
- Git

### Backend

Navigate to `backend/shortner`.

Create a local `.env` file with the following configuration:

```env
DB_URL=jdbc:postgresql://HOST:PORT/DATABASE
DB_USERNAME=your_username
DB_PASSWORD=your_password
APP_BASE_URL=http://localhost:8080
FRONTEND_URL=http://localhost:5173
```

Start the backend:

```bash
./mvnw spring-boot:run
```

### Frontend

Navigate to `frontend`.

Create a `.env` file:

```env
VITE_API_BASE_URL=/api
```

Run:

```bash
npm install
npm run dev
```

The Vite development proxy forwards API requests to the backend.

## Testing

The project includes nine unit tests using JUnit and Mockito, covering:

- Short code generation, length and format.
- Invalid URL rejection.
- Duplicate alias rejection.
- Successful random URL creation.
- Successful custom alias creation.
- URL retrieval and click-count method verification.
- Nonexistent short code handling.

Run the unit tests from the backend directory:

```bash
./mvnw test -Dtest=ShortCodeGeneratorTest,UrlServiceTest
```

## Docker

Build the backend Docker image:

```bash
docker build -t url-shortener .
```

Run the container:

```bash
docker run --env-file .env -p 8080:8080 url-shortener
```

## Future Improvements

- Redis caching.
- API rate limiting.
- User authentication.
- URL expiration.
- Advanced analytics.
- Database integration and concurrency testing.
- CI/CD automation.

## Author

Yash Rajput

B.Tech Computer Science and Engineering