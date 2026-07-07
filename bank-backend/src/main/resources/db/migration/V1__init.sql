-- ============================================================
-- Enterprise Banking Platform — Initial Schema
-- ============================================================

-- Customers (banking domain term for app users, pre-auth)
CREATE TABLE customers (
    id            UUID                     DEFAULT gen_random_uuid() PRIMARY KEY,
    email         VARCHAR(255)             NOT NULL,
    first_name    VARCHAR(100)             NOT NULL,
    last_name     VARCHAR(100)             NOT NULL,
    phone         VARCHAR(20),
    date_of_birth DATE,
    address       TEXT,
    created_at    TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    updated_at    TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    CONSTRAINT uq_customers_email UNIQUE (email)
);

-- Accounts
CREATE TABLE accounts (
    id             UUID                     DEFAULT gen_random_uuid() PRIMARY KEY,
    customer_id    UUID                     NOT NULL,
    account_number VARCHAR(20)              NOT NULL,
    account_type   VARCHAR(20)              NOT NULL,
    status         VARCHAR(20)              NOT NULL DEFAULT 'ACTIVE',
    balance        DECIMAL(19, 4)           NOT NULL DEFAULT 0.0000,
    currency       CHAR(3)                  NOT NULL DEFAULT 'USD',
    version        BIGINT                   NOT NULL DEFAULT 0,
    created_at     TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    updated_at     TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    CONSTRAINT uq_accounts_account_number UNIQUE (account_number),
    CONSTRAINT fk_accounts_customer FOREIGN KEY (customer_id) REFERENCES customers (id),
    CONSTRAINT chk_accounts_balance CHECK (balance >= 0),
    CONSTRAINT chk_accounts_type CHECK (account_type IN ('CHECKING', 'SAVINGS')),
    CONSTRAINT chk_accounts_status CHECK (status IN ('ACTIVE', 'INACTIVE', 'CLOSED'))
);

-- Transactions (immutable ledger — no updates, no deletes)
CREATE TABLE transactions (
    id                   UUID                     DEFAULT gen_random_uuid() PRIMARY KEY,
    account_id           UUID                     NOT NULL,
    reference_account_id UUID,
    transaction_type     VARCHAR(20)              NOT NULL,
    status               VARCHAR(20)              NOT NULL DEFAULT 'COMPLETED',
    amount               DECIMAL(19, 4)           NOT NULL,
    currency             CHAR(3)                  NOT NULL DEFAULT 'USD',
    description          TEXT,
    reference_number     VARCHAR(50)              NOT NULL,
    created_at           TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    CONSTRAINT uq_transactions_reference_number UNIQUE (reference_number),
    CONSTRAINT fk_transactions_account FOREIGN KEY (account_id) REFERENCES accounts (id),
    CONSTRAINT fk_transactions_reference_account FOREIGN KEY (reference_account_id) REFERENCES accounts (id),
    CONSTRAINT chk_transactions_amount CHECK (amount > 0),
    CONSTRAINT chk_transactions_type CHECK (transaction_type IN ('DEPOSIT', 'WITHDRAWAL', 'TRANSFER_OUT', 'TRANSFER_IN')),
    CONSTRAINT chk_transactions_status CHECK (status IN ('COMPLETED', 'FAILED'))
);

-- Indexes for common query patterns
CREATE INDEX idx_accounts_customer_id ON accounts (customer_id);
CREATE INDEX idx_accounts_status ON accounts (status);
CREATE INDEX idx_transactions_account_id ON transactions (account_id);
CREATE INDEX idx_transactions_reference_account_id ON transactions (reference_account_id);
CREATE INDEX idx_transactions_created_at ON transactions (created_at DESC);
CREATE INDEX idx_transactions_type ON transactions (transaction_type);
