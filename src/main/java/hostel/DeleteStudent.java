package hostel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteStudent {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hostel_db",
                    "root",
                    ""
            );

            String query = "DELETE FROM students WHERE id = ?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, 1); // change id if needed

            pst.executeUpdate();

            System.out.println("Student deleted successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}