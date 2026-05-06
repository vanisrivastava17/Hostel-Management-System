package hostel;

import javax.swing.*;
import java.awt.*;

public class DashboardUI {

    static JPanel mainPanel; // important

    public static void main(String[] args) {

        JFrame frame = new JFrame("Hostel Management System");
        frame.setSize(750, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(25, 45, 70));
        sidebar.setPreferredSize(new Dimension(200, 500));
        sidebar.setLayout(null);

        JButton addBtn = createButton("Add Student");
        addBtn.setBounds(20, 100, 160, 40);
        sidebar.add(addBtn);

        JButton viewBtn = createButton("View Students");
        viewBtn.setBounds(20, 160, 160, 40);
        sidebar.add(viewBtn);

        JButton deleteBtn = createButton("Delete Student");
        deleteBtn.setBounds(20, 220, 160, 40);
        sidebar.add(deleteBtn);

        // MAIN PANEL (dynamic)
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JLabel welcome = new JLabel("Welcome to Dashboard", JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(welcome, BorderLayout.CENTER);

        // Button Actions → SWITCH PANELS
        addBtn.addActionListener(e -> switchPanel(new AddStudentPanel()));
        viewBtn.addActionListener(e -> switchPanel(new ViewStudentsPanel()));
        deleteBtn.addActionListener(e -> switchPanel(new DeleteStudentPanel()));

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(mainPanel, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    // 🔥 SWITCH PANEL METHOD
    public static void switchPanel(JPanel panel) {
        mainPanel.removeAll();
        mainPanel.add(panel, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public static JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        return btn;
    }
}
