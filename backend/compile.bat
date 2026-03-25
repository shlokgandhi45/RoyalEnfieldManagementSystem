@echo off
echo Compiling Royal Enfield Bike Management Backend...
if not exist out mkdir out
dir /s /B src\*.java > sources.txt
javac -d out @sources.txt
if %ERRORLEVEL% == 0 (
    echo.
    echo Compilation successful!
    echo Run with: run.bat
) else (
    echo.
    echo Compilation FAILED. Check errors above.
)
del sources.txt
