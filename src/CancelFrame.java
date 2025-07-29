import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class CancelFrame extends JFrame {

    // JDBC credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/appointment_db";
    private static final String DB_USER = "vaishnavi";
    private static final String DB_PASSWORD = "vaishnavi@1234";

    public CancelFrame() {
        setTitle("Cancel Appointment");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH); // Assuming you have this class

        JPanel backgroundPanel = new JPanel(new GridBagLayout());
        backgroundPanel.setBackground(new Color(245, 245, 245));

        JPanel cancelPanel = new JPanel(new GridLayout(3, 1, 15, 10));
        cancelPanel.setPreferredSize(new Dimension(400, 200));
        cancelPanel.setBackground(new Color(255, 255, 255, 230));
        cancelPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Cancel Appointment", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JTextField appointmentIdField = new JTextField();
        appointmentIdField.setBorder(BorderFactory.createTitledBorder("Appointment ID"));

        JButton cancelBtn = new JButton("Cancel Appointment");
        cancelBtn.setBackground(new Color(220, 53, 69));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));

        cancelBtn.addActionListener((ActionEvent e) -> {
            String appointmentId = appointmentIdField.getText().trim();

            if (appointmentId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Appointment ID is required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String deleteQuery = "DELETE FROM appointments WHERE id = ?";
                try (PreparedStatement ps = conn.prepareStatement(deleteQuery)) {
                    ps.setInt(1, Integer.parseInt(appointmentId));
                    int rowsAffected = ps.executeUpdate();

                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(this, "Appointment cancelled successfully!");
                        appointmentIdField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "No appointment found with the provided ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelPanel.add(title);
        cancelPanel.add(appointmentIdField);
        cancelPanel.add(cancelBtn);

        backgroundPanel.add(cancelPanel);
        add(backgroundPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CancelFrame::new);
    }
}
