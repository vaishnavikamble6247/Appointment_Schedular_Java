

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class RescheduleFrame extends JFrame {

    public RescheduleFrame() {
        setTitle("Reschedule Appointment");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH); // Use your existing nav bar

        JPanel backgroundPanel = new JPanel();
        backgroundPanel.setBackground(new Color(200, 230, 255));
        backgroundPanel.setLayout(new GridBagLayout());

        JPanel glassPanel = new JPanel();
        glassPanel.setPreferredSize(new Dimension(500, 400));
        glassPanel.setBackground(new Color(255, 255, 255, 220));
        glassPanel.setLayout(new GridLayout(5, 1, 20, 15));
        glassPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Reschedule Appointment");
        title.setFont(new Font("Poppins", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setForeground(new Color(30, 60, 114));

        JTextField appointmentIdField = new JTextField();
        appointmentIdField.setBorder(BorderFactory.createTitledBorder("Appointment ID"));

        JTextField newDateField = new JTextField();
        newDateField.setBorder(BorderFactory.createTitledBorder("New Date (YYYY-MM-DD)"));

        JTextField newTimeField = new JTextField();
        newTimeField.setBorder(BorderFactory.createTitledBorder("New Time Slot (e.g. 10:00 AM - 11:00 AM)"));

        JButton rescheduleBtn = new JButton("Reschedule");
        rescheduleBtn.setBackground(new Color(30, 60, 114));
        rescheduleBtn.setForeground(Color.WHITE);
        rescheduleBtn.setFont(new Font("Poppins", Font.BOLD, 16));

        rescheduleBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String apptId = appointmentIdField.getText().trim();
                String newDate = newDateField.getText().trim();
                String newTime = newTimeField.getText().trim();

                if (apptId.isEmpty() || newDate.isEmpty() || newTime.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields.", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    int appointmentId = Integer.parseInt(apptId);

                    // Load JDBC driver (optional for newer JDBC versions)
                    Class.forName("com.mysql.cj.jdbc.Driver");

                    try (Connection conn = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/appointment_db",
                            "vaishnavi",
                            "vaishnavi@1234"
                    )) {
                        String sql = "UPDATE appointments SET date = ?, time = ? WHERE id = ?";
                        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                            pstmt.setString(1, newDate);
                            pstmt.setString(2, newTime);
                            pstmt.setInt(3, appointmentId);

                            int rows = pstmt.executeUpdate();
                            if (rows > 0) {
                                JOptionPane.showMessageDialog(null, "Appointment " + appointmentId + " rescheduled to " + newDate + " at " + newTime, "Success", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(null, "No appointment found with ID " + appointmentId, "Not Found", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Appointment ID must be a number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                } catch (ClassNotFoundException ex) {
                    JOptionPane.showMessageDialog(null, "MySQL JDBC Driver not found.", "Driver Error", JOptionPane.ERROR_MESSAGE);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "SQL Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        glassPanel.add(title);
        glassPanel.add(appointmentIdField);
        glassPanel.add(newDateField);
        glassPanel.add(newTimeField);
        glassPanel.add(rescheduleBtn);

        backgroundPanel.add(glassPanel);
        add(backgroundPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RescheduleFrame::new);
    }
}
