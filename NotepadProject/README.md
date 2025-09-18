# Enhanced Notepad - Java Implementation

This directory contains the Java implementation of the Enhanced Notepad application.

## 🏗️ Project Structure

```
NotepadProject/
├── src/
│   └── EnhancedNotepad.java    # Main application source code
├── bin/                        # Compiled Java classes (auto-generated)
├── .vscode/                    # VS Code configuration files
└── README.md                   # This file
```

## 📁 Source Files

- **`EnhancedNotepad.java`** - The main application class containing:
  - GUI components and layout
  - Menu system implementation
  - File I/O operations
  - Font and color customization dialogs
  - Event handling for all user interactions

## 🔧 Building and Running

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- A Java IDE or text editor (VS Code recommended)

### Compilation
```bash
# From the NotepadProject directory
javac -d bin src/EnhancedNotepad.java
```

### Execution
```bash
# From the NotepadProject directory
java -cp bin EnhancedNotepad
```

### Development with VS Code
This project is configured for VS Code with Java extensions:
- The `bin` folder will contain compiled output files
- VS Code Java extension will handle automatic compilation
- Use F5 to run/debug the application

## 🧩 Class Structure

The `EnhancedNotepad` class extends `JFrame` and implements `ActionListener`:

- **GUI Components**: Text area, menus, dialogs
- **Event Handling**: File operations, edit operations, formatting
- **Custom Dialog**: `FontDialog` inner class for font selection
- **File I/O**: Text file reading and writing capabilities

## 🎯 Key Features Implemented

1. **Menu System**: File, Edit, Format, and Help menus
2. **Text Operations**: Standard cut, copy, paste functionality
3. **File Management**: New, open, save with unsaved changes detection
4. **Font Customization**: Font family, style, and size selection
5. **Color Selection**: Text color customization
6. **Keyboard Shortcuts**: Standard shortcuts for common operations

## 📚 Dependencies

This project uses only standard Java libraries:
- `javax.swing.*` - GUI components
- `java.awt.*` - Graphics and layout
- `java.awt.event.*` - Event handling
- `java.io.*` - File I/O operations

No external dependencies are required.
