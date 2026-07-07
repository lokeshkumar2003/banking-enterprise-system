
# Enterprise Banking Platform – Master Development Guide

## Overview

**Goal:** Build a production-grade Enterprise Banking Platform using enterprise engineering practices.

### Tech Stack

**Frontend**
- React 19
- TypeScript
- Vite
- Tailwind CSS
- Material UI
- React Router
- Redux Toolkit
- React Query
- Axios
- React Hook Form
- Zod
- Recharts
- Framer Motion

**Backend**
- Java 21
- Spring Boot 3
- Spring Security
- Spring Data JPA
- Maven
- Flyway
- MapStruct
- Lombok

**Database**
- Supabase (PostgreSQL)

**Infrastructure**
- Redis
- Apache Kafka
- Docker
- Kubernetes
- GitHub Actions
- Prometheus
- Grafana

---

# Architecture

## Architectural Style

- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID
- Event Driven Architecture
- REST APIs
- Stateless Authentication (JWT)

## Folder Structure

```
enterprise-banking-platform/
├── bank-backend/
├── bank-frontend/
├── bank-docs/
├── infra/
├── docker/
├── kubernetes/
└── .github/workflows/
```

## High-Level Components

- React Frontend
- API Gateway
- Authentication Service
- User Service
- Customer Service
- Account Service
- Transaction Service
- Loan Service
- Notification Service
- Audit Service
- Analytics Service
- Kafka
- Redis
- Supabase PostgreSQL

## Development Rules (Apply to Every Phase)

Every phase must include:
- Functional implementation
- Responsive UI
- REST API
- Validation
- Exception handling
- Logging
- Unit tests
- Integration tests (where applicable)
- Swagger/OpenAPI updates
- README updates
- Git commits
- Docker compatibility

---

# Phase Prompts


# Phase 0 - Project Planning


## Objective
Implement the **Project Planning** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 0 - Project Planning

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 1 - Development Environment


## Objective
Implement the **Development Environment** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 1 - Development Environment

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 2 - Backend Foundation


## Objective
Implement the **Backend Foundation** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 2 - Backend Foundation

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 3 - Frontend Foundation


## Objective
Implement the **Frontend Foundation** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 3 - Frontend Foundation

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 4 - Authentication


## Objective
Implement the **Authentication** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 4 - Authentication

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 5 - Authorization (RBAC)


## Objective
Implement the **Authorization (RBAC)** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 5 - Authorization (RBAC)

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 6 - User Profile


## Objective
Implement the **User Profile** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 6 - User Profile

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 7 - Customer Management


## Objective
Implement the **Customer Management** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 7 - Customer Management

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 8 - Branch Management


## Objective
Implement the **Branch Management** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 8 - Branch Management

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 9 - Employee Management


## Objective
Implement the **Employee Management** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 9 - Employee Management

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 10 - Bank Accounts


## Objective
Implement the **Bank Accounts** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 10 - Bank Accounts

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 11 - Transactions


## Objective
Implement the **Transactions** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 11 - Transactions

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 12 - Beneficiaries


## Objective
Implement the **Beneficiaries** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 12 - Beneficiaries

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 13 - Cards


## Objective
Implement the **Cards** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 13 - Cards

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 14 - Loan Management


## Objective
Implement the **Loan Management** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 14 - Loan Management

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 15 - Fixed Deposits


## Objective
Implement the **Fixed Deposits** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 15 - Fixed Deposits

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 16 - Statements


## Objective
Implement the **Statements** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 16 - Statements

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 17 - Notifications


## Objective
Implement the **Notifications** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 17 - Notifications

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 18 - Audit Logs


## Objective
Implement the **Audit Logs** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 18 - Audit Logs

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 19 - File Storage


## Objective
Implement the **File Storage** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 19 - File Storage

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 20 - Search


## Objective
Implement the **Search** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 20 - Search

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 21 - Dashboard & Analytics


## Objective
Implement the **Dashboard & Analytics** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 21 - Dashboard & Analytics

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 22 - Reporting


## Objective
Implement the **Reporting** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 22 - Reporting

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 23 - Real-time Features


## Objective
Implement the **Real-time Features** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 23 - Real-time Features

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 24 - Redis Caching


## Objective
Implement the **Redis Caching** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 24 - Redis Caching

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 25 - Kafka Event Streaming


## Objective
Implement the **Kafka Event Streaming** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 25 - Kafka Event Streaming

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 26 - Security Hardening


## Objective
Implement the **Security Hardening** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 26 - Security Hardening

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 27 - Observability


## Objective
Implement the **Observability** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 27 - Observability

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 28 - Testing


## Objective
Implement the **Testing** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 28 - Testing

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 29 - Performance Optimization


## Objective
Implement the **Performance Optimization** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 29 - Performance Optimization

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 30 - DevOps & CI/CD


## Objective
Implement the **DevOps & CI/CD** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 30 - DevOps & CI/CD

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 31 - Cloud Deployment


## Objective
Implement the **Cloud Deployment** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 31 - Cloud Deployment

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 32 - Documentation


## Objective
Implement the **Documentation** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 32 - Documentation

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---

# Phase 33 - Production Readiness Review


## Objective
Implement the **Production Readiness Review** module as production-quality software.

## AI Prompt

```text
You are a Principal Software Engineer and Technical Architect.

Continue building the Enterprise Banking Platform.

Current Phase:
Phase 33 - Production Readiness Review

Follow these architecture rules:
- Clean Architecture
- Hexagonal Architecture
- Domain Driven Design
- SOLID Principles
- Repository Pattern
- DTO Pattern
- Builder Pattern
- Factory Pattern
- Strategy Pattern where appropriate

Backend
- Java 21
- Spring Boot 3
- Spring Security
- Supabase PostgreSQL
- Flyway
- MapStruct
- Lombok

Frontend
- React 19
- TypeScript
- Tailwind CSS
- Material UI
- React Query
- Redux Toolkit

Requirements

1. Design database changes.
2. Create entities.
3. Create DTOs.
4. Create repositories.
5. Create services.
6. Create controllers.
7. Add validation.
8. Add exception handling.
9. Add logging.
10. Generate Swagger documentation.
11. Generate unit tests.
12. Generate integration tests where applicable.
13. Build responsive UI.
14. Connect frontend with backend.
15. Ensure accessibility.
16. Ensure mobile responsiveness.
17. Add loading states.
18. Add error states.
19. Update README.
20. Suggest meaningful Git commits.

Before generating code:
- Explain architecture decisions.
- Explain folder structure.
- Explain API design.
- Explain database schema.
- Explain security implications.
- Explain trade-offs.

After implementation:
- Review the code.
- Suggest improvements.
- List technical debt.
- Verify production readiness.
```

## Deliverables

- Working feature
- Updated database
- Responsive UI
- Tests passing
- Documentation updated
- Docker compatible
- Ready for next phase

---
