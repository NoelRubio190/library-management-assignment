# Spring Boot Library Sample

## Overview
Small Spring Boot example implementing a REST API to manage Books and Authors using JPA and H2 in-memory DB.

## Build & Run

Requirements: Java 11+, Maven

To run:

```bash
mvn clean package
mvn spring-boot:run
```

API endpoints:
- POST /api/authors { "name": "..." }
- POST /api/books { "title": "...", "authorId": 1 }
- GET /api/books/{id}
- GET /api/books/by-author/{authorId}


The project includes an integration test. Run `mvn test` to execute tests.
```

---

# Notes & assumptions
- Uses H2 in-memory DB for simplicity and portability.
- Entities are minimal; additional fields and DTOs were added to keep controllers thin.
- Basic error handling implemented via a NotFoundException and ControllerAdvice.
- Tests include simple integration tests covering create/get/list flows.

---

End of project snapshot.