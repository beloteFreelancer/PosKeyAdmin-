@echo off
echo ===============================================
echo  Easy POS Licensing System - Complete Build
echo ===============================================  
echo.

echo This will create both the installer and main application executables
echo.
pause

echo Building project...
echo.

REM Clean and build
echo [1/6] Cleaning and compiling project...
mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Maven build failed!
    pause
    exit /b 1
)

echo [2/6] Creating Java runtime with JLink...
REM Remove existing runtime if it exists
if exist "target\java-runtime" rmdir /s /q "target\java-runtime"

REM Create minimized Java runtime
jlink --module-path "%JAVA_HOME%\jmods" ^
      --add-modules java.base,java.desktop,java.logging,java.sql,java.naming,java.management ^
      --output target\java-runtime ^
      --strip-debug ^
      --compress=2 ^
      --no-header-files ^
      --no-man-pages

if %errorlevel% neq 0 (
    echo ERROR: JLink runtime creation failed!
    pause
    exit /b 1
)

echo [3/6] Creating installer executable...
REM Clean dist directory
if exist "target\dist" rmdir /s /q "target\dist"
mkdir "target\dist"

REM Create installer executable
jpackage --input target\classes ^
         --input target\lib ^
         --main-jar . ^
         --main-class easy.pos.licensing.installer.DatabaseInstaller ^
         --name "Easy POS Licensing Setup" ^
         --app-version 1.0.0 ^
         --vendor "Swayam Software" ^
         --description "Easy POS Licensing System Setup Wizard" ^
         --copyright "Copyright 2024 Swayam Software" ^
         --dest target\dist ^
         --runtime-image target\java-runtime ^
         --win-dir-chooser ^
         --win-shortcut ^
         --win-menu ^
         --win-per-user-install ^
         --java-options "-Dfile.encoding=UTF-8"

if %errorlevel% neq 0 (
    echo ERROR: Installer creation failed!
    pause
    exit /b 1
)

echo [4/6] Creating main application executable...
REM Create main application executable
jpackage --input target\classes ^
         --input target\lib ^
         --main-jar . ^
         --main-class easy.pos.licensing.home ^
         --name "Easy POS Licensing" ^
         --app-version 1.0.0 ^
         --vendor "Swayam Software" ^
         --description "Easy POS Licensing System - Point of Sale Licensing Management" ^
         --copyright "Copyright 2024 Swayam Software" ^
         --dest target\dist ^
         --runtime-image target\java-runtime ^
         --win-dir-chooser ^
         --win-shortcut ^
         --win-menu ^
         --win-per-user-install ^
         --java-options "-Dfile.encoding=UTF-8"

if %errorlevel% neq 0 (
    echo ERROR: Main application creation failed!
    pause
    exit /b 1
)

echo [5/6] Creating distribution package...
REM Create a distribution folder with both executables
if not exist "target\EasyPOS-Distribution" mkdir "target\EasyPOS-Distribution"

REM Copy installer
xcopy "target\dist\Easy POS Licensing Setup" "target\EasyPOS-Distribution\Installer" /E /I /H /Y

REM Copy main application  
xcopy "target\dist\Easy POS Licensing" "target\EasyPOS-Distribution\Application" /E /I /H /Y

REM Copy documentation
copy "README.md" "target\EasyPOS-Distribution\" 2>nul
copy "database\README.md" "target\EasyPOS-Distribution\Database-Setup-Guide.md" 2>nul

REM Create a simple readme for distribution
echo Easy POS Licensing System - Distribution Package > "target\EasyPOS-Distribution\README.txt"
echo. >> "target\EasyPOS-Distribution\README.txt"
echo This package contains: >> "target\EasyPOS-Distribution\README.txt"
echo. >> "target\EasyPOS-Distribution\README.txt"
echo 1. Installer\ - First-time setup wizard with database configuration >> "target\EasyPOS-Distribution\README.txt"
echo    Run: Installer\Easy POS Licensing Setup.exe >> "target\EasyPOS-Distribution\README.txt"
echo. >> "target\EasyPOS-Distribution\README.txt"
echo 2. Application\ - Main POS licensing application >> "target\EasyPOS-Distribution\README.txt"
echo    Run: Application\Easy POS Licensing.exe >> "target\EasyPOS-Distribution\README.txt"
echo. >> "target\EasyPOS-Distribution\README.txt"
echo For first-time users, run the Installer first to configure your database. >> "target\EasyPOS-Distribution\README.txt"
echo After setup, use the main Application for daily operations. >> "target\EasyPOS-Distribution\README.txt"
echo. >> "target\EasyPOS-Distribution\README.txt"
echo System Requirements: >> "target\EasyPOS-Distribution\README.txt"
echo - Windows 10/11 (64-bit) >> "target\EasyPOS-Distribution\README.txt"
echo - Internet connection for database access >> "target\EasyPOS-Distribution\README.txt"
echo - MySQL/TiDB Cloud database >> "target\EasyPOS-Distribution\README.txt"

echo [6/6] Build completed successfully!
echo.
echo ===============================================
echo  Build Summary 
echo ===============================================
echo.
echo Distribution created at: %CD%\target\EasyPOS-Distribution\
echo.
echo Contents:
echo.
echo 📁 Installer\
echo    └── Easy POS Licensing Setup.exe (Database setup wizard)
echo.
echo 📁 Application\  
echo    └── Easy POS Licensing.exe (Main application)
echo.
echo 📄 README.txt (Instructions)
echo 📄 Database-Setup-Guide.md (Database documentation)
echo.
echo Installation Instructions:
echo 1. Run the installer first for database setup
echo 2. Use the main application for daily operations
echo.
echo Both executables are self-contained with:
echo ✅ Java runtime included (no JRE required)
echo ✅ All dependencies bundled
echo ✅ Windows installer packages
echo ✅ Start menu shortcuts  
echo ✅ Desktop shortcuts
echo.
echo Ready for distribution!
echo.
pause