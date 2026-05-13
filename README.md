# Warehouse Management Microservice Learning Project

This repository contains a small warehouse management system built for learning microservice testing and containerized development.

## What is included

- **Java Spring Boot backend** for inventory CRUD APIs, validation, database persistence, exception handling, and health checks.
- **React frontend** for a warehouse dashboard, inventory table, create form, and low-stock attention list.
- **PostgreSQL database** for realistic persistence in Docker Compose.
- **Dockerfiles and Docker Compose** so the whole application can run with one command.
- **Commented source code** to explain the purpose of each major class, function, and configuration file.

## Architecture

```text
Browser -> React + Nginx container -> /api proxy -> Spring Boot backend -> PostgreSQL
```

## Run the full application with Docker

```bash
docker compose up --build
```

After the containers start:

- Frontend dashboard: <http://localhost:3000>
- Backend API: <http://localhost:8080/api/inventory>
- Backend health check: <http://localhost:8080/actuator/health>
- PostgreSQL: `localhost:5432` with username/password `warehouse` / `warehouse`

## Run the backend locally

```bash
cd backend
mvn spring-boot:run
```

The backend expects PostgreSQL by default. Start only the database with:

```bash
docker compose up database
```

## Run backend tests

```bash
cd backend
mvn test
```

Tests use an in-memory H2 database, so they do not require Docker or PostgreSQL.

## Run the frontend locally

```bash
cd frontend
npm install
npm run dev
```

When running the frontend outside Docker, set `VITE_API_BASE_URL=http://localhost:8080/api` if needed.

## Useful API endpoints

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `GET` | `/api/inventory` | List all inventory items |
| `GET` | `/api/inventory/{id}` | Get one inventory item |
| `POST` | `/api/inventory` | Create an inventory item |
| `PUT` | `/api/inventory/{id}` | Update an inventory item |
| `DELETE` | `/api/inventory/{id}` | Delete an inventory item |
| `GET` | `/api/inventory/summary` | Get dashboard summary counts |

Example create request:

```bash
curl -X POST http://localhost:8080/api/inventory \
  -H 'Content-Type: application/json' \
  -d '{
    "sku": "PALLET-100",
    "name": "Wooden Pallet",
    "category": "Storage",
    "quantity": 50,
    "reorderLevel": 10,
    "location": "Aisle D / Bin 04"
  }'
```

## Learning notes

- The backend separates controller, service, repository, DTO, entity, and exception responsibilities.
- The frontend separates API access, reusable components, and styling.
- Docker Compose uses a named database volume so data survives restarts.
- Nginx serves the React build and proxies `/api` requests to the backend container.
