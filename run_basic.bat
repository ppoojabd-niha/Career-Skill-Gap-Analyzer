@echo off
title Career Gap Analyzer - Basic Java Version
echo ========================================================
echo       CAREER GAP ANALYZER - BASIC JAVA VERSION
echo ========================================================
echo.

where javac >nul 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] javac was not found. Please install JDK and check PATH.
    pause
    exit /b 1
)

echo Compiling basic files...
javac -encoding UTF-8 CareerGapAnalyzerBasic.java CareerGapAnalyzerSimpleGUI.java

if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed.
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Select which basic version to run:
echo   1. Simple Swing GUI Window
echo   2. Command-Line Console Version
echo.
set /p choice="Enter choice (1 or 2): "

if "%choice%"=="2" (
    java com.analyzer.CareerGapAnalyzerBasic
) else (
    start java com.analyzer.CareerGapAnalyzerSimpleGUI
)

pause
