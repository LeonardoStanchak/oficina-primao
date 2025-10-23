-- ==========================================================
-- TorqueFlow Mechanic - Flyway Migration V1
-- Criação de schema inicial do sistema de tuning automotivo
-- ==========================================================

CREATE SCHEMA IF NOT EXISTS public;

-- ==========================================================
-- 1️⃣ TABLE: vehicle
-- ==========================================================
CREATE TABLE IF NOT EXISTS vehicle (
    id BIGSERIAL PRIMARY KEY,
    vin VARCHAR(50) NOT NULL UNIQUE,
    modelo VARCHAR(100),
    ano INTEGER,
    cliente_id VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_vehicle_vin ON vehicle(vin);
CREATE INDEX IF NOT EXISTS idx_vehicle_cliente ON vehicle(cliente_id);

-- ==========================================================
-- 2️⃣ TABLE: catalog_item
-- ==========================================================
CREATE TABLE IF NOT EXISTS catalog_item (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(200) NOT NULL,
    applicable_type VARCHAR(50),
    base_price NUMERIC(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_catalog_code ON catalog_item(code);
CREATE INDEX IF NOT EXISTS idx_catalog_type ON catalog_item(applicable_type);

-- ==========================================================
-- 3️⃣ TABLE: tuning_job
-- ==========================================================
CREATE TABLE IF NOT EXISTS tuning_job (
    id BIGSERIAL PRIMARY KEY,
    vehicle_id BIGINT NOT NULL,
    catalog_item_id BIGINT NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    scheduled_at TIMESTAMP,
    started_at TIMESTAMP,
    finished_at TIMESTAMP,
    notes TEXT,
    process_instance_id VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_tuning_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicle(id) ON DELETE CASCADE,
    CONSTRAINT fk_tuning_catalog FOREIGN KEY (catalog_item_id) REFERENCES catalog_item(id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_tuning_process ON tuning_job(process_instance_id);
CREATE INDEX IF NOT EXISTS idx_tuning_status ON tuning_job(status);

-- ==========================================================
-- 4️⃣ SEED DATA: catálogo inicial
-- ==========================================================
INSERT INTO catalog_item (code, description, applicable_type, base_price)
VALUES
    ('ECU-STAGE1', 'Reprogramação ECU Stage 1', 'SPORT', 2499.90),
    ('ECU-STAGE2', 'Reprogramação ECU Stage 2 (turbo upgrade)', 'SPORT', 3799.90),
    ('FILTER-RACE', 'Filtro esportivo K&N / BMC', 'SEDAN', 599.00),
    ('SUSP-PRO', 'Suspensão esportiva ajustável', 'SUV', 2899.00)
ON CONFLICT (code) DO NOTHING;

-- ==========================================================
-- 5️⃣ SEED DATA: veículos demo
-- ==========================================================
INSERT INTO vehicle (vin, modelo, ano, cliente_id)
VALUES
    ('1HGCM82633A004352', 'Honda Civic Si', 2020, 'cliente001'),
    ('9BWZZZ377VT004567', 'Volkswagen Golf GTI', 2019, 'cliente002'),
    ('WDBUF56X38B304789', 'Mercedes-Benz C200', 2016, 'cliente003')
ON CONFLICT (vin) DO NOTHING;

-- ==========================================================
-- ✅ Done
-- ==========================================================
