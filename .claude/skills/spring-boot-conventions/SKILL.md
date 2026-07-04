---
name: spring-boot-conventions
description: Use whenever writing, editing, or reviewing Spring Boot code in this project — controllers, services, repositories, DTOs, entities, config classes, or tests.
---

# Spring Boot Conventions

## Dependency injection
- Constructor injection only. Never `@Autowired` on fields.
- Mark injected fields `private final`.

## Layering
- Controllers: thin. Validate input (`@Valid`), delegate to a service, map result to `ResponseEntity<T>`. No business logic, no repository calls.
- Services: `@Service`, hold business logic, throw domain exceptions (not raw `RuntimeException`).
- Repositories: extend `JpaRepository<Entity, IdType>`. No raw SQL/`@Query` unless a derived query can't express it — comment why when you do.

## DTOs & entities
- Request/response DTOs are Java `record`s, not classes.
- Never expose JPA entities directly in a controller response — always map to a DTO.
- Use MapStruct for entity<->DTO mapping when more than 1-2 fields; simple mapping can be a static factory method.

## Config
- All environment-specific values go in `application-{profile}.yml`, never hardcoded.
- New config classes are `@ConfigurationProperties` records where possible, not `@Value` sprinkled through the code.

## Error handling
- Use a single `@RestControllerAdvice` for exception -> HTTP status mapping. Don't add ad-hoc try/catch in controllers.

## Testing
- Every new `@Service` method gets a unit test (JUnit 5 + Mockito, no Spring context).
- Every new controller endpoint gets a `@WebMvcTest` slice test.
- Repository queries beyond simple derived methods get a `@DataJpaTest`.
- Don't use `@SpringBootTest` (full context) unless testing actual wiring/integration — it's slow and usually unnecessary.

## Style
- Package-by-feature is fine if the project already does it; otherwise follow the existing `controller/service/repository` layout.
- Run formatting via the project's `spotless:apply` — don't hand-format code.
