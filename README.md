# URL Shortener Service

A Java 21 + Spring Boot 3 portfolio project for shortening long URLs and redirecting users to the original destination.

## Highlights

- Base62 short-code generation
- redirect support
- PostgreSQL-ready persistence
- rate limiting design
- clean service-layer API

## Stack

- Java 21
- Spring Boot 3.3.2
- Spring Data JPA
- H2 (for local runs)
- Maven

## Run locally

```bash
mvn spring-boot:run
```

## Main endpoints

```text
POST /api/shorten
GET  /api/{code}
GET  /api/health
```

## Example request

```json
{
  "originalUrl": "https://www.example.com/some/very/long/path"
}
```

## Resume value

This project demonstrates:

- URL encoding and short-code generation
- backend API design
- service-oriented architecture
- database persistence
- reduction of long URL workflows into a scalable service pattern
