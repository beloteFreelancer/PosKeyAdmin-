@echo off
echo ===============================================
echo  Easy POS Licensing System - JAR Runner  
echo ===============================================
echo.

REM Check if Java is available
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 21 or later to run this application
    pause
    exit /b 1
)

echo Java detected. Starting application...
echo.

REM Check for database configuration
if exist "%USERPROFILE%\EasyPOSLicensing\db_config.properties" (
    echo Database configuration found. Starting main application...
    echo.
    java -cp "target\lib\*;target\EasyPOSLicensing.jar" easy.pos.licensing.home
) else (
    echo No database configuration found. Starting installer...
    echo.
    java -cp "target\lib\*;target\EasyPOSLicensing.jar" easy.pos.licensing.installer.DatabaseInstaller
)

if %errorlevel% neq 0 (
    echo.
    echo Application exited with an error.
    pause
)

echo.
echo Application closed.
pause