# Easy POS Licensing System - Executable Distribution

This repository contains the complete Easy POS Licensing System with database installer and executable generation scripts.

## 🚀 Quick Start

### Option 1: Ready-to-Run (Requires Java)
```bash
run-jar.bat
```
This will automatically detect if you need database setup or can run the main application directly.

### Option 2: Native Executables (No Java Required)
```bash
build-all.bat
```
Creates native Windows executables with embedded Java runtime.

## 📁 Project Structure

```
📦 Easy POS Licensing System
├── 🔧 Build Scripts
│   ├── build-all.bat          # Build both installer and app .exe files  
│   ├── build-installer.bat    # Build installer .exe only
│   ├── build-app.bat         # Build main app .exe only
│   └── run.bat               # Quick launcher menu
├── 🌐 Application Launcher
│   └── run-jar.bat           # Smart JAR runner (detects setup status)
├── 💾 Database Setup
│   └── database/             # SQL scripts and documentation
└── 📱 Source Code
    └── src/                  # Java source files
```

## 🛠️ Build System Features

### Database Configuration Installer
- **Intelligent Setup**: Detects if database is configured
- **Connection Testing**: Validates database credentials before saving
- **Modern GUI**: Clean, professional interface using FlatLaf
- **Progress Tracking**: Real-time feedback during setup process
- **Error Handling**: Comprehensive validation and error messages

### Native Executable Generation
- **Self-Contained**: Includes Java runtime (no JRE required)
- **Windows Integration**: Start menu shortcuts, desktop icons
- **Optimized Runtime**: Minimal Java modules for smaller file size
- **Professional Packaging**: Proper Windows installer with metadata

## 🎯 Usage Scenarios

### First-Time Setup
1. Run `build-all.bat` to create native executables
2. Distribute the `target/EasyPOS-Distribution/` folder
3. End users run `Installer/Easy POS Licensing Setup.exe`
4. After setup, use `Application/Easy POS Licensing.exe`

### Development Testing
1. Use `run-jar.bat` for quick testing
2. Automatically launches installer or main app as needed
3. No build process required

### Manual Database Configuration
- Installer creates config at: `%USERPROFILE%\EasyPOSLicensing\db_config.properties`
- Supports MySQL, MariaDB, and TiDB Cloud
- SSL/TLS connection options included

## 🔧 Technical Requirements

### Development Environment
- Java 21+ (with JDK for building executables)
- Maven 3.6+
- Windows 10/11 for .exe generation

### Runtime Requirements (Native .exe)
- Windows 10/11 (64-bit)
- Internet connection for database access
- No Java installation required

### Runtime Requirements (JAR version)
- Java 21+ Runtime Environment
- All dependencies included in build

## 🗄️ Database Support

### Supported Databases
- **TiDB Cloud** (Recommended - fully tested)
- **MySQL** 5.7+ / 8.0+
- **MariaDB** 10.2+

### Database Features
- Automatic table creation
- Sample data insertion  
- Connection validation
- SSL/TLS security support

## 📊 Application Features

### Customer Management
- Regular customer records
- Trial customer tracking
- Customer search and filtering

### License Management  
- License key generation
- Key activation tracking
- Validity period management
- Status monitoring

### Reports & Analytics
- Customer reports
- License utilization
- Trial conversion tracking

## 🚀 Advanced Build Options

### Custom Runtime Creation
The build process creates an optimized Java runtime with only required modules:
- `java.base` - Core Java functionality
- `java.desktop` - Swing GUI components  
- `java.logging` - Application logging
- `java.sql` - Database connectivity
- `java.naming` - JNDI support

### JPackage Configuration
- Windows installer with proper metadata
- User-level installation option
- Automatic shortcut creation
- File associations (future enhancement)

## 🔧 Troubleshooting

### Build Issues
- **JLink Error**: Ensure JAVA_HOME points to JDK 21+
- **JPackage Error**: Verify Windows SDK components installed
- **Maven Build Error**: Check internet connection for dependencies

### Runtime Issues
- **Database Connection**: Use installer to reconfigure database
- **Application Won't Start**: Check Windows event logs for details
- **Performance Issues**: Ensure adequate memory (4GB+ recommended)

## 📝 License

Copyright 2024 Swayam Software. All rights reserved.

---

## 🎉 Ready for Distribution!

After running `build-all.bat`, your complete distribution package will be available at:
`target/EasyPOS-Distribution/`

This folder contains everything needed for end-user installation and is ready to distribute via any method (USB, download, network share, etc.).