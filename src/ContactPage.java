import javax.swing.*;
import java.awt.*;

public class ContactPage extends JFrame {

    public ContactPage() {
        setTitle("Contact Us");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);
        // Navigation Bar
//        JPanel navBar = new JPanel();
//        navBar.setBackground(new Color(25, 42, 86)); // Navy Blue
//        navBar.setLayout(new FlowLayout(FlowLayout.LEFT, 30, 15));

       String[] navItems = {"Home", "About Us", "Appointments", "Logout"};
        for (String item : navItems) {
            JLabel label = new JLabel(item);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Poppins", Font.BOLD, 16));
           // navBar.add(label);
        }
      //  add(navBar, BorderLayout.NORTH);

        // Background Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(236, 240, 241)); // Light grey
        mainPanel.setLayout(new GridBagLayout());

        // Contact Info Panel
        JPanel contactPanel = new JPanel();
        contactPanel.setPreferredSize(new Dimension(700, 400));
        contactPanel.setBackground(new Color(255, 255, 255, 220)); // Transparent white
        contactPanel.setLayout(new BorderLayout(20, 20));
        contactPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Contact Us", SwingConstants.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 30));
        title.setForeground(new Color(0, 0, 128)); // Navy Blue

        JTextArea contactInfo = new JTextArea(
                "Need help or have questions?\n\n" +
                        "📧 Email: support@appointmentscheduler.com\n" +
                        "📞 Phone: +1 (123) 456-7890\n" +
                        "🌐 Website: www.appointmentscheduler.com\n" +
                        "🏢 Office Hours: Mon - Fri (9:00 AM - 6:00 PM)\n\n" +
                        "Our team is here to help you manage your bookings and provide support whenever needed."
        );
        contactInfo.setFont(new Font("Poppins", Font.PLAIN, 17));
        contactInfo.setForeground(new Color(44, 62, 80));
        contactInfo.setOpaque(false);
        contactInfo.setEditable(false);
        contactInfo.setLineWrap(true);
        contactInfo.setWrapStyleWord(true);

        contactPanel.add(title, BorderLayout.NORTH);
        contactPanel.add(contactInfo, BorderLayout.CENTER);

        mainPanel.add(contactPanel);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ContactPage::new);
    }
}
