@echo off
title Career Gap Analyzer & Re-Entry Bridge
echo =====================================================================
echo           CAREER GAP ANALYZER - UNIVERSITY MINI PROJECT
echo =====================================================================
echo.

:: 1. Verify Java compiler
where javac >nul 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] 'javac' was not found in your system PATH.
    echo Please install JDK 17+ or configure your JAVA_HOME and PATH.
    pause
    exit /b 1
)

:: 2. Create output directory
if not exist "bin" mkdir bin

echo [1/2] Compiling Java source files...
:: Find and compile all Java files
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -d bin @sources.txt
del sources.txt

if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed.
    pause
    exit /b 1
)

echo [OK] Compilation successful!
echo.
echo [2/2] Starting Web Server and Swing Desktop GUI...
echo Dashboard will automatically open in your default browser at: http://localhost:8080
echo.

:: 3. Run application
java -cp bin com.analyzer.Main

pause
