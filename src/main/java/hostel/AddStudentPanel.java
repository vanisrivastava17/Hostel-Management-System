package hostel;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddStudentPanel extends JPanel {

    public AddStudentPanel() {

        setLayout(null);
        setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Add Student");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(200, 30, 200, 30);
        add(title);

        JTextField nameField = new JTextField();
        nameField.setBounds(200, 100, 200, 30);
        add(nameField);

        JTextField roomField = new JTextField();
        roomField.setBounds(200, 150, 200, 30);
        add(roomField);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(200, 200, 200, 30);
        add(phoneField);

        JComboBox<String> statusBox = new JComboBox<>(new String[]{"Paid", "Unpaid"});
        statusBox.setBounds(200, 250, 200, 30);
        add(statusBox);

        // Name
        add(new JLabel("Name:")).setBounds(120, 100, 100, 30);

// Room
        add(new JLabel("Room No:")).setBounds(120, 150, 100, 30);

// Phone
        add(new JLabel("Phone:")).setBounds(120, 200, 100, 30);

// Status
        add(new JLabel("Fee Status:")).setBounds(120, 250, 100, 30);

        JButton btn = new JButton("Add Student");
        btn.setBounds(220, 310, 150, 35);
        add(btn);

        btn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int room = Integer.parseInt(roomField.getText());

                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/hostel_db", "root", ""
                );

                String q = "INSERT INTO students (name, room_no, phone, fee_status) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(q);
                pst.setString(1, name);
                pst.setInt(2, room);
                pst.setString(3, phoneField.getText());
                pst.setString(4, statusBox.getSelectedItem().toString());

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Added ✅");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error ❌");
            }
        });
    }
}
