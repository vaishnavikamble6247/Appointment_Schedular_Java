
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

public class HomePage extends JFrame {

    public HomePage() {
        setTitle("Welcome - Appointment Scheduler");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        // Navigation Bar
       // JPanel navBar = new JPanel();
       // navBar.setBackground(new Color(33, 37, 41));
       // navBar.setLayout(new FlowLayout(FlowLayout.LEFT, 30, 15));
        String[] navItems = {"Home", "Contact", "Login", "Register"};
        for (String item : navItems) {
            JLabel navLabel = new JLabel(item);
            navLabel.setForeground(Color.WHITE);
            navLabel.setFont(new Font("Poppins", Font.BOLD, 16));
            navLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        //    navBar.add(navLabel);

            navLabel.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    switch (item) {
                        case "Home":
                            new HomePage();
                            break;
                        case "Contact":
                            new ContactPage();
                            break;
                        case "Login":
                            new LoginFrame();
                            break;

                        case "Register":
                            new RegisterFrame();
                            break;
                    }
                    dispose();
                }
            });

        }
   //     add(navBar, BorderLayout.NORTH);

        // Background Panel with Image
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image bg = new ImageIcon("assets/login_background.jpg").getImage();
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new GridBagLayout());

        // Transparent Welcome Card
        JPanel roundedPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 190));
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 50, 50));
            }
        };
        roundedPanel.setOpaque(false);
        roundedPanel.setPreferredSize(new Dimension(700, 320));
        roundedPanel.setLayout(new GridBagLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Welcome to Appointment Scheduler");
        heading.setFont(new Font("Poppins", Font.BOLD, 34));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setForeground(new Color(33, 33, 33));
        heading.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JButton startButton = new JButton("Get Started") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        startButton.setContentAreaFilled(false);
        startButton.setOpaque(true);
        startButton.setFont(new Font("Poppins", Font.BOLD, 18));
        startButton.setBackground(new Color(33, 150, 243));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setPreferredSize(new Dimension(220, 50));

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginFrame();
                dispose();
            }
        });

        contentPanel.add(heading);
        contentPanel.add(startButton);
        roundedPanel.add(contentPanel);

        backgroundPanel.add(roundedPanel);
        add(backgroundPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HomePage::new);
    }
}
