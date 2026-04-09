-- Useful SQL Queries for POS Licensing System
USE pos_license;

-- ==============================================
-- VIEWING DATA
-- ==============================================

-- View all license keys with customer details
SELECT 
    k.key1 as 'License Key',
    k.key_type as 'Type',
    k.validity as 'Validity (Days)',
    k.status as 'Status',
    k.log as 'License Status',
    k.date as 'Generated Date',
    k.adate as 'Activation Date',
    c.bname as 'Customer Name',
    c.mobile as 'Contact',
    c.category as 'Category'
FROM call_logs k
LEFT JOIN customers c ON k.cid = c.cid
ORDER BY k.date DESC;

-- View available license keys by type
SELECT key_type, COUNT(*) as available_count
FROM call_logs 
WHERE status = 'Available' AND log = 'Active'
GROUP BY key_type;

-- View activated licenses in current month
SELECT 
    k.key1,
    k.key_type,
    c.bname,
    k.adate
FROM call_logs k
JOIN customers c ON k.cid = c.cid
WHERE k.status = 'Activated' 
  AND MONTH(k.adate) = MONTH(CURRENT_DATE())
  AND YEAR(k.adate) = YEAR(CURRENT_DATE())
ORDER BY k.adate DESC;

-- View customers with active licenses
SELECT 
    c.cid,
    c.bname,
    c.mobile,
    c.category,
    COUNT(k.key1) as active_licenses
FROM customers c
JOIN call_logs k ON c.cid = k.cid
WHERE k.status = 'Activated' AND k.log = 'Active'
GROUP BY c.cid, c.bname, c.mobile, c.category
ORDER BY active_licenses DESC;

-- View trial customer requests
SELECT 
    sno,
    DATE_FORMAT(dat, '%d/%m/%Y') as date,
    bname as 'Business Name',
    mobile,
    category,
    remarks
FROM customers1
ORDER BY dat DESC;

-- ==============================================
-- STATISTICS & REPORTS
-- ==============================================

-- License key generation statistics
SELECT 
    DATE_FORMAT(date, '%Y-%m') as month_year,
    key_type,
    COUNT(*) as keys_generated
FROM call_logs
GROUP BY DATE_FORMAT(date, '%Y-%m'), key_type
ORDER BY month_year DESC, key_type;

-- Revenue calculation (based on activated licenses)
SELECT 
    lt.type_name,
    COUNT(k.key1) as activated_count,
    lt.price,
    (COUNT(k.key1) * lt.price) as total_revenue
FROM license_types lt
LEFT JOIN call_logs k ON lt.type_name = k.key_type AND k.status = 'Activated'
GROUP BY lt.type_name, lt.price
ORDER BY total_revenue DESC;

-- Monthly activation report
SELECT 
    DATE_FORMAT(adate, '%Y-%m') as month,
    COUNT(*) as activations
FROM call_logs
WHERE status = 'Activated'
GROUP BY DATE_FORMAT(adate, '%Y-%m')
ORDER BY month DESC;

-- ==============================================
-- MAINTENANCE QUERIES
-- ==============================================

-- Find duplicate license keys (should not exist with UNIQUE constraint)
SELECT key1, COUNT(*) 
FROM call_logs 
GROUP BY key1 
HAVING COUNT(*) > 1;

-- Find customers without any license keys
SELECT c.*
FROM customers c
LEFT JOIN call_logs k ON c.cid = k.cid
WHERE k.cid IS NULL;

-- Find expired trial licenses (for cleanup)
SELECT *
FROM call_logs
WHERE key_type = 'Trial' 
  AND status = 'Activated'
  AND adate < DATE_SUB(CURRENT_DATE(), INTERVAL validity DAY);

-- Update license status to inactive (example)
-- UPDATE call_logs SET log = 'InActive' WHERE key1 = 'YOUR_LICENSE_KEY';

-- ==============================================
-- DATA CLEANUP
-- ==============================================

-- Remove old trial customer requests (older than 6 months)
-- DELETE FROM customers1 WHERE dat < DATE_SUB(CURRENT_DATE(), INTERVAL 6 MONTH);

-- Archive expired licenses (move to archive table - create archive table first)
-- CREATE TABLE call_logs_archive LIKE call_logs;
-- INSERT INTO call_logs_archive SELECT * FROM call_logs WHERE adate < DATE_SUB(CURRENT_DATE(), INTERVAL 2 YEAR);
-- DELETE FROM call_logs WHERE adate < DATE_SUB(CURRENT_DATE(), INTERVAL 2 YEAR);

-- ==============================================
-- USEFUL VIEWS (Optional - Create if needed)
-- ==============================================

-- Create view for active customer licenses
CREATE OR REPLACE VIEW active_customer_licenses AS
SELECT 
    c.cid,
    c.bname as customer_name,
    c.mobile,
    c.email,
    c.category,
    k.key1 as license_key,
    k.key_type,
    k.adate as activation_date,
    k.validity,
    DATE_ADD(k.adate, INTERVAL k.validity DAY) as expiry_date,
    DATEDIFF(DATE_ADD(k.adate, INTERVAL k.validity DAY), CURRENT_DATE()) as days_remaining
FROM customers c
JOIN call_logs k ON c.cid = k.cid
WHERE k.status = 'Activated' AND k.log = 'Active';

-- Create view for license key inventory
CREATE OR REPLACE VIEW license_inventory AS
SELECT 
    key_type,
    COUNT(*) as total_keys,
    SUM(CASE WHEN status = 'Available' THEN 1 ELSE 0 END) as available,
    SUM(CASE WHEN status = 'Activated' THEN 1 ELSE 0 END) as activated,
    SUM(CASE WHEN log = 'InActive' THEN 1 ELSE 0 END) as inactive
FROM call_logs
GROUP BY key_type;

-- ==============================================
-- SAMPLE QUERIES FOR APPLICATION
-- ==============================================

-- Query used in customers.java (for date range)
-- SELECT key1, key_type, validity, DATE_FORMAT(adate,'%d/%m/%Y'), cid, log 
-- FROM call_logs 
-- WHERE adate BETWEEN ? AND ? AND status='Activated' 
-- ORDER BY adate;

-- Query used in key_generation.java (check existing key)
-- SELECT key1 FROM call_logs WHERE key1 = ?;

-- Query used in key_generation.java (get max serial number)
-- SELECT MAX(sno) FROM call_logs;

-- Insert query used in key_generation.java
-- INSERT INTO call_logs VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);

-- ==============================================
-- BACKUP SCRIPT
-- ==============================================

-- To create a backup:
-- mysqldump -u root -p pos_license > pos_license_backup_YYYYMMDD.sql

-- To restore from backup:
-- mysql -u root -p pos_license < pos_license_backup_YYYYMMDD.sql

-- SELECT 'Queries loaded successfully. Check the documentation for usage.' as Status;