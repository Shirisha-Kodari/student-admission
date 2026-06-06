-- ══════════════════════════════════════════════════════════════════
--  DevSecOps.CloudnAI — Student Admission Schema
--  Loaded automatically by Spring Boot on application startup
--  Database: admission_db
-- ══════════════════════════════════════════════════════════════════

-- Create the database (also handled by JDBC URL param above)
CREATE DATABASE IF NOT EXISTS admission_db;
USE admission_db;

-- ── Students Table ─────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS students (
    id             BIGINT        AUTO_INCREMENT PRIMARY KEY,
    name           VARCHAR(150)  NOT NULL,
    email          VARCHAR(200)  NOT NULL UNIQUE,
    phone          VARCHAR(20)   NOT NULL,
    address        VARCHAR(500)  NOT NULL,
    registered_at  DATETIME      DEFAULT CURRENT_TIMESTAMP
);

-- ── MySQL User for the App ─────────────────────────────────────────
-- (Run this as root if you want a dedicated app user)
-- CREATE USER IF NOT EXISTS 'admission'@'%' IDENTIFIED BY 'AdmissionApp@1';
-- GRANT ALL PRIVILEGES ON admission_db.* TO 'admission'@'%';
-- FLUSH PRIVILEGES;
