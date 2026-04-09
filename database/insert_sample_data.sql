-- Insert sample data for POS Licensing System
USE pos_license;

-- Insert sample license types
INSERT INTO license_types (type_name, description, default_validity, price, is_active) VALUES
('Basic', 'Basic POS License with essential features', 365, 999.00, TRUE),
('Professional', 'Professional POS License with advanced features', 365, 1999.00, TRUE),
('Enterprise', 'Enterprise POS License with all features', 365, 4999.00, TRUE),
('Trial', 'Trial version for testing purposes', 30, 0.00, TRUE);

-- Insert sample customers
INSERT INTO customers (cid, bname, mobile, category, address, email) VALUES
('CUST001', 'ABC Electronics Store', '9876543210', 'Electronics', '123 Main Street, Delhi', 'abc@electronics.com'),
('CUST002', 'XYZ Fashion Boutique', '8765432109', 'Fashion', '456 Park Avenue, Mumbai', 'info@xyzfashion.com'),
('CUST003', 'Quick Mart Grocery', '7654321098', 'Grocery', '789 Market Road, Bangalore', 'contact@quickmart.com');

-- Insert sample trial customers
INSERT INTO customers1 (dat, category, bname, mobile, email, address, remarks) VALUES
('2024-01-15', 'Electronics', 'Demo Electronics', '9999888877', 'demo@electronics.com', 'Demo Address 1', 'Trial customer'),
('2024-01-16', 'Fashion', 'Test Fashion Store', '8888777766', 'test@fashion.com', 'Demo Address 2', 'Demo request'),
('2024-01-17', 'Grocery', 'Sample Grocery', '7777666655', 'sample@grocery.com', 'Demo Address 3', 'Interested in trial');

-- Insert sample license keys
INSERT INTO call_logs (date, time, key1, key_type, validity, status, cid, adate, log, last) VALUES
('2024-01-01', '10:00:00', 'ABC123-DEF456-GHI789-JKL012', 'Professional', 365, 'Activated', 'CUST001', '2024-01-01', 'Active', NULL),
('2024-01-02', '11:30:00', 'MNO345-PQR678-STU901-VWX234', 'Basic', 365, 'Activated', 'CUST002', '2024-01-02', 'Active', NULL),
('2024-01-03', '14:15:00', 'YZA567-BCD890-EFG123-HIJ456', 'Enterprise', 365, 'Activated', 'CUST003', '2024-01-03', 'Active', NULL),
('2024-01-04', '09:45:00', 'KLM789-NOP012-QRS345-TUV678', 'Trial', 30, 'Available', NULL, NULL, 'Active', NULL),
('2024-01-05', '16:20:00', 'WXY901-ZAB234-CDE567-FGH890', 'Basic', 365, 'Available', NULL, NULL, 'Active', NULL);

-- Insert system settings
INSERT INTO system_settings (setting_key, setting_value, description) VALUES
('company_name', 'Easy POS Licensing System', 'Company name for the application'),
('company_address', '123 Business Street, Tech City', 'Company address'),
('company_phone', '+91-9876543210', 'Company contact number'),
('company_email', 'support@easypos.com', 'Company email address'),
('license_prefix', 'EPOS', 'Prefix for generated license keys'),
('default_validity_days', '365', 'Default validity period in days'),
('trial_validity_days', '30', 'Trial period validity in days');