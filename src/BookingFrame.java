
import com.itextpdf.text.Anchor;
import com.itextpdf.text.Document;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.*;
import java.awt.*;
import java.io.FileOutputStream;
import java.net.URLEncoder;
import java.sql.*;
import java.time.LocalDate;

public class BookingFrame extends JFrame {
    private JTextField venueField;

    public BookingFrame(String username) {
        setTitle("Book Appointment");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);

        int appointmentId = IDGenerator.getNextAppointmentID();

        JPanel backgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image bg = new ImageIcon("assets/booking_background.jpg").getImage();
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new GridBagLayout());

        JPanel bookingPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 230));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            }
        };
        bookingPanel.setOpaque(false);
        bookingPanel.setPreferredSize(new Dimension(500, 650));
        bookingPanel.setLayout(new GridBagLayout());
        bookingPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 10, 15, 10);

        JLabel idLabel = new JLabel("Appointment ID: " + appointmentId);
        idLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        idLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bookingPanel.add(idLabel, gbc);

        gbc.gridy = 1;
        JLabel title = new JLabel("Book Your Appointment");
        title.setFont(new Font("Poppins", Font.BOLD, 24));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bookingPanel.add(title, gbc);

        gbc.gridy++;
        JComboBox<String> professionalType = new JComboBox<>(new String[]{
                "Select Professional", "Doctor", "Lawyer", "Counselor"
        });
        professionalType.setFont(new Font("Poppins", Font.PLAIN, 16));
        bookingPanel.add(professionalType, gbc);

        gbc.gridy++;
        JTextField dateField = new JTextField(LocalDate.now().toString());
        dateField.setFont(new Font("Poppins", Font.PLAIN, 16));
        dateField.setBorder(BorderFactory.createTitledBorder("Select Date (e.g., 2025-05-01)"));
        bookingPanel.add(dateField, gbc);

        gbc.gridy++;
        JComboBox<String> slotDropdown = new JComboBox<>(new String[]{
                "Select Time Slot", "10:00 AM", "11:00 AM", "1:00 PM", "3:00 PM", "5:00 PM"
        });
        slotDropdown.setFont(new Font("Poppins", Font.PLAIN, 16));
        bookingPanel.add(slotDropdown, gbc);

        gbc.gridy++;
        venueField = new JTextField();
        venueField.setFont(new Font("Poppins", Font.PLAIN, 16));
        venueField.setBorder(BorderFactory.createTitledBorder("Enter Appointment Venue"));
        bookingPanel.add(venueField, gbc);

        gbc.gridy++;
        JButton bookButton = new JButton("Book Now");
        bookButton.setFont(new Font("Poppins", Font.BOLD, 18));
        bookButton.setBackground(new Color(33, 150, 243));
        bookButton.setForeground(Color.WHITE);
        bookButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bookingPanel.add(bookButton, gbc);

        gbc.gridy++;
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setOpaque(false);
        JButton locationButton = new JButton("Check Location");
        JButton pdfButton = new JButton("Download PDF");
        btnPanel.add(locationButton);
        btnPanel.add(pdfButton);
        bookingPanel.add(btnPanel, gbc);

        // ✅ JDBC Booking Logic
        bookButton.addActionListener(e -> {
            String selectedType = (String) professionalType.getSelectedItem();
            String selectedDate = dateField.getText();
            String selectedTime = (String) slotDropdown.getSelectedItem();
            String venue = venueField.getText();

            if (selectedType.equals("Select Professional") || selectedTime.equals("Select Time Slot")
                    || selectedDate.isEmpty() || venue.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all fields correctly.");
                return;
            }

            try (Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/appointment_db", // ✅ Replace with your DB name
                    "vaishnavi", // ✅ Your MySQL username
                    "vaishnavi@1234" // ✅ Your MySQL password
            );
                 PreparedStatement stmt = conn.prepareStatement(
                         "INSERT INTO appointments (id, username, professional_type, date, time, venue) VALUES (?, ?, ?, ?, ?, ?)")) {

                stmt.setInt(1, appointmentId);
                stmt.setString(2, username);
                stmt.setString(3, selectedType);
                stmt.setDate(4, Date.valueOf(selectedDate));
                stmt.setString(5, selectedTime);
                stmt.setString(6, venue);
                stmt.executeUpdate();

                JOptionPane.showMessageDialog(null, "Appointment Booked Successfully!");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Booking failed: " + ex.getMessage());
            }

        });

        locationButton.addActionListener(e -> {
            try {
                String venue = venueField.getText();
                if (venue.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Enter venue first.");
                    return;
                }
                String url = "https://www.google.com/maps/search/?api=1&query=" +
                        URLEncoder.encode(venue, "UTF-8");
                Desktop.getDesktop().browse(java.net.URI.create(url));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        pdfButton.addActionListener(e -> {
            try {
                String selectedType = (String) professionalType.getSelectedItem();
                String selectedDate = dateField.getText();
                String selectedTime = (String) slotDropdown.getSelectedItem();
                String venue = venueField.getText();

                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream("Appointment_" + appointmentId + ".pdf"));
                document.open();

                com.itextpdf.text.Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
                com.itextpdf.text.Font infoFont = FontFactory.getFont(FontFactory.HELVETICA, 14);

                document.add(new Paragraph("Appointment Confirmation", titleFont));
                document.add(new Paragraph("Appointment ID: " + appointmentId, infoFont));
                document.add(new Paragraph("Username: " + username, infoFont));
                document.add(new Paragraph("Professional: " + selectedType, infoFont));
                document.add(new Paragraph("Date: " + selectedDate, infoFont));
                document.add(new Paragraph("Time: " + selectedTime, infoFont));
                document.add(new Paragraph("Venue: " + venue, infoFont));
                document.add(new Paragraph(" "));

                String mapsLink = "https://www.google.com/maps/search/?api=1&query=" +
                        URLEncoder.encode(venue, "UTF-8");

                Anchor link = new Anchor("Click here to view venue on Google Maps", infoFont);
                link.setReference(mapsLink);
                document.add(link);

                document.close();

                JOptionPane.showMessageDialog(null, "PDF Downloaded Successfully!");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Failed to generate PDF.");
            }

        });

        backgroundPanel.add(bookingPanel);
        add(backgroundPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BookingFrame("sampleuser"));
    }
}
