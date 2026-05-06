package hostel;

import java.sql.*;

public class ViewStudents {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hostel_db",
                    "root",
                    ""
            );

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("room_no") + " | " +
                                rs.getString("phone") + " | " +
                                rs.getString("fee_status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
