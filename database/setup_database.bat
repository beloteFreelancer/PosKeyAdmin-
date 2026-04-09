@echo off
echo ===============================================
echo  Easy POS Licensing System - Database Setup
echo ===============================================
echo.

echo This script will initialize the pos_license database
echo Please ensure MySQL server is running before proceeding
echo.

pause

echo.
echo Connecting to MySQL and creating database...
echo.

REM Prompt for MySQL root password
set /p mysql_password="Enter MySQL root password (leave empty if no password): "

if "%mysql_password%"=="" (
    mysql -u root -e "source init_database.sql"
) else (
    mysql -u root -p%mysql_password% -e "source init_database.sql"
)

if %errorlevel% equ 0 (
    echo.
    echo ===============================================
    echo  Database Setup Completed Successfully!
    echo ===============================================
    echo.
    echo The following has been created:
    echo - Database: pos_license
    echo - Tables: customers, customers1, call_logs, license_types, system_settings
    echo - Sample data for testing
    echo.
    echo Next steps:
    echo 1. Update database credentials in db_config.properties
    echo 2. Add mysql-connector-java.jar to your project classpath
    echo 3. Use DatabaseUtil.java for database connections
    echo.
) else (
    echo.
    echo ===============================================
    echo  Database Setup Failed!
    echo ===============================================
    echo.
    echo Please check:
    echo 1. MySQL server is running
    echo 2. MySQL root password is correct
    echo 3. MySQL is installed and in system PATH
    echo.
)

echo.
pause