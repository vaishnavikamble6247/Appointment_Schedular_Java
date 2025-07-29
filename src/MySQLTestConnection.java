import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLTestConnection {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/appointment_db"; // Replace with your DB name
        String user = "vaishnavi"; // Replace with your MySQL username
        String password = "vaishnavi@1234"; // Replace with your MySQL password

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Trying to connect to MySQL database...");

            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connection successful: " + conn);

            conn.close();
            System.out.println("Connection closed.");

        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Connection failed.");
            e.printStackTrace();
        }
    }
}
