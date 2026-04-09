package easy.pos.licensing;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class DatabaseUtil {

    private static final String CONFIG_FILE_NAME = "db_config.properties";
    private static final String APP_DIRECTORY_NAME = "EasyPOSLicensing";
    private static final String DEFAULT_DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String JDBC_OPTIONS = "?createDatabaseIfNotExist=true&sslMode=VERIFY_IDENTITY&useSSL=true&requireSSL=true";

    private static Properties dbProperties;
    private static String DB_URL;
    private static String DB_USERNAME;
    private static String DB_PASSWORD;
    private static String DB_DRIVER;

    static {
        loadDatabaseConfig();
    }

    private static void loadDatabaseConfig() {
        loadDatabaseConfig(false);
    }

    public static void loadDatabaseConfig() {
        loadDatabaseConfig(true);
    }

    private static void loadDatabaseConfig(boolean forceReload) {
        if (dbProperties != null && !forceReload) {
            return; // Already loaded
        }

        dbProperties = new Properties();

        try (InputStream input = DatabaseUtil.class.getClassLoader().getResourceAsStream(CONFIG_FILE_NAME)) {
            if (input != null) {
                dbProperties.load(input);
            }
        } catch (IOException e) {
            System.err.println("Error loading bundled database configuration: " + e.getMessage());
        }

        Path externalConfigPath = getExternalConfigPath();
        if (Files.exists(externalConfigPath)) {
            try (InputStream input = Files.newInputStream(externalConfigPath)) {
                dbProperties.load(input);
            } catch (IOException e) {
                System.err.println("Error loading external database configuration: " + e.getMessage());
            }
        }

        applyDatabaseProperties();
    }

    public static boolean ensureDatabaseConfigured() {
        loadDatabaseConfig();
        if (hasRequiredDatabaseConfig()) {
            return true;
        }

        return promptForDatabaseConfiguration();
    }

    public static String getConfigFilePath() {
        return getExternalConfigPath().toString();
    }

    private static void applyDatabaseProperties() {
        String host = trimToEmpty(dbProperties.getProperty("db.host"));
        String port = trimToEmpty(dbProperties.getProperty("db.port"));
        String databaseName = trimToEmpty(dbProperties.getProperty("db.name"));

        DB_USERNAME = trimToEmpty(dbProperties.getProperty("db.username"));
        DB_PASSWORD = trimToEmpty(dbProperties.getProperty("db.password"));
        DB_DRIVER = trimToEmpty(dbProperties.getProperty("db.driver"));

        if (DB_DRIVER.isEmpty()) {
            DB_DRIVER = DEFAULT_DB_DRIVER;
        }

        DB_URL = trimToEmpty(dbProperties.getProperty("db.url"));
        if (DB_URL.isEmpty() && !host.isEmpty() && !port.isEmpty() && !databaseName.isEmpty()) {
            DB_URL = buildJdbcUrl(host, port, databaseName);
        }

        dbProperties.setProperty("db.driver", DB_DRIVER);
        dbProperties.setProperty("db.url", DB_URL);
    }

    private static boolean hasRequiredDatabaseConfig() {
        return !trimToEmpty(dbProperties.getProperty("db.host")).isEmpty()
                && !trimToEmpty(dbProperties.getProperty("db.port")).isEmpty()
                && !trimToEmpty(dbProperties.getProperty("db.name")).isEmpty()
                && !DB_USERNAME.isEmpty()
                && !DB_PASSWORD.isEmpty()
                && !DB_URL.isEmpty();
    }

    private static boolean promptForDatabaseConfiguration() {
        JTextField hostField = new JTextField(trimToEmpty(dbProperties.getProperty("db.host")), 25);
        JTextField portField = new JTextField(trimToEmpty(dbProperties.getProperty("db.port", "4000")), 25);
        JTextField databaseField = new JTextField(trimToEmpty(dbProperties.getProperty("db.name")), 25);
        JTextField usernameField = new JTextField(trimToEmpty(dbProperties.getProperty("db.username")), 25);
        JPasswordField passwordField = new JPasswordField(trimToEmpty(dbProperties.getProperty("db.password")), 25);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(4, 4, 4, 4);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        addConfigRow(panel, constraints, row++, "Host", hostField);
        addConfigRow(panel, constraints, row++, "Port", portField);
        addConfigRow(panel, constraints, row++, "Database Name", databaseField);
        addConfigRow(panel, constraints, row++, "Username", usernameField);
        addConfigRow(panel, constraints, row++, "Password", passwordField);

        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.gridwidth = 2;
        panel.add(new JLabel("Config file will be saved to: " + getConfigFilePath()), constraints);

        while (true) {
            int result = JOptionPane.showConfirmDialog(
                    null,
                    panel,
                    "Database Setup",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (result != JOptionPane.OK_OPTION) {
                return false;
            }

            String host = hostField.getText().trim();
            String port = portField.getText().trim();
            String databaseName = databaseField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (host.isEmpty() || port.isEmpty() || databaseName.isEmpty() || username.isEmpty()
                    || password.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Host, port, database name, username, and password are required.",
                        "Database Setup",
                        JOptionPane.WARNING_MESSAGE);
                continue;
            }

            try {
                Integer.parseInt(port);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Port must be a valid number.",
                        "Database Setup",
                        JOptionPane.WARNING_MESSAGE);
                continue;
            }

            String jdbcUrl = buildJdbcUrl(host, port, databaseName);
            try {
                verifyConnection(jdbcUrl, username, password, DEFAULT_DB_DRIVER);
                saveDatabaseConfig(host, port, databaseName, username, password, jdbcUrl);
                loadDatabaseConfig();
                return true;
            } catch (ClassNotFoundException | SQLException ex) {
                JOptionPane.showMessageDialog(null,
                        "Could not connect with the provided settings.\n" + ex.getMessage(),
                        "Database Setup",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void addConfigRow(JPanel panel, GridBagConstraints constraints, int row, String labelText,
            Component field) {
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.gridwidth = 1;
        constraints.weightx = 0;
        panel.add(new JLabel(labelText), constraints);

        constraints.gridx = 1;
        constraints.weightx = 1;
        panel.add(field, constraints);
    }

    private static void saveDatabaseConfig(String host, String port, String databaseName, String username,
            String password, String jdbcUrl) throws SQLException {
        Path configPath = getExternalConfigPath();

        try {
            Files.createDirectories(configPath.getParent());

            Properties propertiesToSave = new Properties();
            propertiesToSave.setProperty("db.host", host);
            propertiesToSave.setProperty("db.port", port);
            propertiesToSave.setProperty("db.name", databaseName);
            propertiesToSave.setProperty("db.username", username);
            propertiesToSave.setProperty("db.password", password);
            propertiesToSave.setProperty("db.url", jdbcUrl);
            propertiesToSave.setProperty("db.driver", DEFAULT_DB_DRIVER);
            propertiesToSave.setProperty("app.name", dbProperties.getProperty("app.name", "Easy POS Licensing System"));
            propertiesToSave.setProperty("app.version", dbProperties.getProperty("app.version", "1.0"));
            propertiesToSave.setProperty("app.company", dbProperties.getProperty("app.company", "Swayam Software"));

            try (OutputStream output = Files.newOutputStream(configPath)) {
                propertiesToSave.store(output, "Database Configuration for POS Licensing System");
            }
        } catch (IOException ex) {
            throw new SQLException("Unable to save database settings to " + configPath, ex);
        }
    }

    private static Path getExternalConfigPath() {
        String appDataDirectory = System.getenv("APPDATA");
        if (appDataDirectory != null && !appDataDirectory.isBlank()) {
            return Paths.get(appDataDirectory, APP_DIRECTORY_NAME, CONFIG_FILE_NAME);
        }

        return Paths.get(System.getProperty("user.home"), ".easy-pos-licensing", CONFIG_FILE_NAME);
    }

    private static String buildJdbcUrl(String host, String port, String databaseName) {
        return "jdbc:mysql://" + host + ":" + port + "/" + databaseName + JDBC_OPTIONS;
    }

    private static String trimToEmpty(String value) {
        return value == null ? "" : value.trim();
    }

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        loadDatabaseConfig();
        try {
            Class.forName(DB_DRIVER);
            return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        } catch (SQLException e) {
            String errorMsg = "Database connection failed:\n"
                    + "URL: " + DB_URL + "\n"
                    + "Error: " + e.getMessage() + "\n\n"
                    + "Please check:\n"
                    + "1. Internet connection is available\n"
                    + "2. Database server is accessible\n"
                    + "3. Username/password are correct\n"
                    + "4. Required database tables exist\n"
                    + "5. Config file path: " + getConfigFilePath();

            JOptionPane.showMessageDialog(null, errorMsg,
                    "Database Connection Error",
                    JOptionPane.ERROR_MESSAGE);
            throw e;
        }
    }

    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Connection test failed: " + e.getMessage());
            return false;
        }
    }

    private static void verifyConnection(String jdbcUrl, String username, String password, String driver)
            throws SQLException, ClassNotFoundException {
        Class.forName(driver);
        try (Connection ignored = DriverManager.getConnection(jdbcUrl, username, password)) {
        }
    }

    public static boolean initializeDatabaseTables() {
        String[] createTableStatements = {
                "CREATE TABLE IF NOT EXISTS call_logs ("
                        + "    sno INT AUTO_INCREMENT PRIMARY KEY,"
                        + "    date DATE NOT NULL,"
                        + "    time TIME NOT NULL,"
                        + "    key1 VARCHAR(255) NOT NULL UNIQUE,"
                        + "    key_type VARCHAR(50) NOT NULL,"
                        + "    validity INT NOT NULL,"
                        + "    status ENUM('Available', 'Activated') DEFAULT 'Available',"
                        + "    cid VARCHAR(50) DEFAULT NULL,"
                        + "    eno VARCHAR(50) DEFAULT NULL,"
                        + "    adate DATE DEFAULT NULL,"
                        + "    log ENUM('Active', 'InActive') DEFAULT 'Active',"
                        + "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"
                        + "    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,"
                        + "    INDEX idx_key1 (key1),"
                        + "    INDEX idx_status (status),"
                        + "    INDEX idx_cid (cid),"
                        + "    INDEX idx_adate (adate)"
                        + ");",
                "CREATE TABLE IF NOT EXISTS customers ("
                        + "    sno INT AUTO_INCREMENT PRIMARY KEY,"
                        + "    dat DATE,"
                        + "    tim TIME,"
                        + "    version VARCHAR(50),"
                        + "    pname VARCHAR(255),"
                        + "    pdetails TEXT,"
                        + "    license VARCHAR(255),"
                        + "    ctype VARCHAR(50),"
                        + "    cid VARCHAR(50) NOT NULL UNIQUE,"
                        + "    bname VARCHAR(255),"
                        + "    category VARCHAR(50),"
                        + "    cname VARCHAR(255),"
                        + "    mobile VARCHAR(20),"
                        + "    phone VARCHAR(20),"
                        + "    email VARCHAR(100),"
                        + "    country VARCHAR(100),"
                        + "    state VARCHAR(100),"
                        + "    remarks TEXT,"
                        + "    ref VARCHAR(255),"
                        + "    rdetails TEXT,"
                        + "    expiry_date DATE"
                        + ");",
                "CREATE TABLE IF NOT EXISTS customers1 ("
                        + "    sno INT AUTO_INCREMENT PRIMARY KEY,"
                        + "    dat DATE,"
                        + "    tim TIME,"
                        + "    version VARCHAR(50),"
                        + "    pname VARCHAR(255),"
                        + "    pdetails TEXT,"
                        + "    bname VARCHAR(255),"
                        + "    category VARCHAR(50),"
                        + "    cname VARCHAR(255),"
                        + "    mobile VARCHAR(20),"
                        + "    phone VARCHAR(20),"
                        + "    email VARCHAR(100),"
                        + "    country VARCHAR(100),"
                        + "    state VARCHAR(100),"
                        + "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"
                        + "    INDEX idx_dat (dat),"
                        + "    INDEX idx_category (category),"
                        + "    INDEX idx_mobile (mobile)"
                        + ");",
                "CREATE TABLE IF NOT EXISTS license_types ("
                        + "    id INT AUTO_INCREMENT PRIMARY KEY,"
                        + "    type_name VARCHAR(50) NOT NULL UNIQUE,"
                        + "    description TEXT,"
                        + "    default_validity INT NOT NULL,"
                        + "    price DECIMAL(10,2),"
                        + "    is_active BOOLEAN DEFAULT TRUE,"
                        + "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                        + ");",
                "CREATE TABLE IF NOT EXISTS system_settings ("
                        + "    setting_key VARCHAR(100) PRIMARY KEY,"
                        + "    setting_value TEXT,"
                        + "    description TEXT,"
                        + "    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP"
                        + ");"
        };

        try (Connection conn = getConnection()) {
            for (String statement : createTableStatements) {
                try (var stmt = conn.prepareStatement(statement)) {
                    stmt.executeUpdate();
                }
            }

            try (var stmt = conn.prepareStatement(
                    "ALTER TABLE call_logs ADD CONSTRAINT fk_call_logs_cid "
                            + "FOREIGN KEY (cid) REFERENCES customers(cid) "
                            + "ON DELETE SET NULL ON UPDATE CASCADE")) {
                stmt.executeUpdate();
            } catch (SQLException e) {
                if (!e.getMessage().contains("Duplicate foreign key constraint")) {
                    System.err.println("Warning: Could not add foreign key constraint: " + e.getMessage());
                }
            }

            System.out.println("Database tables initialized successfully!");
            return true;
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error initializing database tables: " + e.getMessage());
            return false;
        }
    }

    public static String getProperty(String key) {
        return dbProperties != null ? dbProperties.getProperty(key) : null;
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
