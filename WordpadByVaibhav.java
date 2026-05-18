import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class WordpadByVaibhav extends JFrame implements ActionListener {
    
    JTextArea documentArea;
    JFrame appWindow;
    boolean isDarkMode = false; 

    public WordpadByVaibhav() {
        appWindow = new JFrame("Vaibhav Mishra's Notepad - 23BCE10616 - My Mini WordPad v1");
        
        Color grayishSkin = new Color(205, 190, 180); 
        appWindow.getContentPane().setBackground(grayishSkin);

        documentArea = new JTextArea();
        
        String welcomeArt = 
            " __          __  _                            \n" +
            " \\ \\        / / | |                           \n" +
            "  \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___   \n" +
            "   \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\  \n" +
            "    \\  /\\  /  __/ | (_| (_) | | | | | |  __/  \n" +
            "     \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|  \n" +
            "\n\n" +
            "          Click on 'Extras' and then 'Clear'\n" +
            "       to clear the screen and start your file!   ";
            
        documentArea.setText(welcomeArt);
        documentArea.setFont(new Font("Monospaced", Font.BOLD, 16));
        
        JScrollPane scrollView = new JScrollPane(documentArea);
        scrollView.getViewport().setBackground(grayishSkin);
        scrollView.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JMenuBar topNav = new JMenuBar();
        topNav.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 12)); 
        topNav.setBackground(grayishSkin);
        topNav.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        Font largeNavFont = new Font("SansSerif", Font.BOLD, 22); 
        Font menuItemFont = new Font("SansSerif", Font.PLAIN, 18); 

        JMenu fileOptions = new JMenu("File");
        fileOptions.setFont(largeNavFont);
        JMenuItem newDocBtn = new JMenuItem("New");
        JMenuItem openDocBtn = new JMenuItem("Open");
        JMenuItem saveDocBtn = new JMenuItem("Save");
        
        newDocBtn.setFont(menuItemFont);
        openDocBtn.setFont(menuItemFont);
        saveDocBtn.setFont(menuItemFont);
        
        newDocBtn.addActionListener(this);
        openDocBtn.addActionListener(this);
        saveDocBtn.addActionListener(this);
        
        fileOptions.add(newDocBtn);
        fileOptions.add(openDocBtn);
        fileOptions.add(saveDocBtn);

        JMenu editOptions = new JMenu("Edit");
        editOptions.setFont(largeNavFont);
        JMenuItem cutText = new JMenuItem("Cut");
        JMenuItem copyText = new JMenuItem("Copy");
        JMenuItem pasteText = new JMenuItem("Paste");
        
        cutText.setFont(menuItemFont);
        copyText.setFont(menuItemFont);
        pasteText.setFont(menuItemFont);
        
        cutText.addActionListener(this);
        copyText.addActionListener(this);
        pasteText.addActionListener(this);
        
        editOptions.add(cutText);
        editOptions.add(copyText);
        editOptions.add(pasteText);

        JMenu styleOptions = new JMenu("Format");
        styleOptions.setFont(largeNavFont);
        JMenuItem textColorAction = new JMenuItem("Change Text Color");
        JMenuItem textSizeAction = new JMenuItem("Change Font Size");
        
        textColorAction.setFont(menuItemFont);
        textSizeAction.setFont(menuItemFont);
        
        textColorAction.addActionListener(this);
        textSizeAction.addActionListener(this);
        
        styleOptions.add(textColorAction);
        styleOptions.add(textSizeAction);

        JMenu bonusFeatures = new JMenu("Extras");
        bonusFeatures.setFont(largeNavFont);
        JMenuItem themeToggleBtn = new JMenuItem("Toggle Dark Theme");
        JMenuItem clearScreenBtn = new JMenuItem("Clear");
        
        themeToggleBtn.setFont(menuItemFont);
        clearScreenBtn.setFont(menuItemFont);
        
        themeToggleBtn.addActionListener(this);
        clearScreenBtn.addActionListener(this);
        
        bonusFeatures.add(clearScreenBtn);
        bonusFeatures.addSeparator();
        bonusFeatures.add(themeToggleBtn);

        topNav.add(fileOptions);
        topNav.add(editOptions);
        topNav.add(styleOptions);
        topNav.add(bonusFeatures);

        appWindow.setJMenuBar(topNav);
        appWindow.add(scrollView);
        appWindow.setSize(900, 700);
        appWindow.setLocationRelativeTo(null);
        appWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        appWindow.setVisible(true);
    }

    public void actionPerformed(ActionEvent evt) {
        String triggeredAction = evt.getActionCommand();

        if (triggeredAction.equals("Cut")) {
            documentArea.cut();
        } else if (triggeredAction.equals("Copy")) {
            documentArea.copy();
        } else if (triggeredAction.equals("Paste")) {
            documentArea.paste();
        } else if (triggeredAction.equals("New") || triggeredAction.equals("Clear")) {
            documentArea.setText("");
        } else if (triggeredAction.equals("Open")) {
            JFileChooser filePicker = new JFileChooser();
            int choice = filePicker.showOpenDialog(appWindow);
            if (choice == JFileChooser.APPROVE_OPTION) {
                try {
                    File selectedFile = filePicker.getSelectedFile();
                    BufferedReader reader = new BufferedReader(new FileReader(selectedFile));
                    documentArea.read(reader, null);
                    reader.close();
                } catch (Exception err) {
                    JOptionPane.showMessageDialog(appWindow, "Issue reading file: " + err.getMessage());
                }
            }
        } else if (triggeredAction.equals("Save")) {
            JFileChooser fileSaver = new JFileChooser();
            int choice = fileSaver.showSaveDialog(appWindow);
            if (choice == JFileChooser.APPROVE_OPTION) {
                try {
                    File output = fileSaver.getSelectedFile();
                    
                    // --- Sir I tried making a Custom extension checker ---
                    // Automatically add the .vaibhavm extension if the user forgets to type it
                    if (!output.getName().toLowerCase().endsWith(".vaibhavm")) {
                        output = new File(output.getParentFile(), output.getName() + ".vaibhavm");
                    }
                    // ------------------------------------------------
                    
                    BufferedWriter writer = new BufferedWriter(new FileWriter(output));
                    documentArea.write(writer);
                    writer.close();
                } catch (Exception err) {
                    JOptionPane.showMessageDialog(appWindow, "Issue saving file: " + err.getMessage());
                }
            }
        } else if (triggeredAction.equals("Change Text Color")) {
            Color pickedColor = JColorChooser.showDialog(appWindow, "Pick a Color", documentArea.getForeground());
            if (pickedColor != null) {
                documentArea.setForeground(pickedColor);
            }
        } else if (triggeredAction.equals("Change Font Size")) {
            String inputSize = JOptionPane.showInputDialog(appWindow, "Enter size (e.g., 12, 16, 20):", "16");
            if (inputSize != null && !inputSize.trim().isEmpty()) {
                try {
                    int newSize = Integer.parseInt(inputSize);
                    Font activeFont = documentArea.getFont();
                    documentArea.setFont(new Font(activeFont.getFamily(), activeFont.getStyle(), newSize));
                } catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(appWindow, "Invalid number provided.");
                }
            }
        } else if (triggeredAction.equals("Toggle Dark Theme")) {
            if (!isDarkMode) {
                documentArea.setBackground(new Color(43, 43, 43));
                documentArea.setForeground(new Color(230, 230, 230));
                documentArea.setCaretColor(Color.WHITE);
                isDarkMode = true;
            } else {
                documentArea.setBackground(Color.WHITE);
                documentArea.setForeground(Color.BLACK);
                documentArea.setCaretColor(Color.BLACK);
                isDarkMode = false;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new WordpadByVaibhav();
            }
        });
    }
}