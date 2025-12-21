-- V1__init.sql
-- Initial schema for Decoration backend

-- enable pgcrypto for gen_random_uuid()
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- users table
CREATE TABLE IF NOT EXISTS users (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  name TEXT,
  email TEXT UNIQUE NOT NULL,
  password_hash TEXT NOT NULL,
  phone TEXT,
  role TEXT NOT NULL,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

-- decorators (vendor) table
CREATE TABLE IF NOT EXISTS decorators (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  user_id UUID UNIQUE REFERENCES users(id),
  company_name TEXT,
  about TEXT,
  location_city TEXT,
  rating NUMERIC(2,1) DEFAULT 0,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

-- packages offered by decorators
CREATE TABLE IF NOT EXISTS packages (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  decorator_id UUID REFERENCES decorators(id),
  title TEXT NOT NULL,
  description TEXT,
  price_cents BIGINT NOT NULL,
  min_capacity INT,
  max_capacity INT,
  duration_hours INT,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now(),
  active BOOLEAN DEFAULT true
);

-- package images (store S3 keys)
CREATE TABLE IF NOT EXISTS package_images (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  package_id UUID REFERENCES packages(id),
  s3_key TEXT NOT NULL,
  is_cover BOOLEAN DEFAULT false,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

CREATE TABLE service_providers (
  id UUID PRIMARY KEY,
  name VARCHAR(200) NOT NULL,
  phone VARCHAR(30) NOT NULL UNIQUE,
  service_type VARCHAR(100) NOT NULL,
  city VARCHAR(100),
  description TEXT,
  email VARCHAR(200),
  verified BOOLEAN DEFAULT FALSE,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

CREATE INDEX idx_service_type ON service_providers (service_type);
CREATE INDEX idx_city ON service_providers (city);
