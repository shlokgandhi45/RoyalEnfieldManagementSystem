@echo off
echo ===========================================
echo  Starting Royal Enfield Management System
echo ===========================================

echo [1/3] Compiling Java Backend (Port 9090)...
cd backend
dir /s /B src\*.java > sources.txt
javac -d out @sources.txt
del sources.txt

echo [2/3] Starting Backend Server in background...
start cmd /c "java -cp out com.re.bikemanagement.Main"

echo [3/3] Starting Frontend Server (Port 3000)...
cd ../frontend
start cmd /c "python -m http.server 3000"

echo.
echo ===========================================
echo System is starting!
echo Opening browser to http://localhost:3000
echo ===========================================
timeout /t 3 >nul
start http://localhost:3000
