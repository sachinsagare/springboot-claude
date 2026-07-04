# Project: Spring Boot Demo

## Stack
- Java 21, Spring Boot 3.3.x, Maven
- Postgres (prod/dev), H2 (test)
- JUnit 5 + Mockito for tests

## Build & run
- Build: `./mvnw clean install`
- Run: `./mvnw spring-boot:run`
- Test: `./mvnw test`
- Single test: `./mvnw test -Dtest=ClassName#methodName`
- Lint/format: `./mvnw spotless:apply`

## Module layout
```
src/main/java/com/example/demo/
  controller/   REST controllers (thin, no business logic)
  service/      business logic, @Service classes
  repository/   Spring Data JPA repositories
  dto/          request/response records
  model/        JPA entities
  config/       @Configuration classes
```

## Team norms
- New endpoints require a corresponding `@WebMvcTest` or `@SpringBootTest` slice test.
- Don't edit `application-prod.yml` without explicit confirmation.
- Prefer editing existing files over creating new ones unless a new class is genuinely needed.
- After any code change, the auto-format hook runs `spotless:apply` — don't hand-format.

## Notes for Claude Code
- Detailed coding conventions live in the `spring-boot-conventions` skill — it auto-loads when relevant, don't duplicate it here.
- For test runs, dependency audits, or log scanning, delegate to the relevant subagent in `.claude/agents/` instead of running raw commands in the main thread — keeps this conversation's context small.
