-- ============================================================
-- Phase 7 — Customer Management (extended)
-- Phase 8 — Branch Management
-- Phase 9 — Employee Management
-- ============================================================

-- ── Phase 7: Extend customers ──────────────────────────────
ALTER TABLE customers
    ADD COLUMN IF NOT EXISTS national_id    VARCHAR(50),
    ADD COLUMN IF NOT EXISTS customer_type  VARCHAR(20) NOT NULL DEFAULT 'INDIVIDUAL',
    ADD COLUMN IF NOT EXISTS kyc_status     VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    ADD COLUMN IF NOT EXISTS segment        VARCHAR(50),
    ADD COLUMN IF NOT EXISTS is_active      BOOLEAN     NOT NULL DEFAULT TRUE,
    ADD COLUMN IF NOT EXISTS version        BIGINT      NOT NULL DEFAULT 0;

ALTER TABLE customers
    ADD CONSTRAINT chk_customers_type   CHECK (customer_type IN ('INDIVIDUAL', 'CORPORATE')),
    ADD CONSTRAINT chk_customers_kyc    CHECK (kyc_status    IN ('PENDING', 'VERIFIED', 'REJECTED'));

CREATE UNIQUE INDEX IF NOT EXISTS idx_customers_national_id
    ON customers (national_id) WHERE national_id IS NOT NULL;
CREATE INDEX IF NOT EXISTS idx_customers_type       ON customers (customer_type);
CREATE INDEX IF NOT EXISTS idx_customers_kyc        ON customers (kyc_status);
CREATE INDEX IF NOT EXISTS idx_customers_is_active  ON customers (is_active);

-- ── Customer contacts ─────────────────────────────────────
CREATE TABLE customer_contacts (
    id           UUID         DEFAULT gen_random_uuid() PRIMARY KEY,
    customer_id  UUID         NOT NULL,
    contact_type VARCHAR(20)  NOT NULL,
    value        VARCHAR(255) NOT NULL,
    is_primary   BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at   TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    updated_at   TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    CONSTRAINT fk_contacts_customer FOREIGN KEY (customer_id) REFERENCES customers (id) ON DELETE CASCADE,
    CONSTRAINT chk_contact_type CHECK (contact_type IN ('PHONE', 'EMAIL', 'WHATSAPP', 'FAX'))
);
CREATE INDEX idx_contacts_customer_id ON customer_contacts (customer_id);

-- ── Customer addresses ────────────────────────────────────
CREATE TABLE customer_addresses (
    id           UUID        DEFAULT gen_random_uuid() PRIMARY KEY,
    customer_id  UUID        NOT NULL,
    address_type VARCHAR(20) NOT NULL DEFAULT 'HOME',
    street       VARCHAR(255) NOT NULL,
    city         VARCHAR(100) NOT NULL,
    state        VARCHAR(100),
    postal_code  VARCHAR(20),
    country      CHAR(2)     NOT NULL DEFAULT 'US',
    is_primary   BOOLEAN     NOT NULL DEFAULT FALSE,
    created_at   TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    updated_at   TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    CONSTRAINT fk_addresses_customer FOREIGN KEY (customer_id) REFERENCES customers (id) ON DELETE CASCADE,
    CONSTRAINT chk_address_type CHECK (address_type IN ('HOME', 'WORK', 'MAILING'))
);
CREATE INDEX idx_addresses_customer_id ON customer_addresses (customer_id);

-- ── Customer documents ────────────────────────────────────
CREATE TABLE customer_documents (
    id              UUID        DEFAULT gen_random_uuid() PRIMARY KEY,
    customer_id     UUID        NOT NULL,
    document_type   VARCHAR(30) NOT NULL,
    document_number VARCHAR(100),
    file_name       VARCHAR(255),
    doc_status      VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    expires_at      DATE,
    created_at      TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    updated_at      TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    CONSTRAINT fk_docs_customer FOREIGN KEY (customer_id) REFERENCES customers (id) ON DELETE CASCADE,
    CONSTRAINT chk_doc_type   CHECK (document_type IN ('PASSPORT', 'NATIONAL_ID', 'DRIVING_LICENSE', 'UTILITY_BILL')),
    CONSTRAINT chk_doc_status CHECK (doc_status    IN ('PENDING', 'VERIFIED', 'REJECTED', 'EXPIRED'))
);
CREATE INDEX idx_documents_customer_id ON customer_documents (customer_id);

-- ── Phase 8: Branches ─────────────────────────────────────
CREATE TABLE branches (
    id          UUID         DEFAULT gen_random_uuid() PRIMARY KEY,
    code        VARCHAR(20)  NOT NULL,
    name        VARCHAR(100) NOT NULL,
    branch_type VARCHAR(20)  NOT NULL DEFAULT 'BRANCH',
    street      VARCHAR(255),
    city        VARCHAR(100),
    state       VARCHAR(100),
    postal_code VARCHAR(20),
    country     CHAR(2)      NOT NULL DEFAULT 'US',
    phone       VARCHAR(20),
    email       VARCHAR(255),
    manager_id  UUID,
    is_active   BOOLEAN      NOT NULL DEFAULT TRUE,
    version     BIGINT       NOT NULL DEFAULT 0,
    created_at  TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    updated_at  TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    CONSTRAINT uq_branches_code  UNIQUE (code),
    CONSTRAINT chk_branch_type   CHECK (branch_type IN ('BRANCH', 'HQ', 'DIGITAL'))
);
CREATE INDEX idx_branches_is_active ON branches (is_active);
CREATE INDEX idx_branches_city      ON branches (city);

-- ── Phase 9: Employees ────────────────────────────────────
CREATE TABLE employees (
    id            UUID         DEFAULT gen_random_uuid() PRIMARY KEY,
    employee_code VARCHAR(20)  NOT NULL,
    first_name    VARCHAR(100) NOT NULL,
    last_name     VARCHAR(100) NOT NULL,
    email         VARCHAR(255) NOT NULL,
    phone         VARCHAR(20),
    position      VARCHAR(100),
    department    VARCHAR(100),
    branch_id     UUID,
    user_id       UUID,
    hire_date     DATE,
    emp_status    VARCHAR(20)  NOT NULL DEFAULT 'ACTIVE',
    version       BIGINT       NOT NULL DEFAULT 0,
    created_at    TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    updated_at    TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL,
    CONSTRAINT uq_employees_code  UNIQUE (employee_code),
    CONSTRAINT uq_employees_email UNIQUE (email),
    CONSTRAINT fk_employees_branch FOREIGN KEY (branch_id) REFERENCES branches (id),
    CONSTRAINT chk_emp_status CHECK (emp_status IN ('ACTIVE', 'INACTIVE', 'TERMINATED'))
);
CREATE INDEX idx_employees_branch_id  ON employees (branch_id);
CREATE INDEX idx_employees_status     ON employees (emp_status);
CREATE INDEX idx_employees_department ON employees (department);

-- Circular FK: branches.manager_id → employees (deferred to avoid insert-order issues)
ALTER TABLE branches
    ADD CONSTRAINT fk_branches_manager
        FOREIGN KEY (manager_id) REFERENCES employees (id)
        DEFERRABLE INITIALLY DEFERRED;
