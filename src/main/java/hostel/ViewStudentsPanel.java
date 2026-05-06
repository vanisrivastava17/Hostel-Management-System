package hostel;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class ViewStudentsPanel extends JPanel {

    DefaultTableModel model;

    public ViewStudentsPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(235, 245, 255));

        // 🔷 HEADER PANEL
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel title = new JLabel("Student Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JButton refreshBtn = new JButton("⟳ Refresh");
        refreshBtn.setFocusPainted(false);
        refreshBtn.setBackground(Color.WHITE);

        headerPanel.add(title, BorderLayout.WEST);
        headerPanel.add(refreshBtn, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // 🔶 CARD PANEL (gives modern look)
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(card, BorderLayout.CENTER);

        // 📊 TABLE
        String[] cols = {"S.No", "ID", "Name", "Room", "Phone", "Fee"};
        model = new DefaultTableModel(cols, 0);

        JTable table = new JTable(model);

        // 🎨 TABLE STYLE
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(180, 220, 255));
        table.setGridColor(new Color(230, 230, 230));

        // HEADER STYLE
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);

        // CENTER ALIGN
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createEmptyBorder());

        card.add(sp, BorderLayout.CENTER);

        // LOAD DATA
        loadData();

        // REFRESH BUTTON
        refreshBtn.addActionListener(e -> {
            model.setRowCount(0);
            loadData();
        });
    }

    // 🔥 LOAD DATA
    private void loadData() {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hostel_db", "root", ""
            );

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            int count = 1;
            while (rs.next()) {
                model.addRow(new Object[]{
                        count++,                    // Serial Number (clean UI)
                        rs.getInt("id"),            // Actual DB ID
                        rs.getString("name"),
                        rs.getInt("room_no"),
                        rs.getString("phone"),
                        rs.getString("fee_status")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error ❌");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error ❌");
        }
    }
}
