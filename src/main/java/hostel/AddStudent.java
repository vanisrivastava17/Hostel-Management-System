package hostel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class AddStudent {
    public static void main(String[] args) {
        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hostel_db",
                    "root",
                    ""
            );

            // Insert query
            String query = "INSERT INTO students (name, room_no, phone, fee_status) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "Vijay");
            pst.setInt(2, 101);
            pst.setString(3, "9876543210");
            pst.setString(4, "Paid");

            pst.executeUpdate();

            System.out.println("Student added successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
