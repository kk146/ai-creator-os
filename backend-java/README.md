# AI Creator OS — Java Spring Boot Backend

Java 17 + Spring Boot 3 REST API backing the AI Creator OS domain model (AI Tools Registry, Affiliate Earnings Aggregator, Content Planner, and Sponsorship CRM).

## Endpoints
- `GET /api/summary` — confirmed/pending earnings and signed sponsor pipeline total
- `GET /api/tools?category=Video` · `POST /api/tools`
- `GET /api/earnings` · `POST /api/earnings`
- `GET /api/content` · `POST /api/content`
- `GET /api/sponsors` · `POST /api/sponsors` · `PATCH /api/sponsors/{id}/stage`

## Run Locally
```bash
cd backend-java
mvn spring-boot:run
```

> Uses in-memory thread-safe stores (`CopyOnWriteArrayList`) for zero-setup demoing; PostgreSQL + Spring Data JPA + Spring Security are planned production upgrades.
