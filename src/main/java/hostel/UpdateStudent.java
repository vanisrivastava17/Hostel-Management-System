package hostel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateStudent {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hostel_db",
                    "root",
                    ""
            );

            String query = "UPDATE students SET fee_status = ? WHERE id = ?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "Unpaid");
            pst.setInt(2, 1); // change id if needed

            pst.executeUpdate();

            System.out.println("Student updated successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}