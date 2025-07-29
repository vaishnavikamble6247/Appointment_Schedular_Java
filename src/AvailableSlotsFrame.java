import javax.swing.*;
import java.awt.*;

public class AvailableSlotsFrame extends JFrame {

    public AvailableSlotsFrame() {
        setTitle("Available Time Slots");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);

        // Top Menu Bar
//        JPanel navBar = new JPanel();
//        navBar.setBackground(new Color(33, 37, 41));
//        navBar.setLayout(new FlowLayout(FlowLayout.LEFT, 40, 15));

        String[] navItems = {"Home", "About Us", "Book", "Reschedule", "Cancel", "History", "Logout"};
        for (String item : navItems) {
            JLabel navLabel = new JLabel(item);
            navLabel.setForeground(Color.WHITE);
            navLabel.setFont(new Font("Poppins", Font.BOLD, 16));
       //     navBar.add(navLabel);
        }

       // add(navBar, BorderLayout.NORTH);

        // Background Panel
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image bg = new ImageIcon("assets/slots_bg.jpg").getImage();
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        mainPanel.setLayout(new GridBagLayout());

        // Floating Slots Panel
        JPanel slotPanel = new JPanel();
        slotPanel.setPreferredSize(new Dimension(700, 450));
        slotPanel.setBackground(new Color(255, 255, 255, 235));
        slotPanel.setLayout(new BorderLayout(15, 15));
        slotPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Available Time Slots");
        title.setFont(new Font("Poppins", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        slotPanel.add(title, BorderLayout.NORTH);

        // Time slots - example grid
        String[] timeSlots = {
                "09:00 AM", "09:30 AM", "10:00 AM", "10:30 AM",
                "11:00 AM", "11:30 AM", "12:00 PM", "12:30 PM",
                "02:00 PM", "02:30 PM", "03:00 PM", "03:30 PM"
        };

        JPanel slotsGrid = new JPanel(new GridLayout(4, 3, 15, 15));
        for (String slot : timeSlots) {
            JButton slotBtn = new JButton(slot);
            slotBtn.setBackground(new Color(25, 118, 210));
            slotBtn.setForeground(Color.WHITE);
            slotBtn.setFont(new Font("Poppins", Font.PLAIN, 14));
            slotBtn.setFocusPainted(false);
            slotsGrid.add(slotBtn);
        }

        slotPanel.add(slotsGrid, BorderLayout.CENTER);
        mainPanel.add(slotPanel);

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AvailableSlotsFrame::new);
    }
}
