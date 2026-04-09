# Easy POS Licensing System - Maven Project

## Project Structure

This project has been converted to a standard Maven structure:

```
├── pom.xml                              # Maven project configuration
├── src/
│   ├── main/
│   │   ├── java/                        # Java source files
│   │   │   └── easy/pos/licensing/      # Application packages
│   │   └── resources/                   # Resources (config, images)
│   └── test/java/                       # Test files
├── target/                              # Build output (generated)
└── database/                            # Database scripts
```

## Maven Commands

### Build the project:

```bash
mvn clean compile
```

### Package the application:

```bash
mvn clean package
```

### Run the application:

```bash
mvn exec:java -Dexec.mainClass="easy.pos.licensing.home"
```

### Run with dependencies:

```bash
java -cp "target/classes;target/lib/*" easy.pos.licensing.home
```

## Dependencies

All dependencies are now managed through Maven:

- **FlatLaf 3.0** - Modern Look and Feel
- **MySQL Connector 8.0.33** - Database connectivity
- **JasperReports** - Report generation
- **Apache Commons** - Utility libraries
- **Java Mail** - Email functionality
- **iText** - PDF generation

## Build Output

- `target/EasyPOSLicensing.jar` - Main application JAR
- `target/EasyPOSLicensing-jar-with-dependencies.jar` - Standalone executable JAR
- `target/lib/` - All dependency JARs

## Database Configuration

Updated to use MySQL Connector/J 8.0.33 with driver class:
`com.mysql.cj.jdbc.Driver`

## Legacy Files

The following NetBeans-specific files are preserved but no longer used:

- `build.xml`
- `nbproject/`
- `manifest.mf`
- Old `src/` structure (backup)
- Old `lib/` directory (backup)

## Migration Benefits

- ✅ Automated dependency management
- ✅ Standardized build process
- ✅ Better IDE integration
- ✅ Improved testing support
- ✅ Modern MySQL connector
- ✅ Executable JAR generation
