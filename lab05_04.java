import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
public class lab05_04 {
    public static void main(String[] args) {
        // 1. สร้าง Frame
        JFrame frame = new JFrame("Program with Save Feature");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        // 2. สร้าง TextArea และ ScrollPane
        JTextArea textArea = new JTextArea(8, 30);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        // 3. สร้างปุ่ม Show และ Save
        JButton button = new JButton("Show message");
        JButton saveButton = new JButton("Save");

        // 4. สร้าง Panel สำหรับรวมปุ่มไว้ด้วยกัน
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(button);
        buttonPanel.add(saveButton);
        // --- Event: กดปุ่ม Show ---
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = textArea.getText();
                JOptionPane.showMessageDialog(frame, text,
                        "Your message: ", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // --- Event: กดปุ่ม Save ---
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    // กำหนด Path ไปที่ D:\message.txt ตามโจทย์
                    FileWriter writer = new FileWriter("D:\\message.txt");
                    writer.write(textArea.getText());
                    writer.close();

                    JOptionPane.showMessageDialog(frame, "Saved successfully to D:\\message.txt");
                } catch (IOException ex) {
                    // แจ้งเตือนกรณีไม่มี Drive D: หรือไม่มีสิทธิ์เขียนไฟล์
                    JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        // 5. จัด Layout (สำคัญ: ต้อง add buttonPanel ไม่ใช่ add แค่ button)
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH); // นำ Panel ที่รวม 2 ปุ่มมาวางด้านล่าง
        // 6. แสดงหน้าจอ
        frame.setVisible(true);
    }
}

