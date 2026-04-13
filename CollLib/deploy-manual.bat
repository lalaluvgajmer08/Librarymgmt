@echo off
REM ============================================================
REM  CollLib - Manual Deployment Helper (Batch)
REM  For XAMPP/standalone MySQL + Tomcat environments
REM  Double-click to run, or run from terminal
REM ============================================================

echo.
echo ========================================
echo   CollLib - Deployment Helper
echo ========================================
echo.

REM ─── Detect XAMPP ────────────────────────────────────────────
set XAMPP_DIR=C:\xampp
set MYSQL_BIN=%XAMPP_DIR%\mysql\bin\mysql.exe
set TOMCAT_DIR=%XAMPP_DIR%\tomcat
set WEBAPPS_DIR=%TOMCAT_DIR%\webapps

REM ─── Step 1: Run SQL Scripts ─────────────────────────────────
echo [1/4] Setting up database...
echo.
echo NOTE: If you have a MySQL password, open this script and 
echo       add -pYOURPASSWORD to the mysql commands below.
echo.

if exist "%MYSQL_BIN%" (
    "%MYSQL_BIN%" -u root -e "source src\main\resources\db\schema.sql"
    "%MYSQL_BIN%" -u root -e "source src\main\resources\db\seed.sql"
    echo [OK] Database setup complete.
) else (
    echo [INFO] XAMPP MySQL not found at default path.
    echo Please run manually:
    echo   mysql -u root -p ^< src\main\resources\db\schema.sql
    echo   mysql -u root -p ^< src\main\resources\db\seed.sql
)

echo.

REM ─── Step 2: Maven Build ─────────────────────────────────────
echo [2/4] Building project with Maven...
call mvn clean package -DskipTests
if errorlevel 1 (
    echo [ERROR] Maven build failed! Check Java and Maven installation.
    pause
    exit /b 1
)
echo [OK] Build successful!
echo.

REM ─── Step 3: Deploy WAR ──────────────────────────────────────
echo [3/4] Deploying to Tomcat...

if exist "%WEBAPPS_DIR%" (
    if exist "%WEBAPPS_DIR%\CollLib.war" del /f "%WEBAPPS_DIR%\CollLib.war"
    if exist "%WEBAPPS_DIR%\CollLib" rmdir /s /q "%WEBAPPS_DIR%\CollLib"
    copy /y "target\CollLib.war" "%WEBAPPS_DIR%\CollLib.war"
    echo [OK] Deployed to %WEBAPPS_DIR%
) else (
    echo [WARN] Tomcat webapps not found. Copy manually:
    echo   FROM: %CD%\target\CollLib.war
    echo   TO:   ^<YOUR_TOMCAT^>\webapps\CollLib.war
)
echo.

REM ─── Step 4: Start Tomcat ─────────────────────────────────────
echo [4/4] Starting Tomcat...
if exist "%TOMCAT_DIR%\bin\startup.bat" (
    start "" "%TOMCAT_DIR%\bin\startup.bat"
    echo [OK] Tomcat starting...
) else (
    echo [INFO] Start Tomcat manually from its bin\startup.bat
)

echo.
echo ========================================
echo   DONE!
echo ========================================
echo.
echo   Open:    http://localhost:8080/CollLib/
echo   Admin:   admin@colllib.com / Admin@123
echo   Student: luv@student.iic.edu.np / User@123
echo.
pause
