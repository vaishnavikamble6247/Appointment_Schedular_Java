import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LogoutPage extends JFrame {

    public LogoutPage() {
        setTitle("Logout");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);

        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(240, 248, 255)); // very light blue
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(400, 300));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 2, true), // visible rounded border
                BorderFactory.createEmptyBorder(40, 40, 40, 40)       // padding inside
        ));


        JLabel title = new JLabel("You have been logged out.");
        title.setFont(new Font("Poppins", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel msg = new JLabel("Thank you for using the system.");
        msg.setFont(new Font("Poppins", Font.PLAIN, 16));
        msg.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton loginAgainBtn = new JButton("Login Again");
        loginAgainBtn.setFont(new Font("Poppins", Font.BOLD, 16));
        loginAgainBtn.setBackground(new Color(33, 150, 243));
        loginAgainBtn.setForeground(Color.WHITE);
        loginAgainBtn.setFocusPainted(false);
        loginAgainBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginAgainBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); // close current frame
                new LoginFrame(); // open login frame
            }
        });

        card.add(title);
        card.add(Box.createRigidArea(new Dimension(0, 20)));
        card.add(msg);
        card.add(Box.createRigidArea(new Dimension(0, 30)));
        card.add(loginAgainBtn);

        mainPanel.add(card);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LogoutPage::new);
    }
}
