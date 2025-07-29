import java.sql.*;

public class IDGenerator {
    public static int getNextAppointmentID() {
        int nextId = 1; // Default starting ID

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/appointment_db",  // Replace with your DB URL
                "vaishnavi",                                    // DB username
                "vaishnavi@1234"                                // DB password
        );
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT MAX(id) FROM appointments")) {

            if (rs.next()) {
                int lastId = rs.getInt(1); // Get the last used ID
                if (!rs.wasNull()) {
                    nextId = lastId + 1;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return nextId;
    }
}
