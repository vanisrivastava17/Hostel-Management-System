package hostel;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteStudentPanel extends JPanel {

    public DeleteStudentPanel() {

        setLayout(null);
        setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Delete Student");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(200, 30, 200, 30);
        add(title);

        JLabel label = new JLabel("Enter ID:");
        label.setBounds(150, 120, 100, 30);
        add(label);

        JTextField field = new JTextField();
        field.setBounds(250, 120, 150, 30);
        add(field);

        JButton btn = new JButton("Delete");
        btn.setBounds(250, 180, 120, 35);
        add(btn);

        btn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(field.getText());

                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/hostel_db", "root", ""
                );

                String q = "DELETE FROM students WHERE id=?";
                PreparedStatement pst = con.prepareStatement(q);
                pst.setInt(1, id);

                int rows = pst.executeUpdate();

                if (rows > 0)
                    JOptionPane.showMessageDialog(this, "Deleted ✅");
                else
                    JOptionPane.showMessageDialog(this, "ID not found ❌");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid ID ❌");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error ❌");
            }
        });
    }
}
