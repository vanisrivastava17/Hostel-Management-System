package hostel;

import javax.swing.*;
import java.awt.*;

public class LoginUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Hostel Management Login");
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 🔥 Main Panel with Gradient Effect
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color c1 = new Color(58, 123, 213);
                Color c2 = new Color(0, 210, 255);
                GradientPaint gp = new GradientPaint(0, 0, c1, 0, getHeight(), c2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);
        frame.setContentPane(panel);

        // 🔷 Title
        JLabel title = new JLabel("Hostel Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBounds(80, 40, 350, 30);
        panel.add(title);

        JLabel subtitle = new JLabel("Login to Continue");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(Color.WHITE);
        subtitle.setBounds(170, 80, 200, 20);
        panel.add(subtitle);

        // 🔶 Card Panel (White Box)
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(80, 120, 340, 200);
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.add(card);

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(30, 20, 100, 20);
        card.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(30, 40, 280, 30);
        card.add(userField);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(30, 80, 100, 20);
        card.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(30, 100, 280, 30);
        card.add(passField);

        // 👁 Show Password Checkbox
        JCheckBox showPass = new JCheckBox("Show Password");
        showPass.setBounds(30, 130, 150, 20);
        showPass.setBackground(Color.WHITE);
        card.add(showPass);

        showPass.addActionListener(e -> {
            if (showPass.isSelected()) {
                passField.setEchoChar((char) 0);
            } else {
                passField.setEchoChar('*');
            }
        });

        // 🔥 Login Button
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(100, 155, 140, 30);
        loginBtn.setBackground(new Color(58, 123, 213));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        card.add(loginBtn);

        // 🔐 Login Logic + Exception Handling
        loginBtn.addActionListener(e -> {
            try {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Fields cannot be empty ❌");
                }
                else if (username.equals("admin") && password.equals("1234")) {
                    JOptionPane.showMessageDialog(frame, "Login Successful ✅");

                    frame.dispose();
                    DashboardUI.main(null);
                }
                else {
                    JOptionPane.showMessageDialog(frame, "Invalid Credentials ❌");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error during login ❌");
            }
        });

        // Show UI safely
        try {
            frame.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error opening UI ❌");
        }
    }
}
