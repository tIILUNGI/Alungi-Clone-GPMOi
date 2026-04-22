-- ============================================================================
-- Script: Migração de Utilizadores Existentes para Plano Individual Ativo
-- Descrição: Cria memberships INDIVIDUAL/ACTIVE para todos os utilizadores
--            que não são admins e que ainda não possuem membership ativo/pendente.
-- Database: MariaDB
-- Data: 2026-02-25
-- ============================================================================

-- Verificação antes da execução (mostra quantos utilizadores serão afetados)
SELECT COUNT(*) AS users_to_migrate
FROM users u
WHERE u.role != 'ADMIN'
  AND u.id NOT IN (
    SELECT m.user_id FROM memberships m WHERE m.status IN ('ACTIVE', 'PENDING')
  );

-- Inserção dos memberships
INSERT INTO memberships (
    id,
    user_id,
    membership_type,
    status,
    price,
    currency,
    start_date,
    end_date,
    company_name,
    company_logo_url,
    notes,
    rejection_reason,
    approved_by,
    approved_at,
    created_at,
    updated_at,
    version
)
SELECT
    UUID(),                                          -- id (UUID gerado automaticamente)
    u.id,                                            -- user_id
    'INDIVIDUAL',                                    -- membership_type
    'ACTIVE',                                        -- status (já aprovado)
    120.00,                                          -- price ($120.00 - preço do plano Individual)
    'USD',                                           -- currency
    u.created_at,                                    -- start_date = data de registo do utilizador
    DATE_ADD(u.created_at, INTERVAL 365 DAY),        -- end_date = registo + 1 ano
    NULL,                                            -- company_name (N/A para individual)
    NULL,                                            -- company_logo_url (N/A para individual)
    NULL,                                            -- notes
    NULL,                                            -- rejection_reason
    'SYSTEM',                                        -- approved_by (migração automática)
    u.created_at,                                    -- approved_at = data de registo
    u.created_at,                                    -- created_at = data de registo
    u.created_at,                                    -- updated_at = data de registo
    0                                                -- version (Hibernate optimistic locking)
FROM users u
WHERE u.role != 'ADMIN'
  AND u.id NOT IN (
    SELECT m.user_id FROM memberships m WHERE m.status IN ('ACTIVE', 'PENDING')
  );

-- Verificação após a execução
SELECT
    COUNT(*) AS total_migrated,
    MIN(m.start_date) AS earliest_start,
    MAX(m.end_date) AS latest_end
FROM memberships m
WHERE m.approved_by = 'SYSTEM'
  AND m.membership_type = 'INDIVIDUAL';
