import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class EnhancedNotepad extends JFrame implements ActionListener {
    private JTextArea textArea;
    private JScrollPane scrollPane;
    private JMenuBar menuBar;
    private JMenu fileMenu, editMenu, formatMenu, helpMenu;
    private JMenuItem newFile, openFile, saveFile, exit;
    private JMenuItem cut, copy, paste;
    private JMenuItem fontChooser, colorChooser;
    private JMenuItem about;
    private JFileChooser fileChooser;
    private Font currentFont;
    private Color currentColor;
    
    public EnhancedNotepad() {
        // Set up the main window
        setTitle("Advanced Notepad");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Initialize default font and color
        currentFont = new Font("Arial", Font.PLAIN, 14);
        currentColor = Color.BLACK;
        
        // Initialize components
        initializeComponents();
        createMenus();
        setupLayout();
        
        setVisible(true);
    }
    
    private void initializeComponents() {
        // Text area with scroll pane
        textArea = new JTextArea();
        textArea.setFont(currentFont);
        textArea.setForeground(currentColor);
        scrollPane = new JScrollPane(textArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        // File chooser
        fileChooser = new JFileChooser();
    }
    
    private void createMenus() {
        menuBar = new JMenuBar();
        
        // File Menu
        fileMenu = new JMenu("File");
        fileMenu.setMnemonic('F');
        
        newFile = new JMenuItem("New");
        newFile.setMnemonic('N');
        newFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        newFile.addActionListener(this);
        
        openFile = new JMenuItem("Open");
        openFile.setMnemonic('O');
        openFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
        openFile.addActionListener(this);
        
        saveFile = new JMenuItem("Save");
        saveFile.setMnemonic('S');
        saveFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        saveFile.addActionListener(this);
        
        exit = new JMenuItem("Exit");
        exit.setMnemonic('E');
        exit.addActionListener(this);
        
        fileMenu.add(newFile);
        fileMenu.add(openFile);
        fileMenu.add(saveFile);
        fileMenu.addSeparator();
        fileMenu.add(exit);
        
        // Edit Menu
        editMenu = new JMenu("Edit");
        editMenu.setMnemonic('E');
        
        cut = new JMenuItem("Cut");
        cut.setMnemonic('t');
        cut.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.CTRL_DOWN_MASK));
        cut.addActionListener(this);
        
        copy = new JMenuItem("Copy");
        copy.setMnemonic('C');
        copy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_DOWN_MASK));
        copy.addActionListener(this);
        
        paste = new JMenuItem("Paste");
        paste.setMnemonic('P');
        paste.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V, InputEvent.CTRL_DOWN_MASK));
        paste.addActionListener(this);
        
        editMenu.add(cut);
        editMenu.add(copy);
        editMenu.add(paste);
        
        // Format Menu (Optional feature)
        formatMenu = new JMenu("Format");
        formatMenu.setMnemonic('F');
        
        fontChooser = new JMenuItem("Font...");
        fontChooser.setMnemonic('F');
        fontChooser.addActionListener(this);
        
        colorChooser = new JMenuItem("Color...");
        colorChooser.setMnemonic('C');
        colorChooser.addActionListener(this);
        
        formatMenu.add(fontChooser);
        formatMenu.add(colorChooser);
        
        // Help Menu
        helpMenu = new JMenu("Help");
        helpMenu.setMnemonic('H');
        
        about = new JMenuItem("About");
        about.setMnemonic('A');
        about.addActionListener(this);
        
        helpMenu.add(about);
        
        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        switch (command) {
            case "New":
                newFileAction();
                break;
            case "Open":
                openFileAction();
                break;
            case "Save":
                saveFileAction();
                break;
            case "Exit":
                exitApplication();
                break;
            case "Cut":
                textArea.cut();
                break;
            case "Copy":
                textArea.copy();
                break;
            case "Paste":
                textArea.paste();
                break;
            case "Font...":
                showFontDialog();
                break;
            case "Color...":
                showColorDialog();
                break;
            case "About":
                showAboutDialog();
                break;
        }
    }
    
    private void newFileAction() {
        if (confirmUnsavedChanges()) {
            textArea.setText("");
            setTitle("Advanced Notepad - New Document");
        }
    }
    
    private void openFileAction() {
        if (confirmUnsavedChanges()) {
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    textArea.setText("");
                    String line;
                    while ((line = reader.readLine()) != null) {
                        textArea.append(line + "\n");
                    }
                    setTitle("Advanced Notepad - " + file.getName());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Error opening file: " + ex.getMessage(),
                            "File Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    private void saveFileAction() {
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(textArea.getText());
                setTitle("Advanced Notepad - " + file.getName());
                JOptionPane.showMessageDialog(this,
                        "File saved successfully!",
                        "Save Successful",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error saving file: " + ex.getMessage(),
                        "File Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void exitApplication() {
        if (confirmUnsavedChanges()) {
            System.exit(0);
        }
    }
    
    private boolean confirmUnsavedChanges() {
        if (!textArea.getText().isEmpty()) {
            int result = JOptionPane.showConfirmDialog(this,
                    "Do you want to save changes before continuing?",
                    "Unsaved Changes",
                    JOptionPane.YES_NO_CANCEL_OPTION);
            
            if (result == JOptionPane.YES_OPTION) {
                saveFileAction();
                return true;
            } else if (result == JOptionPane.NO_OPTION) {
                return true;
            } else {
                return false; // Cancel
            }
        }
        return true;
    }
    
    private void showFontDialog() {
        FontDialog fontDialog = new FontDialog(this, currentFont);
        fontDialog.setVisible(true);
        
        if (fontDialog.isOkPressed()) {
            currentFont = fontDialog.getSelectedFont();
            textArea.setFont(currentFont);
        }
    }
    
    private void showColorDialog() {
        Color newColor = JColorChooser.showDialog(this, "Choose Text Color", currentColor);
        if (newColor != null) {
            currentColor = newColor;
            textArea.setForeground(currentColor);
        }
    }
    
    private void showAboutDialog() {
        String aboutMessage = "Advanced Notepad Application\n\n" +
                             "Created by: Bhanura Waduge\n" +
                             "Student ID: 2021s18702\n" +
                             "Index No: 16355\n\n" +
                             "Features:\n" +
                             "• File operations (New, Open, Save)\n" +
                             "• Edit operations (Cut, Copy, Paste)\n" +
                             "• Font customization\n" +
                             "• Text color selection\n" +
                             "• Keyboard shortcuts\n" +
                             "• User-friendly interface\n\n" +
                             "Built with Java Swing\n" +
                             "Version 2.0";
        
        JOptionPane.showMessageDialog(this,
                aboutMessage,
                "About Advanced Notepad",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Custom Font Dialog Class
    class FontDialog extends JDialog {
        private JList<String> fontList;
        private JList<String> styleList;
        private JList<Integer> sizeList;
        private JLabel previewLabel;
        private Font selectedFont;
        private boolean okPressed = false;
        
        public FontDialog(Frame parent, Font initialFont) {
            super(parent, "Font Selection", true);
            this.selectedFont = initialFont;
            initDialog();
        }
        
        private void initDialog() {
            setLayout(new BorderLayout());
            setSize(500, 400);
            setLocationRelativeTo(getParent());
            
            // Font names
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            String[] fontNames = ge.getAvailableFontFamilyNames();
            fontList = new JList<>(fontNames);
            fontList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            fontList.setSelectedValue(selectedFont.getName(), true);
            
            // Font styles
            String[] styleNames = {"Plain", "Bold", "Italic", "Bold Italic"};
            styleList = new JList<>(styleNames);
            styleList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            styleList.setSelectedIndex(selectedFont.getStyle());
            
            // Font sizes
            Integer[] sizes = {8, 9, 10, 11, 12, 14, 16, 18, 20, 24, 28, 32, 36, 48, 72};
            sizeList = new JList<>(sizes);
            sizeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            sizeList.setSelectedValue(selectedFont.getSize(), true);
            
            // Preview label
            previewLabel = new JLabel("Sample Text");
            previewLabel.setFont(selectedFont);
            previewLabel.setHorizontalAlignment(SwingConstants.CENTER);
            previewLabel.setBorder(BorderFactory.createTitledBorder("Preview"));
            previewLabel.setPreferredSize(new Dimension(0, 60));
            
            // Add listeners
            fontList.addListSelectionListener(e -> updatePreview());
            styleList.addListSelectionListener(e -> updatePreview());
            sizeList.addListSelectionListener(e -> updatePreview());
            
            // Layout
            JPanel listsPanel = new JPanel(new GridLayout(1, 3, 5, 5));
            
            JPanel fontPanel = new JPanel(new BorderLayout());
            fontPanel.setBorder(BorderFactory.createTitledBorder("Font"));
            fontPanel.add(new JScrollPane(fontList));
            
            JPanel stylePanel = new JPanel(new BorderLayout());
            stylePanel.setBorder(BorderFactory.createTitledBorder("Style"));
            stylePanel.add(new JScrollPane(styleList));
            
            JPanel sizePanel = new JPanel(new BorderLayout());
            sizePanel.setBorder(BorderFactory.createTitledBorder("Size"));
            sizePanel.add(new JScrollPane(sizeList));
            
            listsPanel.add(fontPanel);
            listsPanel.add(stylePanel);
            listsPanel.add(sizePanel);
            
            // Buttons
            JPanel buttonPanel = new JPanel(new FlowLayout());
            JButton okButton = new JButton("OK");
            JButton cancelButton = new JButton("Cancel");
            
            okButton.addActionListener(e -> {
                okPressed = true;
                setVisible(false);
            });
            
            cancelButton.addActionListener(e -> setVisible(false));
            
            buttonPanel.add(okButton);
            buttonPanel.add(cancelButton);
            
            add(listsPanel, BorderLayout.CENTER);
            add(previewLabel, BorderLayout.NORTH);
            add(buttonPanel, BorderLayout.SOUTH);
        }
        
        private void updatePreview() {
            String fontName = fontList.getSelectedValue();
            int style = styleList.getSelectedIndex();
            Integer size = sizeList.getSelectedValue();
            
            if (fontName != null && size != null) {
                selectedFont = new Font(fontName, style, size);
                previewLabel.setFont(selectedFont);
            }
        }
        
        public Font getSelectedFont() {
            return selectedFont;
        }
        
        public boolean isOkPressed() {
            return okPressed;
        }
    }
    
    public static void main(String[] args) {
        // Set Look and Feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and show the application
        SwingUtilities.invokeLater(() -> new EnhancedNotepad());
    }
}