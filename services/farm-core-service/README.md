# Farm Core Spring Boot Service

Spring Boot service scaffold for farmer, plot, and task lifecycle operations.

## Stack
- Java 17
- Spring Boot 3
- Spring Web, Validation, JPA, Security, Actuator
- H2 in-memory database

## Run
```bash
mvn spring-boot:run
```

## Default Credentials
- User (read): `farmer_user` / `password`
- Admin (read/write): `farm_admin` / `password`

## Core Endpoints
- `GET /api/farm-core/farmers`
- `POST /api/farm-core/farmers`
- `GET /api/farm-core/plots`
- `POST /api/farm-core/plots`
- `GET /api/farm-core/tasks`
- `POST /api/farm-core/tasks`
- `GET /actuator/health`

## Example
Create farmer (admin only):
```bash
curl -u farm_admin:password -X POST http://localhost:8080/api/farm-core/farmers \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Asha\",\"phone\":\"9876501234\"}"
```
