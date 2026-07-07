# Architecture

## Overview

```
┌─────────────┐     ┌──────────────┐     ┌────────────┐
│  React SPA  │────▶│  Spring Boot │────▶│ PostgreSQL │
│  (Vite)     │     │  REST API    │     │ (Supabase) │
└─────────────┘     └──────────────┘     └────────────┘
     :3000              :8080               :5432
```

## Backend Layers

```
Controller → Service → Repository → Database
     ↕           ↕
    DTO        Entity
     ↕
   Mapper (MapStruct)
```

| Layer | Package | Responsibility |
|-------|---------|---------------|
| Controller | `com.bank.controller` | HTTP endpoints, request validation |
| Service | `com.bank.service` | Business logic |
| Repository | `com.bank.repository` | Data access (Spring Data JPA) |
| Model | `com.bank.model` | Entities, DTOs, enums |
| Mapper | `com.bank.mapper` | Entity ↔ DTO conversion |
| Config | `com.bank.config` | Security, CORS, beans |
| Exception | `com.bank.exception` | Global error handling |

## Frontend Structure

```
src/
├── components/    # Reusable UI components
├── pages/         # Route-level page components
├── hooks/         # Custom React hooks
├── services/      # API client and service calls
├── store/         # Redux Toolkit slices
├── types/         # TypeScript type definitions
├── utils/         # Utility functions
└── routes/        # Route definitions
```

## Data Flow

1. Frontend sends HTTP request via Axios
2. Spring Security authenticates/authorizes
3. Controller validates input (`@Valid`)
4. Service executes business logic
5. Repository persists via JPA
6. Mapper converts Entity → DTO for response

## Database Migrations

Flyway manages schema changes. Files in `src/main/resources/db/migration/`:
- Format: `V{version}__{description}.sql`
- Example: `V2__create_accounts_table.sql`
- Migrations run automatically on startup
