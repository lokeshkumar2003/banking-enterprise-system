# Git Workflow

## Branch Strategy

```
main (production)
 └── develop (integration)
      ├── feature/BANK-42-account-creation
      ├── feature/BANK-43-transfer-service
      └── bugfix/BANK-99-fix-rounding
```

## Flow

1. Create branch from `develop`: `git checkout -b feature/BANK-42-desc develop`
2. Commit with conventional messages: `feat(accounts): add account creation endpoint`
3. Push and open PR against `develop`
4. Review + CI must pass
5. Squash merge into `develop`
6. Release: merge `develop` → `main`, tag with semver

## Protected Branches

| Branch | Rules |
|--------|-------|
| `main` | No direct push. PR required. CI must pass. |
| `develop` | No direct push. PR required. 1 approval. |

## Hotfixes

1. Branch from `main`: `git checkout -b hotfix/desc main`
2. Fix, test, PR against `main`
3. After merge, cherry-pick or merge back into `develop`
