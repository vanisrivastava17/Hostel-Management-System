import java.sql.Connection;
import java.sql.DriverManager;

public class TestDB {
    public static void main(String[] args) {
        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hostel_db",
                    "root",
                    ""
            );

            System.out.println("Connected successfully ✅");

        } catch (Exception e) {
            System.out.println("Connection failed ❌");
            e.printStackTrace();
        }
    }
}