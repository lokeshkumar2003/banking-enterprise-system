# Enterprise Banking Platform

## Quick Start

### Prerequisites
- Java 21
- Node.js 22+
- Docker & Docker Compose
- PostgreSQL 17 (or use Docker)

### Run with Docker
```bash
cp .env.example .env
docker compose up -d
```
- Frontend: http://localhost:3000
- Backend API: http://localhost:8080/api
- Swagger UI: http://localhost:8080/api/swagger-ui
- PostgreSQL: localhost:5432

### Run Locally

**Backend:**
```bash
cd bank-backend
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

**Frontend:**
```bash
cd bank-frontend
npm install
npm run dev
```

**Tests:**
```bash
cd bank-backend
./mvnw test
```

## API Reference

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/customers` | Create customer |
| `GET` | `/api/customers` | List customers (paginated) |
| `GET` | `/api/customers/{id}` | Get customer |
| `PUT` | `/api/customers/{id}` | Update customer |
| `DELETE` | `/api/customers/{id}` | Delete customer |
| `POST` | `/api/accounts` | Open account |
| `GET` | `/api/accounts` | List accounts (filter by `?customerId=`) |
| `GET` | `/api/accounts/{id}` | Get account |
| `PATCH` | `/api/accounts/{id}/status` | Update status |
| `POST` | `/api/transactions` | Create transaction (DEPOSIT / WITHDRAWAL / TRANSFER_OUT) |
| `GET` | `/api/transactions` | List by account (`?accountId=`) |
| `GET` | `/api/transactions/{id}` | Get transaction |

Full interactive docs at `/api/swagger-ui`.

## Domain Model

```
Customer ──< Account ──< Transaction
```

- **Customer** — bank customer profile
- **Account** — CHECKING or SAVINGS, with balance and optimistic locking
- **Transaction** — immutable ledger entries (DEPOSIT, WITHDRAWAL, TRANSFER_OUT, TRANSFER_IN)

Transfers create two ledger rows (debit on source, credit on target) for a complete audit trail.

## Project Structure

```
Bank/
├── bank-backend/
│   └── src/main/java/com/bank/
│       ├── model/entity/       — JPA entities (Customer, Account, Transaction)
│       ├── model/dto/          — Request/Response records
│       ├── model/enums/        — AccountType, AccountStatus, TransactionType
│       ├── repository/         — Spring Data JPA interfaces
│       ├── service/            — Business logic (interface + impl)
│       ├── mapper/             — MapStruct entity↔DTO converters
│       ├── controller/         — REST controllers
│       ├── exception/          — Domain exceptions + global handler
│       ├── config/             — Security, OpenAPI
│       └── util/               — AccountNumberGenerator
├── bank-frontend/
│   └── src/
│       ├── types/              — Shared TypeScript types
│       ├── services/           — Axios API clients
│       ├── hooks/              — TanStack Query hooks
│       ├── store/              — Redux Toolkit slices
│       ├── components/layout/  — Layout, Sidebar, Header
│       ├── components/common/  — Reusable UI components
│       ├── pages/              — Dashboard, Customers, Accounts, Transactions
│       └── routes/             — React Router configuration
├── bank-docs/                  — Architecture & standards
├── docker-compose.yml
└── .env.example
```

## Documentation

- [Architecture](bank-docs/ARCHITECTURE.md)
- [Coding Standards](bank-docs/CODING_STANDARDS.md)
- [Git Workflow](bank-docs/GIT_WORKFLOW.md)

## Environment

```bash
cp .env.example .env
```

| Variable | Default | Description |
|----------|---------|-------------|
| `DB_URL` | `jdbc:postgresql://localhost:5432/bank` | PostgreSQL JDBC URL |
| `DB_USERNAME` | `postgres` | Database user |
| `DB_PASSWORD` | `postgres` | Database password |
| `SERVER_PORT` | `8080` | Backend port |
| `VITE_API_URL` | `http://localhost:8080/api` | Frontend API base URL |

## Phases

| Phase | Status | Description |
|-------|--------|-------------|
| 1 — Scaffold | ✅ Done | Project setup, Docker, CI foundations |
| 2 — Backend Foundation | ✅ Done | Customers, Accounts, Transactions CRUD + UI |
| 3 — Authentication | Planned | JWT, Spring Security, login/register flows |
| 4 — Reporting | Planned | Statements, analytics, PDF export |
