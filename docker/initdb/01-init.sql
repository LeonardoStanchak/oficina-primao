-- docker/initdb/01-init.sql
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Opcional: garantir o usuário/DB (o entrypoint já cria, mas deixo idempotente)
DO $$
BEGIN
   IF NOT EXISTS (SELECT FROM pg_catalog.pg_roles WHERE rolname = 'torqueflow') THEN
      CREATE ROLE torqueflow LOGIN PASSWORD 'torqueflow';
   END IF;
END$$;

CREATE DATABASE torqueflow OWNER torqueflow;

GRANT ALL PRIVILEGES ON DATABASE torqueflow TO torqueflow;
