# javaapp

Spring Boot REST API. Java 25, Maven via the wrapper (no Maven install needed).

## Commands

On Windows PowerShell use `.\mvnw.cmd` instead of `./mvnw`.

- Build and test: `./mvnw verify`
- Run the app: `./mvnw spring-boot:run` (http://localhost:8080)
- Run one test class: `./mvnw test -Dtest=HealthEndpointTests`

## Notes

- Health check: `GET /actuator/health`, provided by Spring Boot Actuator.
- Only the health endpoint is exposed; add others in `application.properties`.
