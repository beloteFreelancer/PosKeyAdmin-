-- Create tables for POS Licensing System
USE pos_license;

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
    last VARCHAR(255) DEFAULT NULL,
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

-- Foreign key constraints
-- Add 'last' column to call_logs if it does not exist (for upgrades)
ALTER TABLE call_logs 
ADD COLUMN IF NOT EXISTS last VARCHAR(255) DEFAULT NULL;

ALTER TABLE call_logs 
ADD CONSTRAINT fk_call_logs_cid 
FOREIGN KEY (cid) REFERENCES customers(cid) 
ON DELETE SET NULL ON UPDATE CASCADE;