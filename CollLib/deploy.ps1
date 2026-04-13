# ============================================================
#  CollLib - Automated Deployment Script (PowerShell)
#  Run this script from the CollLib directory:
#  powershell -ExecutionPolicy Bypass -File deploy.ps1
# ============================================================

param (
    [string]$MySQLUser     = "root",
    [string]$MySQLPassword = "",          # Change if you have a MySQL root password
    [string]$TomcatPath    = "C:\xampp\tomcat",  # Change to your Tomcat path
    [string]$MySQLBin      = "C:\xampp\mysql\bin" # Change to your MySQL bin path
)

$ErrorActionPreference = "Stop"
$ProjectDir = Split-Path -Parent $MyInvocation.MyCommand.Path

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  CollLib Deployment Script" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# ─── Step 1: Run MySQL Schema ─────────────────────────────────
Write-Host "[1/4] Setting up MySQL database..." -ForegroundColor Yellow

$SchemaFile = "$ProjectDir\src\main\resources\db\schema.sql"
$SeedFile   = "$ProjectDir\src\main\resources\db\seed.sql"

$mysqlCmd = "$MySQLBin\mysql.exe"
if (-not (Test-Path $mysqlCmd)) {
    # Try system PATH
    $mysqlCmd = "mysql"
}

try {
    if ($MySQLPassword -eq "") {
        & $mysqlCmd -u $MySQLUser --execute "source $SchemaFile" 2>&1
        & $mysqlCmd -u $MySQLUser --execute "source $SeedFile"   2>&1
    } else {
        & $mysqlCmd -u $MySQLUser -p"$MySQLPassword" --execute "source $SchemaFile" 2>&1
        & $mysqlCmd -u $MySQLUser -p"$MySQLPassword" --execute "source $SeedFile"   2>&1
    }
    Write-Host "   [OK] Database created and seeded." -ForegroundColor Green
} catch {
    Write-Host "   [WARN] MySQL auto-setup failed. Run schema.sql and seed.sql manually." -ForegroundColor Red
    Write-Host "   mysql -u root -p < src\main\resources\db\schema.sql" -ForegroundColor Gray
    Write-Host "   mysql -u root -p < src\main\resources\db\seed.sql" -ForegroundColor Gray
}

# ─── Step 2: Maven Build ──────────────────────────────────────
Write-Host ""
Write-Host "[2/4] Building project with Maven..." -ForegroundColor Yellow

Set-Location $ProjectDir

try {
    mvn clean package -DskipTests -q
    if ($LASTEXITCODE -ne 0) { throw "Maven build failed" }
    Write-Host "   [OK] Build successful. WAR created in target/" -ForegroundColor Green
} catch {
    Write-Host "   [ERROR] Maven build failed. Check error output above." -ForegroundColor Red
    exit 1
}

# ─── Step 3: Deploy WAR to Tomcat ─────────────────────────────
Write-Host ""
Write-Host "[3/4] Deploying to Tomcat..." -ForegroundColor Yellow

$WarFile     = "$ProjectDir\target\CollLib.war"
$WebAppsDir  = "$TomcatPath\webapps"

if (Test-Path $WebAppsDir) {
    # Remove old deployment
    if (Test-Path "$WebAppsDir\CollLib.war")  { Remove-Item "$WebAppsDir\CollLib.war"  -Force }
    if (Test-Path "$WebAppsDir\CollLib")       { Remove-Item "$WebAppsDir\CollLib" -Recurse -Force }

    Copy-Item $WarFile -Destination $WebAppsDir
    Write-Host "   [OK] CollLib.war deployed to $WebAppsDir" -ForegroundColor Green
} else {
    Write-Host "   [WARN] Tomcat webapps not found at: $WebAppsDir" -ForegroundColor Red
    Write-Host "   Manually copy: $WarFile" -ForegroundColor Gray
    Write-Host "   To Tomcat's webapps/ directory." -ForegroundColor Gray
}

# ─── Step 4: Start/Restart Tomcat ────────────────────────────
Write-Host ""
Write-Host "[4/4] Starting Tomcat..." -ForegroundColor Yellow

$StartupScript = "$TomcatPath\bin\startup.bat"
if (Test-Path $StartupScript) {
    Start-Process $StartupScript
    Write-Host "   [OK] Tomcat starting..." -ForegroundColor Green
    Start-Sleep -Seconds 5
} else {
    Write-Host "   [INFO] Start Tomcat manually from: $TomcatPath\bin\startup.bat" -ForegroundColor Gray
}

# ─── Done ─────────────────────────────────────────────────────
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  DEPLOYMENT COMPLETE!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "  Open: http://localhost:8080/CollLib/" -ForegroundColor White
Write-Host ""
Write-Host "  Admin Login:" -ForegroundColor White
Write-Host "    Email:    admin@colllib.com" -ForegroundColor Gray
Write-Host "    Password: Admin@123" -ForegroundColor Gray
Write-Host ""
Write-Host "  Student Login:" -ForegroundColor White
Write-Host "    Email:    luv@student.iic.edu.np" -ForegroundColor Gray
Write-Host "    Password: User@123" -ForegroundColor Gray
Write-Host ""
