-- ============================================================================
-- Migration: Membership System
-- Database: MariaDB
-- Date: 2026-02-24
-- Description: Adds membership support (table + columns on users/certifications)
-- 
-- SAFE for production: uses IF NOT EXISTS / IF NOT EXISTS checks
-- Run this BEFORE deploying the new backend version
-- ============================================================================

-- 1. Add membership_type column to users table
-- Default NONE so existing users are unaffected
ALTER TABLE users
    ADD COLUMN IF NOT EXISTS membership_type VARCHAR(50) NOT NULL DEFAULT 'NONE';

-- 2. Add member pricing columns to certifications table
-- Nullable so existing certifications keep working without member prices
ALTER TABLE certifications
    ADD COLUMN IF NOT EXISTS member_exam_only_price DECIMAL(10,2) DEFAULT NULL;

ALTER TABLE certifications
    ADD COLUMN IF NOT EXISTS member_exam_with_training_price DECIMAL(10,2) DEFAULT NULL;

-- 3. Create memberships table
CREATE TABLE IF NOT EXISTS memberships (
    id              VARCHAR(255)    NOT NULL,
    user_id         VARCHAR(255)    NOT NULL,
    membership_type VARCHAR(50)     NOT NULL,
    status          VARCHAR(50)     NOT NULL,
    price           DECIMAL(10,2)   NOT NULL,
    currency        VARCHAR(3)      NOT NULL DEFAULT 'USD',
    start_date      DATETIME(6)     DEFAULT NULL,
    end_date        DATETIME(6)     DEFAULT NULL,
    company_name    VARCHAR(200)    DEFAULT NULL,
    company_logo_url VARCHAR(500)   DEFAULT NULL,
    notes           TEXT            DEFAULT NULL,
    rejection_reason TEXT           DEFAULT NULL,
    approved_by     VARCHAR(255)    DEFAULT NULL,
    approved_at     DATETIME(6)     DEFAULT NULL,
    created_at      DATETIME(6)     NOT NULL,
    updated_at      DATETIME(6)     DEFAULT NULL,
    version         BIGINT          DEFAULT 0,
    PRIMARY KEY (id),
    CONSTRAINT fk_membership_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 4. Create indexes for performance
CREATE INDEX IF NOT EXISTS idx_membership_user       ON memberships(user_id);
CREATE INDEX IF NOT EXISTS idx_membership_status     ON memberships(status);
CREATE INDEX IF NOT EXISTS idx_membership_type       ON memberships(membership_type);
CREATE INDEX IF NOT EXISTS idx_membership_end_date   ON memberships(end_date);
CREATE INDEX IF NOT EXISTS idx_membership_created_at ON memberships(created_at);

-- ============================================================================
-- Verification queries (optional — run manually to confirm)
-- ============================================================================
-- SELECT COLUMN_NAME, COLUMN_TYPE, IS_NULLABLE, COLUMN_DEFAULT
--   FROM INFORMATION_SCHEMA.COLUMNS
--  WHERE TABLE_NAME = 'users' AND COLUMN_NAME = 'membership_type';
--
-- SELECT COLUMN_NAME, COLUMN_TYPE, IS_NULLABLE
--   FROM INFORMATION_SCHEMA.COLUMNS
--  WHERE TABLE_NAME = 'certifications' AND COLUMN_NAME LIKE 'member_%';
--
-- SHOW CREATE TABLE memberships;
-- ============================================================================
