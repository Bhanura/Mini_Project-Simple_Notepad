@echo off
REM Enhanced Notepad Launcher Script for Windows

echo Enhanced Notepad Application Launcher
echo ======================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java JDK 8 or higher and try again
    pause
    exit /b 1
)

REM Navigate to project directory
cd /d "%~dp0NotepadProject"

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile the application
echo Compiling Enhanced Notepad...
javac -d bin src/EnhancedNotepad.java

if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Launching Enhanced Notepad...
    java -cp bin EnhancedNotepad
) else (
    echo Compilation failed!
    pause
    exit /b 1
)