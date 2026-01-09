import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
public class lab05_08 {
    private JFrame frame;
    private JTextArea textArea;
    private JFileChooser fileChooser;
    private File currentFile = null;
    public lab05_08() {

        frame = new JFrame("Simple Text Editor");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        createMenuBar();
        
        fileChooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Text Files (*.txt)", "txt");
        fileChooser.setFileFilter(filter);
        frame.setVisible(true);
    }
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        JMenuItem exitItem = new JMenuItem("Exit");
        // เพิ่ม Shortcut Keys
        newItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        openItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, ActionEvent.CTRL_MASK));
        saveItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        // --- Action: New ---
        newItem.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
            frame.setTitle("Simple Text Editor - New File");
        });
        // --- Action: Open ---
        openItem.addActionListener(e -> {
            int result = fileChooser.showOpenDialog(frame);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                openFile(file);
            }
        });
        // --- Action: Save ---
        saveItem.addActionListener(e -> {
            if (currentFile != null) {
                saveToFile(currentFile);
            } else {
                saveAs();
            }
        });
        // --- Action: Save As ---
        saveAsItem.addActionListener(e -> saveAs());
        // --- Action: Exit ---
        exitItem.addActionListener(e -> System.exit(0));
        // ประกอบเมนู
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);
    }
    private void openFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            textArea.read(reader, null); // วิธีที่ง่ายในการโหลดไฟล์เข้า JTextArea
            currentFile = file;
            frame.setTitle("Simple Text Editor - " + file.getName());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error opening file", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void saveAs() {
        int result = fileChooser.showSaveDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            // ตรวจสอบและเติม .txt ให้อัตโนมัติถ้าไม่มี
            if (!file.getName().toLowerCase().endsWith(".txt")) {
                file = new File(file.getAbsolutePath() + ".txt");
            }
            saveToFile(file);
        }
    }
    private void saveToFile(File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            textArea.write(writer); // วิธีที่ง่ายในการบันทึกจาก JTextArea ลงไฟล์
            currentFile = file;
            frame.setTitle("Simple Text Editor - " + file.getName());
            JOptionPane.showMessageDialog(frame, "File saved successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving file", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void main(String[] args) {
        // ใช้คำสั่งนี้เพื่อให้หน้าต่างโปรแกรมดูสวยงามตามระบบปฏิบัติการ
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        new lab05_08();
    }
}

