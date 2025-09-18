#!/bin/bash
# Enhanced Notepad Launcher Script

echo "Enhanced Notepad Application Launcher"
echo "======================================"

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    echo "Please install Java JDK 8 or higher and try again"
    exit 1
fi

# Navigate to project directory
cd "$(dirname "$0")/NotepadProject"

# Create bin directory if it doesn't exist
if [ ! -d "bin" ]; then
    mkdir bin
fi

# Compile the application
echo "Compiling Enhanced Notepad..."
javac -d bin src/EnhancedNotepad.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Launching Enhanced Notepad..."
    java -cp bin EnhancedNotepad
else
    echo "Compilation failed!"
    exit 1
fi