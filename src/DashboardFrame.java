import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("Dashboard - Appointment Scheduler");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);

        // Background and Dashboard Welcome Panel
        JPanel backgroundPanel = new JPanel(new GridBagLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image bg = new ImageIcon("assets/dashboard_background.jpg").getImage(); // Make sure this path exists
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };

        JPanel cardPanel = new JPanel();
        cardPanel.setPreferredSize(new Dimension(720, 400));
        cardPanel.setBackground(new Color(255, 255, 255, 235));
        cardPanel.setLayout(new BorderLayout(20, 20));
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30),
                BorderFactory.createLineBorder(new Color(200, 200, 200))
        ));

        JLabel title = new JLabel(" Welcome to Appointment Scheduler", SwingConstants.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 24));
        title.setForeground(new Color(0, 0, 128)); // Navy Blue

        JTextArea infoArea = new JTextArea();
        infoArea.setFont(new Font("Poppins", Font.PLAIN, 16));
        infoArea.setForeground(new Color(50, 50, 50));
        infoArea.setEditable(false);
        infoArea.setOpaque(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);

        // Initial bold title
        infoArea.setText("Manage your appointments seamlessly:\n\n");

        // Use SwingWorker for delayed bullet point display
        new SwingWorker<Void, String>() {
            protected Void doInBackground() throws Exception {
                String[] points = {
                        "     ✔ Book sessions with professionals\n\n",
                        "     ✔ Reschedule when plans change\n\n",
                        "     ✔ Cancel with instant confirmations\n\n",
                        "     ✔ View complete appointment history\n\n",
                        "     ✔ Get reminders via SMS & Email"
                };

                for (String point : points) {
                    Thread.sleep(1100); // 500ms delay
                    publish(point);
                }
                return null;
            }

            protected void process(java.util.List<String> chunks) {
                for (String chunk : chunks) {
                    infoArea.append(chunk);
                }
            }
        }.execute();

        cardPanel.add(title, BorderLayout.NORTH);
        cardPanel.add(infoArea, BorderLayout.CENTER);

        backgroundPanel.add(cardPanel);
        add(backgroundPanel, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("© 2025 Appointment Scheduler", SwingConstants.CENTER);
        footer.setFont(new Font("Poppins", Font.PLAIN, 14));
        footer.setForeground(Color.DARK_GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DashboardFrame::new);
    }
}
