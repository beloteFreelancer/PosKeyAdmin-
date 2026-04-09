-- Complete database initialization script for POS Licensing System
-- Run this script to create and initialize the pos_license database

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS pos_license;
USE pos_license;

-- Set character set and collation
ALTER DATABASE pos_license CHARACTER SET utf8 COLLATE utf8_unicode_ci;

-- Step 2: Create tables
-- Table for storing license keys
CREATE TABLE IF NOT EXISTS call_logs (
    sno INT AUTO_INCREMENT PRIMARY KEY,
    date DATE NOT NULL,
    time TIME NOT NULL,
    key1 VARCHAR(255) NOT NULL UNIQUE,
    key_type VARCHAR(50) NOT NULL,
    validity INT NOT NULL,
    status ENUM('Available', 'Activated') DEFAULT 'Available',
    cid VARCHAR(50) DEFAULT NULL,
    eno VARCHAR(50) DEFAULT NULL,
    adate DATE DEFAULT NULL,
    log ENUM('Active', 'InActive') DEFAULT 'Active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_key1 (key1),
    INDEX idx_status (status), 
    INDEX idx_cid (cid),
    INDEX idx_adate (adate)
);

-- Table for customers (main customer information)
CREATE TABLE IF NOT EXISTS customers (
    sno INT AUTO_INCREMENT PRIMARY KEY,
    dat DATE,
    tim TIME,
    version VARCHAR(50),
    pname VARCHAR(255),
    pdetails TEXT,
    license VARCHAR(255),
    ctype VARCHAR(50),
    cid VARCHAR(50) NOT NULL UNIQUE,
    bname VARCHAR(255),
    category VARCHAR(50),
    cname VARCHAR(255),
    mobile VARCHAR(20),
    phone VARCHAR(20),
    email VARCHAR(100),
    country VARCHAR(100),
    state VARCHAR(100),
    remarks TEXT,
    ref VARCHAR(255),
    rdetails TEXT,
    expiry_date DATE
);

-- Table for trial customers (temporary customer records)
CREATE TABLE IF NOT EXISTS customers1 (
    sno INT AUTO_INCREMENT PRIMARY KEY,
    dat DATE,
    tim TIME,
    version VARCHAR(50),
    pname VARCHAR(255),
    pdetails TEXT,
    bname VARCHAR(255),
    category VARCHAR(50),
    cname VARCHAR(255),
    mobile VARCHAR(20),
    phone VARCHAR(20),
    email VARCHAR(100),
    country VARCHAR(100),
    state VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_dat (dat),
    INDEX idx_category (category),
    INDEX idx_mobile (mobile)
);

-- Table for license types configuration
CREATE TABLE IF NOT EXISTS license_types (
    id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    default_validity INT NOT NULL,
    price DECIMAL(10,2),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table for system settings
CREATE TABLE IF NOT EXISTS system_settings (
    setting_key VARCHAR(100) PRIMARY KEY,
    setting_value TEXT,
    description TEXT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Add foreign key constraints
ALTER TABLE call_logs 
ADD CONSTRAINT fk_call_logs_cid 
FOREIGN KEY (cid) REFERENCES customers(cid) 
ON DELETE SET NULL ON UPDATE CASCADE;

-- Step 3: Insert initial data
-- Insert sample license types
INSERT INTO license_types (type_name, description, default_validity, price, is_active) VALUES
('Basic', 'Basic POS License with essential features', 365, 999.00, TRUE),
('Professional', 'Professional POS License with advanced features', 365, 1999.00, TRUE),
('Enterprise', 'Enterprise POS License with all features', 365, 4999.00, TRUE),
('Trial', 'Trial version for testing purposes', 30, 0.00, TRUE);

-- Insert sample customers
INSERT INTO customers (cid, bname, category, cname, mobile, phone, email, country, state) VALUES
('CUST001', 'ABC Electronics Store', 'Electronics', 'Rajesh Kumar', '9876543210', '0111234567', 'abc@electronics.com', 'India', 'Delhi'),
('CUST002', 'XYZ Fashion Boutique', 'Fashion', 'Priya Sharma', '8765432109', '0229876543', 'info@xyzfashion.com', 'India', 'Maharashtra'),
('CUST003', 'Quick Mart Grocery', 'Grocery', 'Amit Patel', '7654321098', '0805551234', 'contact@quickmart.com', 'India', 'Karnataka');

-- Insert system settings
INSERT INTO system_settings (setting_key, setting_value, description) VALUES
('company_name', 'Easy POS Licensing System', 'Company name for the application'),
('company_address', '123 Business Street, Tech City', 'Company address'),
('company_phone', '+91-9876543210', 'Company contact number'),
('company_email', 'support@easypos.com', 'Company email address'),
('license_prefix', 'EPOS', 'Prefix for generated license keys'),
('default_validity_days', '365', 'Default validity period in days'),
('trial_validity_days', '30', 'Trial period validity in days');

-- Display completion message
SELECT 'Database pos_license has been successfully initialized!' as status;