-- ============================================================
-- Enterprise Banking Platform — Auth / RBAC / Profile Schema
-- Local dev migration (Supabase prod already has these tables)
-- ============================================================

-- profiles (mirrors auth.users.id — id is assigned externally)
CREATE TABLE IF NOT EXISTS profiles (
    id               UUID                     NOT NULL,
    full_name        TEXT,
    avatar_url       TEXT,
    phone            VARCHAR(20),
    date_of_birth    DATE,
    bio              TEXT,
    is_deleted       BOOLEAN                  NOT NULL DEFAULT FALSE,
    version          INTEGER                  NOT NULL DEFAULT 0,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_by       UUID,
    updated_by       UUID,
    CONSTRAINT pk_profiles PRIMARY KEY (id)
);

-- roles
CREATE TABLE IF NOT EXISTS roles (
    id          UUID                     DEFAULT gen_random_uuid() NOT NULL,
    name        TEXT                     NOT NULL,
    description TEXT,
    is_deleted  BOOLEAN                  NOT NULL DEFAULT FALSE,
    version     INTEGER                  NOT NULL DEFAULT 0,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_by  UUID,
    updated_by  UUID,
    CONSTRAINT pk_roles PRIMARY KEY (id),
    CONSTRAINT uq_roles_name UNIQUE (name)
);

-- permissions
CREATE TABLE IF NOT EXISTS permissions (
    id          UUID                     DEFAULT gen_random_uuid() NOT NULL,
    name        TEXT                     NOT NULL,
    resource    TEXT,
    action      TEXT,
    description TEXT,
    is_deleted  BOOLEAN                  NOT NULL DEFAULT FALSE,
    version     INTEGER                  NOT NULL DEFAULT 0,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_by  UUID,
    updated_by  UUID,
    CONSTRAINT pk_permissions PRIMARY KEY (id),
    CONSTRAINT uq_permissions_name UNIQUE (name)
);

-- user_roles
CREATE TABLE IF NOT EXISTS user_roles (
    id         UUID                     DEFAULT gen_random_uuid() NOT NULL,
    user_id    UUID                     NOT NULL,
    role_id    UUID                     NOT NULL,
    is_deleted BOOLEAN                  NOT NULL DEFAULT FALSE,
    version    INTEGER                  NOT NULL DEFAULT 0,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    CONSTRAINT pk_user_roles PRIMARY KEY (id),
    CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES roles (id)
);

-- role_permissions
CREATE TABLE IF NOT EXISTS role_permissions (
    id            UUID                     DEFAULT gen_random_uuid() NOT NULL,
    role_id       UUID                     NOT NULL,
    permission_id UUID                     NOT NULL,
    is_deleted    BOOLEAN                  NOT NULL DEFAULT FALSE,
    version       INTEGER                  NOT NULL DEFAULT 0,
    created_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_by    UUID,
    updated_by    UUID,
    CONSTRAINT pk_role_permissions PRIMARY KEY (id),
    CONSTRAINT fk_role_permissions_role       FOREIGN KEY (role_id)       REFERENCES roles (id),
    CONSTRAINT fk_role_permissions_permission FOREIGN KEY (permission_id) REFERENCES permissions (id)
);

-- Indexes
CREATE INDEX IF NOT EXISTS idx_user_roles_user_id    ON user_roles (user_id);
CREATE INDEX IF NOT EXISTS idx_user_roles_role_id    ON user_roles (role_id);
CREATE INDEX IF NOT EXISTS idx_role_permissions_role ON role_permissions (role_id);
