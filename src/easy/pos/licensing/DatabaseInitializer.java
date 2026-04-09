package easy.pos.licensing;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

/**
 * Database initializer for Easy POS Licensing System
 * Creates database tables and sets up the database structure
 */
public class DatabaseInitializer {

    public static void main(String[] args) {
        System.out.println("=== Easy POS Licensing System - Database Initializer ===");
        System.out.println();

        initializeDatabase();
    }

    /**
     * Initialize the database with required tables
     */
    public static void initializeDatabase() {
        try {
            System.out.println("Testing database connection...");
            if (!DatabaseUtil.testConnection()) {
                System.err.println("❌ Database connection failed!");
                System.err.println("Please check your internet connection and database credentials.");
                return;
            }
            System.out.println("✅ Database connection successful!");

            System.out.println("Creating database tables...");
            createTables();
            System.out.println("✅ Database initialization completed successfully!");
            System.out.println();
            System.out.println("Database is ready for use with the following tables:");
            System.out.println("- call_logs (license keys)");
            System.out.println("- customers (customer information)");
            System.out.println("- customers1 (trial customers)");
            System.out.println("- license_types (license type configurations)");
            System.out.println("- system_settings (system configuration)");

        } catch (Exception e) {
            System.err.println("❌ Database initialization failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Create all required database tables
     */
    private static void createTables() throws SQLException, ClassNotFoundException {
        String[] createTableStatements = {
                // Table for storing license keys
                "CREATE TABLE IF NOT EXISTS call_logs (" +
                        "    sno INT AUTO_INCREMENT PRIMARY KEY," +
                        "    date DATE NOT NULL," +
                        "    time TIME NOT NULL," +
                        "    key1 VARCHAR(255) NOT NULL UNIQUE," +
                        "    key_type VARCHAR(50) NOT NULL," +
                        "    validity INT NOT NULL," +
                        "    status ENUM('Available', 'Activated') DEFAULT 'Available'," +
                        "    cid VARCHAR(50) DEFAULT NULL," +
                        "    eno VARCHAR(50) DEFAULT NULL," +
                        "    adate DATE DEFAULT NULL," +
                        "    log ENUM('Active', 'InActive') DEFAULT 'Active'," +
                        "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                        "    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP," +
                        "    last VARCHAR(255) DEFAULT NULL," +
                        "    INDEX idx_key1 (key1)," +
                        "    INDEX idx_status (status)," +
                        "    INDEX idx_cid (cid)," +
                        "    INDEX idx_adate (adate)" +
                        ");",

                // Table for customers (main customer information)
                "CREATE TABLE IF NOT EXISTS customers (" +
                        "    sno INT AUTO_INCREMENT PRIMARY KEY," +
                        "    dat DATE," +
                        "    tim TIME," +
                        "    version VARCHAR(50)," +
                        "    pname VARCHAR(255)," +
                        "    pdetails TEXT," +
                        "    license VARCHAR(255)," +
                        "    ctype VARCHAR(50)," +
                        "    cid VARCHAR(50) NOT NULL UNIQUE," +
                        "    bname VARCHAR(255)," +
                        "    category VARCHAR(50)," +
                        "    cname VARCHAR(255)," +
                        "    mobile VARCHAR(20)," +
                        "    phone VARCHAR(20)," +
                        "    email VARCHAR(100)," +
                        "    country VARCHAR(100)," +
                        "    state VARCHAR(100)," +
                        "    remarks TEXT," +
                        "    ref VARCHAR(255)," +
                        "    rdetails TEXT," +
                        "    expiry_date DATE" +
                        ");",

                // Table for trial customers (temporary customer records)
                "CREATE TABLE IF NOT EXISTS customers1 (" +
                        "    sno INT AUTO_INCREMENT PRIMARY KEY," +
                        "    dat DATE," +
                        "    tim TIME," +
                        "    version VARCHAR(50)," +
                        "    pname VARCHAR(255)," +
                        "    pdetails TEXT," +
                        "    bname VARCHAR(255)," +
                        "    category VARCHAR(50)," +
                        "    cname VARCHAR(255)," +
                        "    mobile VARCHAR(20)," +
                        "    phone VARCHAR(20)," +
                        "    email VARCHAR(100)," +
                        "    country VARCHAR(100)," +
                        "    state VARCHAR(100)," +
                        "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                        "    INDEX idx_dat (dat)," +
                        "    INDEX idx_category (category)," +
                        "    INDEX idx_mobile (mobile)" +
                        ");",

                // Table for license types configuration
                "CREATE TABLE IF NOT EXISTS license_types (" +
                        "    id INT AUTO_INCREMENT PRIMARY KEY," +
                        "    type_name VARCHAR(50) NOT NULL UNIQUE," +
                        "    description TEXT," +
                        "    default_validity INT NOT NULL," +
                        "    price DECIMAL(10,2)," +
                        "    is_active BOOLEAN DEFAULT TRUE," +
                        "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                        ");",

                // Table for system settings
                "CREATE TABLE IF NOT EXISTS system_settings (" +
                        "    setting_key VARCHAR(100) PRIMARY KEY," +
                        "    setting_value TEXT," +
                        "    description TEXT," +
                        "    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP" +
                        ");"
        };

        try (Connection conn = DatabaseUtil.getConnection();
                Statement stmt = conn.createStatement()) {

            for (String sql : createTableStatements) {
                stmt.executeUpdate(sql);
                System.out.println("✓ Table created/verified");
            }

            // Insert default license types if they don't exist
            insertDefaultData(conn);
        }
    }

    /**
     * Insert default data into tables
     */
    private static void insertDefaultData(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            // Insert default license types
            String insertLicenseTypes = "INSERT IGNORE INTO license_types (type_name, description, default_validity, price) VALUES "
                    +
                    "('Standard', 'Standard POS License', 365, 999.00), " +
                    "('Premium', 'Premium POS License with Advanced Features', 365, 1999.00), " +
                    "('Trial', 'Trial License', 30, 0.00)";

            stmt.executeUpdate(insertLicenseTypes);

            // Insert default system settings
            String insertSettings = "INSERT IGNORE INTO system_settings (setting_key, setting_value, description) VALUES "
                    +
                    "('app_version', '1.0', 'Application Version'), " +
                    "('license_prefix', 'EPL-', 'License Key Prefix'), " +
                    "('max_trial_days', '30', 'Maximum Trial Period Days')";

            stmt.executeUpdate(insertSettings);

            System.out.println("✓ Default data inserted");
        }
    }
}