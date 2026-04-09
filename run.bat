@echo off
echo ===============================================
echo  Easy POS Licensing System - Quick Launcher
echo ===============================================
echo.

echo Choose what to run:
echo.
echo 1. Database Installer (First-time setup)
echo 2. Main Application (Daily use)  
echo 3. Build All Executables
echo 4. Exit
echo.

set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" goto installer
if "%choice%"=="2" goto mainapp  
if "%choice%"=="3" goto buildall
if "%choice%"=="4" goto exit
echo Invalid choice. Please try again.
pause
goto :eof

:installer
echo.
echo Launching Database Installer...
echo (This will open the database setup wizard)
echo.
java -cp "target\classes;target\lib\*" easy.pos.licensing.installer.DatabaseInstaller
goto :eof

:mainapp
echo.
echo Launching Main Application...  
echo (This requires database to be already configured)
echo.
java -cp "target\classes;target\lib\*" easy.pos.licensing.home
goto :eof

:buildall
echo.
echo Starting build process for native executables...
echo.
call build-all.bat
goto :eof

:exit
echo.
echo Goodbye!
timeout /t 2 >nul