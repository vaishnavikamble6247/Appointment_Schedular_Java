import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

public class AboutUsFrame extends JFrame {

    private JTextPane content;

    public AboutUsFrame() {
        setTitle("About Us");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);
        // Navigation Bar
//        JPanel navBar = new JPanel();
//        navBar.setBackground(new Color(25, 42, 86));
//        navBar.setLayout(new FlowLayout(FlowLayout.LEFT, 30, 15));

        String[] navItems = {"Home", "About Us", "Appointments", "Logout"};
        for (String item : navItems) {
            JLabel label = new JLabel(item);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Poppins", Font.BOLD, 16));
           // navBar.add(label);
        }
       // add(navBar, BorderLayout.NORTH);

        // Main Panel with background
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(224, 242, 254));
        mainPanel.setLayout(new GridBagLayout());

        // Transparent Info Box
        JPanel aboutBox = new JPanel();
        aboutBox.setPreferredSize(new Dimension(750, 450));
        aboutBox.setBackground(new Color(255, 255, 255, 220));
        aboutBox.setLayout(new BorderLayout(20, 20));
        aboutBox.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("About Us", SwingConstants.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 30));
        title.setForeground(new Color(0, 0, 128));

        content = new JTextPane();
        content.setFont(new Font("Poppins", Font.PLAIN, 17));
        content.setForeground(new Color(40, 55, 71));
        content.setOpaque(false);
        content.setEditable(false);

        aboutBox.add(title, BorderLayout.NORTH);
        aboutBox.add(new JScrollPane(content), BorderLayout.CENTER);

        mainPanel.add(aboutBox);
        add(mainPanel, BorderLayout.CENTER);

        animateFeatures();

        setVisible(true);
    }

    private void animateFeatures() {
        String[] lines = {
                "Welcome to the Appointment Scheduler System!\n\n",
                "• Easy booking and management of appointments.\n\n",
                "• Supports Doctors, Lawyers, and Consultants.\n\n",
                "• Reschedule or cancel appointments anytime.\n\n",
                "• View complete appointment history.\n\n",
                "• Timely reminders and email notifications.\n\n",
                "• View and choose from available time slots in real-time.\n\n"
        };

        StyledDocument doc = content.getStyledDocument();

        // Define regular and bold styles
        Style regular = content.addStyle("regular", null);
        StyleConstants.setFontFamily(regular, "Poppins");
        StyleConstants.setFontSize(regular, 17);

        Style bold = content.addStyle("bold", null);
        StyleConstants.setFontFamily(bold, "Poppins");
        StyleConstants.setFontSize(bold, 17);
        StyleConstants.setBold(bold, true);

        new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                for (int i = 0; i < lines.length; i++) {
                    Thread.sleep(1100);
                    publish(lines[i]);
                }
                return null;
            }

            @Override
            protected void process(java.util.List<String> chunks) {
                for (int i = 0; i < chunks.size(); i++) {
                    try {
                        String line = chunks.get(i);
                        Style style = doc.getLength() == 0 ? bold : regular;
                        doc.insertString(doc.getLength(), line, style);
                    } catch (BadLocationException e) {
                        e.printStackTrace();
                    }
                }
            }
        }.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AboutUsFrame::new);
    }
}
