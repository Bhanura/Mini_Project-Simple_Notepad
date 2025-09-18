# Advanced Notepad Application

A feature-rich, Java Swing-based text editor with modern functionality and an intuitive user interface.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-GUI-blue?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Usage](#usage)
- [Keyboard Shortcuts](#keyboard-shortcuts)
- [Project Structure](#project-structure)
- [Contributing](#contributing)
- [Author](#author)
- [Version History](#version-history)

## 🔍 Overview

This Advanced Notepad is a comprehensive text editing application built with Java Swing, offering essential text editing capabilities with a clean, user-friendly interface. It serves as an enhanced alternative to basic text editors with additional formatting and customization options.

## ✨ Features

### 📁 File Operations
- **New Document**: Create a new text document
- **Open File**: Load existing text files from your system
- **Save File**: Save your current work to a file
- **Auto-save prompts**: Prevents accidental loss of unsaved changes

### ✏️ Edit Operations
- **Cut, Copy, Paste**: Standard clipboard operations
- **Full keyboard shortcut support**: Streamlined editing experience

### 🎨 Formatting & Customization
- **Font Selection**: Choose from all available system fonts
- **Font Style**: Plain, Bold, Italic, and Bold Italic options
- **Font Size**: Customizable font sizes for optimal readability
- **Text Color**: Color picker for text customization
- **Live Preview**: Real-time preview of font changes

### 🖥️ User Interface
- **Clean, Intuitive Design**: Easy-to-navigate menu system
- **Scroll Support**: Automatic scrollbars for large documents
- **Responsive Layout**: Adapts to different window sizes
- **System Look & Feel**: Integrates with your operating system's theme

## 📋 Prerequisites

- **Java Development Kit (JDK) 8 or higher**
- **Operating System**: Windows, macOS, or Linux

## 🚀 Installation

### Method 1: Clone and Compile

1. **Clone the repository**:
   ```bash
   git clone https://github.com/Bhanura/Mini_Project-Simple_Notepad.git
   cd Mini_Project-Simple_Notepad/NotepadProject
   ```

2. **Compile the application**:
   ```bash
   javac -d bin src/EnhancedNotepad.java
   ```

3. **Run the application**:
   ```bash
   java -cp bin EnhancedNotepad
   ```

### Method 2: Direct Compilation

1. **Download the source file**: `EnhancedNotepad.java`
2. **Compile**: `javac EnhancedNotepad.java`
3. **Run**: `java EnhancedNotepad`

## 📖 Usage

1. **Launch the application** using one of the installation methods above
2. **Create a new document** or open an existing file using the File menu
3. **Type your text** in the main text area
4. **Format your text** using the Format menu to change fonts and colors
5. **Save your work** using Ctrl+S or the File menu

### Basic Workflow
```
File → New/Open → Edit Text → Format (Optional) → Save
```

## ⌨️ Keyboard Shortcuts

| Shortcut | Action |
|----------|--------|
| `Ctrl + N` | New Document |
| `Ctrl + O` | Open File |
| `Ctrl + S` | Save File |
| `Ctrl + X` | Cut |
| `Ctrl + C` | Copy |
| `Ctrl + V` | Paste |

## 📁 Project Structure

```
Mini_Project-Simple_Notepad/
├── .gitignore
├── README.md
└── NotepadProject/
    ├── src/
    │   └── EnhancedNotepad.java    # Main application file
    ├── bin/                        # Compiled classes (auto-generated)
    ├── .vscode/                    # VS Code configuration
    └── README.md                   # Project-specific documentation
```

## 🛠️ Technical Details

- **Language**: Java
- **GUI Framework**: Swing
- **Architecture**: Event-driven programming with ActionListener
- **File I/O**: BufferedReader/BufferedWriter for file operations
- **Design Pattern**: Model-View-Controller (MVC) inspired structure

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 👨‍💻 Author

**Bhanura Waduge**
- Student ID: 2021s18702
- Index No: 16355
- GitHub: [@Bhanura](https://github.com/Bhanura)

## 📜 Version History

- **v2.0** - Current version with enhanced features
  - Added font customization dialog
  - Implemented color selection
  - Enhanced user interface
  - Added keyboard shortcuts
  - Improved file handling with unsaved changes detection

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 🚀 Future Enhancements

- [ ] Find and Replace functionality
- [ ] Multiple document tabs
- [ ] Print support
- [ ] Plugin architecture
- [ ] Syntax highlighting for different file types
- [ ] Auto-complete functionality
- [ ] Recent files menu

---

*Built with ❤️ using Java Swing*