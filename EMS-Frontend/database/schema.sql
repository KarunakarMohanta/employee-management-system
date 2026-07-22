-- ====================================================
-- Employee Management System - Database Schema
-- ====================================================

-- Employees Table (Primary table)
CREATE TABLE IF NOT EXISTS employees (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    email VARCHAR(255),
    mobile_number VARCHAR(15),
    joining_date DATE,
    department VARCHAR(100),
    salary DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Users Table (for authentication/login)
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(200),
    email VARCHAR(255) UNIQUE,
    password VARCHAR(255),
    role VARCHAR(50) DEFAULT 'user',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Applications Table (for job applications)
CREATE TABLE IF NOT EXISTS applications (
    id BIGSERIAL PRIMARY KEY,
    job_title VARCHAR(255),
    full_name VARCHAR(200),
    email VARCHAR(255),
    phone VARCHAR(20),
    experience VARCHAR(50),
    skills TEXT,
    status VARCHAR(50) DEFAULT 'Pending',
    applied_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Sample Users (for testing)
INSERT INTO users (full_name, email, password, role) VALUES 
('Admin User', 'admin@ems.com', 'admin123', 'SUPER_ADMIN'),
('Normal User', 'user@ems.com', 'user123', 'user')
ON CONFLICT (email) DO NOTHING;

-- Sample Employees (your existing data is already there)