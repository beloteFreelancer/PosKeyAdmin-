@echo off
echo ===============================================  
echo  Easy POS Licensing System - Application Build
echo ===============================================
echo.

echo Building main application...
echo.

REM Build with dependencies
echo [1/4] Compiling project and copying dependencies...
mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Maven build failed!
    pause
    exit /b 1
)

echo [2/4] Creating runtime image with JLink...
REM Create minimized Java runtime 
jlink --module-path "%JAVA_HOME%\jmods" ^
      --add-modules java.base,java.desktop,java.logging,java.sql,java.naming ^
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

echo [3/4] Creating Windows executable with JPackage...
REM Create Windows executable for main application
jpackage --input target\classes ^
         --input target\lib ^
         --main-jar . ^
         --main-class easy.pos.licensing.home ^
         --name "Easy POS Licensing" ^
         --app-version 1.0.0 ^
         --vendor "Swayam Software" ^
         --description "Easy POS Licensing System - Complete point of sale licensing management solution" ^
         --copyright "Copyright 2024 Swayam Software" ^
         --dest target\dist ^
         --runtime-image target\java-runtime ^
         --win-dir-chooser ^
         --win-shortcut ^
         --win-menu ^
         --win-per-user-install ^
         --java-options "-Dfile.encoding=UTF-8" ^
         --java-options "-Dstdout.encoding=UTF-8" ^
         --java-options "-Dstderr.encoding=UTF-8"

if %errorlevel% neq 0 (
    echo ERROR: JPackage executable creation failed!
    pause
    exit /b 1
)

echo [4/4] Build completed successfully!
echo.
echo ===============================================
echo  Build Summary  
echo ===============================================
echo.
echo Application executable created at:
echo %CD%\target\dist\Easy POS Licensing\Easy POS Licensing.exe
echo.
echo The application includes:
echo - Customer management
echo - License key generation  
echo - Trial customer tracking
echo - Database integration
echo - Modern FlatLaf UI
echo.
echo Ready for use!
echo.
pause