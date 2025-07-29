
import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.util.Properties;

public class ReminderFrame extends JFrame {

    // EMAIL credentials
    private static final String EMAIL_USERNAME = "vaishnavikamble2013@gmail.com";
    private static final String EMAIL_PASSWORD = "epem jrck ailr yibq"; // from Google App Password

    public ReminderFrame() {
        setTitle("Appointment Reminder");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);

        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image bg = new ImageIcon("assets/reminder_bg.jpg").getImage();
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        mainPanel.setLayout(new GridBagLayout());

        JPanel formPanel = new JPanel();
        formPanel.setPreferredSize(new Dimension(550, 500));
        formPanel.setBackground(new Color(0, 0, 0, 180));
        formPanel.setLayout(new GridLayout(7, 1, 15, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Send Appointment Reminder");
        title.setFont(new Font("Poppins", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JTextField usernameField = new JTextField();
        usernameField.setBorder(BorderFactory.createTitledBorder("Username"));

        JTextField phoneField = new JTextField();
        phoneField.setBorder(BorderFactory.createTitledBorder("Phone Number"));

        JTextField emailField = new JTextField();
        emailField.setBorder(BorderFactory.createTitledBorder("Email"));

        JTextField appointmentIdField = new JTextField();
        appointmentIdField.setBorder(BorderFactory.createTitledBorder("Appointment ID"));

        JButton sendReminderBtn = new JButton("Send Reminder");
        sendReminderBtn.setBackground(new Color(33, 150, 243));
        sendReminderBtn.setForeground(Color.WHITE);
        sendReminderBtn.setFont(new Font("Poppins", Font.BOLD, 16));

        sendReminderBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String phone = phoneField.getText();
                String email = emailField.getText();
                String appointmentId = appointmentIdField.getText();
                String bookingDate = new Date().toString();

                // Send Email
                try {
                    Properties props = new Properties();
                    props.put("mail.smtp.auth", "true");
                    props.put("mail.smtp.starttls.enable", "true");
                    props.put("mail.smtp.host", "smtp.gmail.com");
                    props.put("mail.smtp.port", "587");

                    Session session = Session.getInstance(props, new Authenticator() {
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(EMAIL_USERNAME, EMAIL_PASSWORD);
                        }
                    });

                    javax.mail.Message message = new MimeMessage(session);
                    message.setFrom(new InternetAddress(EMAIL_USERNAME));
                    message.setRecipients(javax.mail.Message.RecipientType.TO, InternetAddress.parse(email));
                    message.setSubject("Appointment Reminder");
                    message.setText("Hi " + username + ",\n\nThis is a reminder for your appointment.\n\n" +
                            "Appointment ID: " + appointmentId + "\nDate: " + bookingDate + "\n\nRegards,\nClinic");

                    Transport.send(message);
                    JOptionPane.showMessageDialog(null, "Reminder sent successfully!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Email sending failed: " + ex.getMessage());
                }
            }
        });

        formPanel.add(title);
        formPanel.add(usernameField);
        formPanel.add(phoneField);
        formPanel.add(emailField);
        formPanel.add(appointmentIdField);
        formPanel.add(sendReminderBtn);

        mainPanel.add(formPanel);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ReminderFrame::new);
    }
}
