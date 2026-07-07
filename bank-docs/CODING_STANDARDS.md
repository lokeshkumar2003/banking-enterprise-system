# Coding Standards

## Java (Backend)

### Naming
- **Packages**: lowercase, singular (`com.bank.controller`, not `controllers`)
- **Classes**: PascalCase — `AccountService`, `TransactionController`
- **Methods/variables**: camelCase — `findByAccountNumber`, `accountBalance`
- **Constants**: UPPER_SNAKE — `MAX_TRANSFER_AMOUNT`
- **DTOs**: suffix with `Request`/`Response` — `CreateAccountRequest`, `AccountResponse`
- **Entities**: no suffix — `Account`, `Transaction`
- **Mappers**: suffix with `Mapper` — `AccountMapper`
- **Repositories**: suffix with `Repository` — `AccountRepository`
- **Services**: suffix with `Service` — `AccountService`
- **Controllers**: suffix with `Controller` — `AccountController`

### Patterns
- Use Lombok `@Data`, `@Builder`, `@AllArgsConstructor` on DTOs
- Use Lombok `@Entity`, `@Getter`, `@Setter` on entities (avoid `@Data` on entities)
- Use MapStruct for all Entity ↔ DTO mappings
- Validate inputs with `@Valid` + Jakarta validation annotations
- Use `Optional` return types from repositories, never return null from services
- Use constructor injection (Lombok `@RequiredArgsConstructor`)

### REST API
- Resource URLs: plural nouns — `/api/accounts`, `/api/transactions`
- HTTP methods: GET (read), POST (create), PUT (full update), PATCH (partial update), DELETE
- Status codes: 200 (OK), 201 (Created), 204 (No Content), 400 (Bad Request), 404 (Not Found)
- Response envelope: direct resource or list, no wrapper object

## TypeScript (Frontend)

### Naming
- **Files**: kebab-case — `account-list.tsx`, `use-accounts.ts`
- **Components**: PascalCase — `AccountList`, `TransactionForm`
- **Hooks**: camelCase with `use` prefix — `useAccounts`, `useTransfer`
- **Types/Interfaces**: PascalCase — `Account`, `TransferRequest`
- **Constants**: UPPER_SNAKE — `API_BASE_URL`
- **Utilities**: camelCase — `formatCurrency`, `parseDate`

### Patterns
- Use Zod schemas for runtime validation, infer types from them
- Use React Query for server state, Redux for client-only state
- Use React Hook Form + Zod resolver for forms
- Prefer `function` declarations for components, arrow functions for callbacks
- Co-locate component-specific types in the component file
- Shared types go in `src/types/`

## Git

### Branch Naming
- `feature/{ticket}-{short-description}` — `feature/BANK-42-account-creation`
- `bugfix/{ticket}-{short-description}` — `bugfix/BANK-99-transfer-rounding`
- `hotfix/{description}` — `hotfix/fix-auth-bypass`

### Commit Messages
```
type(scope): short description

Optional body explaining why, not what.
```

Types: `feat`, `fix`, `refactor`, `test`, `docs`, `chore`, `ci`

### PR Rules
- One feature per PR
- All tests pass
- At least one approval required
