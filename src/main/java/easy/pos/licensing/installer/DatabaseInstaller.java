package easy.pos.licensing.installer;

import com.formdev.flatlaf.FlatLightLaf;
import easy.pos.licensing.DatabaseUtil;
import easy.pos.licensing.DatabaseInitializer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Easy POS Licensing System Installer
 * First-time setup wizard for database configuration
 */
public class DatabaseInstaller extends JFrame {
    private static final String TITLE = "Easy POS Licensing System - First Time Setup";
    private static final String VERSION = "v1.0.0";
    
    private JTextField hostField;
    private JTextField portField;
    private JTextField databaseNameField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox sslEnabledField;
    private JTextArea infoArea;
    private JButton testConnectionButton;
    private JButton installButton;
    private JButton exitButton;
    
    private JProgressBar progressBar;
    private JLabel statusLabel;
    
    public DatabaseInstaller() {
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle(TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Set application icon
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.png"));
            setIconImage(icon.getImage());
        } catch (Exception e) {
            // Icon not found, use default
        }
        
        createComponents();
        layoutComponents();
        setupEventHandlers();
        
        // Pre-fill with default values
        loadDefaultValues();
    }
    
    private void createComponents() {
        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Easy POS Licensing System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel versionLabel = new JLabel(VERSION + " - Database Setup");
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        versionLabel.setForeground(Color.WHITE);
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(versionLabel, BorderLayout.SOUTH);
        
        // Input fields
        hostField = new JTextField(25);
        portField = new JTextField(25);
        databaseNameField = new JTextField(25);
        usernameField = new JTextField(25);
        passwordField = new JPasswordField(25);
        sslEnabledField = new JCheckBox("Enable SSL/TLS Connection");
        sslEnabledField.setSelected(true);
        
        // Info area
        infoArea = new JTextArea(8, 50);
        infoArea.setEditable(false);
        infoArea.setBackground(new Color(245, 245, 245));
        infoArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        infoArea.setText("Welcome to Easy POS Licensing System Setup!\n\n" +
                        "This wizard will help you configure your database connection.\n\n" +
                        "Supported databases:\n" +
                        "• MySQL 5.7+\n" +
                        "• MariaDB 10.2+\n" +
                        "• TiDB Cloud (recommended)\n\n" +
                        "Please enter your database connection details below.");
        
        // Buttons
        testConnectionButton = new JButton("Test Connection");
        testConnectionButton.setBackground(new Color(0, 123, 255));
        testConnectionButton.setForeground(Color.WHITE);
        testConnectionButton.setFocusPainted(false);
        
        installButton = new JButton("Install & Setup Database");
        installButton.setBackground(new Color(40, 167, 69));
        installButton.setForeground(Color.WHITE);
        installButton.setFocusPainted(false);
        installButton.setEnabled(false);
        
        exitButton = new JButton("Exit");
        exitButton.setBackground(new Color(220, 53, 69));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        
        // Progress components
        progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        statusLabel = new JLabel("Ready to configure database.");
        
        add(headerPanel, BorderLayout.NORTH);
    }
    
    private void layoutComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        // Database configuration form
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        int row = 0;
        
        // Host
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Database Host:"), gbc);
        gbc.gridx = 1;
        formPanel.add(hostField, gbc);
        
        row++;
        
        // Port
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Port:"), gbc);
        gbc.gridx = 1;
        formPanel.add(portField, gbc);
        
        row++;
        
        // Database Name
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Database Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(databaseNameField, gbc);
        
        row++;
        
        // Username
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        formPanel.add(usernameField, gbc);
        
        row++;
        
        // Password
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        formPanel.add(passwordField, gbc);
        
        row++;
        
        // SSL Option
        gbc.gridx = 0; gbc.gridy = row;
        gbc.gridwidth = 2;
        formPanel.add(sslEnabledField, gbc);
        gbc.gridwidth = 1;
        
        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        
        // Info panel
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder("Setup Information"));
        infoPanel.add(new JScrollPane(infoArea), BorderLayout.CENTER);
        mainPanel.add(infoPanel);
        
        mainPanel.add(Box.createVerticalStrut(20));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(testConnectionButton);
        buttonPanel.add(installButton);
        buttonPanel.add(exitButton);
        mainPanel.add(buttonPanel);
        
        mainPanel.add(Box.createVerticalStrut(10));
        
        // Progress panel
        JPanel progressPanel = new JPanel(new BorderLayout(10, 10));
        progressPanel.add(statusLabel, BorderLayout.NORTH);
        progressPanel.add(progressBar, BorderLayout.CENTER);
        mainPanel.add(progressPanel);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        testConnectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                testDatabaseConnection();
            }
        });
        
        installButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performInstallation();
            }
        });
        
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int response = JOptionPane.showConfirmDialog(
                    DatabaseInstaller.this,
                    "Are you sure you want to exit without completing setup?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                
                if (response == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }
    
    private void loadDefaultValues() {
        // Pre-fill with TiDB Cloud settings (most common)
        hostField.setText("gateway01.ap-southeast-1.prod.aws.tidbcloud.com");
        portField.setText("4000");
        databaseNameField.setText("pos_license");
        usernameField.setText("");
        passwordField.setText("");
        sslEnabledField.setSelected(true);
    }
    
    private void testDatabaseConnection() {
        if (!validateInputs()) {
            return;
        }
        
        SwingWorker<Boolean, String> worker = new SwingWorker<Boolean, String>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                publish("Testing database connection...");
                progressBar.setIndeterminate(true);
                testConnectionButton.setEnabled(false);
                
                // Save temporary configuration
                saveDatabaseConfiguration();
                
                // Test connection using DatabaseUtil
                DatabaseUtil.loadDatabaseConfig(true);
                boolean success = DatabaseUtil.testConnection();
                
                return success;
            }
            
            @Override
            protected void process(java.util.List<String> chunks) {
                for (String message : chunks) {
                    statusLabel.setText(message);
                    infoArea.append("\n" + message);
                }
            }
            
            @Override
            protected void done() {
                try {
                    boolean success = get();
                    progressBar.setIndeterminate(false);
                    progressBar.setValue(success ? 100 : 0);
                    testConnectionButton.setEnabled(true);
                    
                    if (success) {
                        statusLabel.setText("✅ Connection successful! Ready for installation.");
                        infoArea.append("\n✅ Database connection test passed!");
                        infoArea.append("\nClick 'Install & Setup Database' to continue.");
                        installButton.setEnabled(true);
                        
                        JOptionPane.showMessageDialog(
                            DatabaseInstaller.this,
                            "Database connection successful!\nYou can now proceed with installation.",
                            "Connection Test Passed",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                    } else {
                        statusLabel.setText("❌ Connection failed. Please check your settings.");
                        infoArea.append("\n❌ Connection test failed!");
                        infoArea.append("\nPlease verify your database credentials and try again.");
                        installButton.setEnabled(false);
                        
                        JOptionPane.showMessageDialog(
                            DatabaseInstaller.this,
                            "Database connection failed!\nPlease check your settings and try again.",
                            "Connection Test Failed",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (Exception ex) {
                    statusLabel.setText("❌ Error during connection test.");
                    infoArea.append("\n❌ Error: " + ex.getMessage());
                    installButton.setEnabled(false);
                    testConnectionButton.setEnabled(true);
                    progressBar.setIndeterminate(false);
                }
                
                infoArea.setCaretPosition(infoArea.getDocument().getLength());
            }
        };
        
        worker.execute();
    }
    
    private void performInstallation() {
        SwingWorker<Boolean, String> worker = new SwingWorker<Boolean, String>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                publish("Starting installation process...");
                progressBar.setValue(0);
                installButton.setEnabled(false);
                
                // Step 1: Save configuration (20%)
                publish("Saving database configuration...");
                saveDatabaseConfiguration();
                progressBar.setValue(20);
                Thread.sleep(500);
                
                // Step 2: Test connection again (40%)
                publish("Verifying database connection...");
                DatabaseUtil.loadDatabaseConfig(true);
                if (!DatabaseUtil.testConnection()) {
                    throw new Exception("Database connection failed during installation");
                }
                progressBar.setValue(40);
                Thread.sleep(500);
                
                // Step 3: Initialize database structure (80%)
                publish("Creating database tables and structure...");
                DatabaseInitializer.initializeDatabase();
                progressBar.setValue(80);
                Thread.sleep(1000);
                
                // Step 4: Final verification (100%)
                publish("Installation completed successfully!");
                progressBar.setValue(100);
                
                return true;
            }
            
            @Override
            protected void process(java.util.List<String> chunks) {
                for (String message : chunks) {
                    statusLabel.setText(message);
                    infoArea.append("\n" + message);
                }
                infoArea.setCaretPosition(infoArea.getDocument().getLength());
            }
            
            @Override
            protected void done() {
                try {
                    boolean success = get();
                    installButton.setEnabled(true);
                    
                    if (success) {
                        infoArea.append("\n\n🎉 Installation completed successfully!");
                        infoArea.append("\nYour Easy POS Licensing System is now ready to use.");
                        infoArea.append("\n\nConfiguration saved to: " + DatabaseUtil.getConfigFilePath());
                        
                        JOptionPane.showMessageDialog(
                            DatabaseInstaller.this,
                            "<html><h3>Installation Successful!</h3>" +
                            "<p>Easy POS Licensing System has been set up successfully.</p>" +
                            "<p>Your database has been initialized and is ready for use.</p>" +
                            "<br><p>Click OK to launch the application.</p></html>",
                            "Installation Complete",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        
                        // Launch main application
                        launchMainApplication();
                        
                    } else {
                        infoArea.append("\n❌ Installation failed!");
                        JOptionPane.showMessageDialog(
                            DatabaseInstaller.this,
                            "Installation failed. Please check your database settings and try again.",
                            "Installation Failed",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                    
                } catch (Exception ex) {
                    infoArea.append("\n❌ Installation error: " + ex.getMessage());
                    installButton.setEnabled(true);
                    
                    JOptionPane.showMessageDialog(
                        DatabaseInstaller.this,
                        "<html><h3>Installation Error</h3>" +
                        "<p>An error occurred during installation:</p>" +
                        "<p><i>" + ex.getMessage() + "</i></p>" +
                        "<br><p>Please check your settings and try again.</p></html>",
                        "Installation Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
                
                infoArea.setCaretPosition(infoArea.getDocument().getLength());
            }
        };
        
        worker.execute();
    }
    
    private boolean validateInputs() {
        if (hostField.getText().trim().isEmpty()) {
            showValidationError("Please enter database host.");
            hostField.requestFocus();
            return false;
        }
        
        if (portField.getText().trim().isEmpty()) {
            showValidationError("Please enter database port.");
            portField.requestFocus();
            return false;
        }
        
        if (databaseNameField.getText().trim().isEmpty()) {
            showValidationError("Please enter database name.");
            databaseNameField.requestFocus();
            return false;
        }
        
        if (usernameField.getText().trim().isEmpty()) {
            showValidationError("Please enter database username.");
            usernameField.requestFocus();
            return false;
        }
        
        if (passwordField.getPassword().length == 0) {
            showValidationError("Please enter database password.");
            passwordField.requestFocus();
            return false;
        }
        
        try {
            int port = Integer.parseInt(portField.getText().trim());
            if (port < 1 || port > 65535) {
                showValidationError("Port must be between 1 and 65535.");
                portField.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            showValidationError("Port must be a valid number.");
            portField.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void showValidationError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.WARNING_MESSAGE);
    }
    
    private void saveDatabaseConfiguration() throws IOException {
        Properties props = new Properties();
        
        props.setProperty("db.host", hostField.getText().trim());
        props.setProperty("db.port", portField.getText().trim());
        props.setProperty("db.name", databaseNameField.getText().trim());
        props.setProperty("db.username", usernameField.getText().trim());
        props.setProperty("db.password", new String(passwordField.getPassword()));
        props.setProperty("db.driver", "com.mysql.cj.jdbc.Driver");
        
        // Build JDBC URL
        String jdbcUrl = String.format("jdbc:mysql://%s:%s/%s",
                hostField.getText().trim(),
                portField.getText().trim(),
                databaseNameField.getText().trim());
        
        if (sslEnabledField.isSelected()) {
            jdbcUrl += "?sslMode=VERIFY_IDENTITY&useSSL=true&requireSSL=true&createDatabaseIfNotExist=true";
        } else {
            jdbcUrl += "?useSSL=false&allowPublicKeyRetrieval=true&createDatabaseIfNotExist=true";
        }
        
        props.setProperty("db.url", jdbcUrl);
        
        // Save to external config file
        String configPath = DatabaseUtil.getConfigFilePath();
        File configFile = new File(configPath);
        configFile.getParentFile().mkdirs(); // Create directories if they don't exist
        
        try (FileOutputStream fos = new FileOutputStream(configFile)) {
            props.store(fos, "Easy POS Licensing System - Database Configuration");
        }
        
        infoArea.append("\nConfiguration saved to: " + configPath);
    }
    
    private void launchMainApplication() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    // Close installer
                    DatabaseInstaller.this.dispose();
                    
                    // Launch main application
                    easy.pos.licensing.home.main(new String[0]);
                    
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                        null,
                        "Error launching main application: " + ex.getMessage(),
                        "Launch Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    }
    
    public static void main(String[] args) {
        // Set system look and feel
        try {
            FlatLightLaf.setup();
            
            // Configure UI properties
            UIManager.put("Button.arc", 8);
            UIManager.put("Component.arc", 8);
            UIManager.put("TextComponent.arc", 8);
            
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use default look and feel
            }
        }
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new DatabaseInstaller().setVisible(true);
            }
        });
    }
}