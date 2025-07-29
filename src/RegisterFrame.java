
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class RegisterFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField emailField;
    private JTextField phoneField;
    private JPasswordField emailPasswordField;

    public RegisterFrame() {
        setTitle("Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);

        JPanel backgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image bg = new ImageIcon("assets/login_background.jpg").getImage();
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new GridBagLayout());

        JPanel formPanel = new JPanel();
        formPanel.setPreferredSize(new Dimension(450, 400));
        formPanel.setBackground(new Color(0, 0, 0, 180));
        formPanel.setLayout(new GridLayout(7, 1, 15, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Register Account");
        title.setFont(new Font("Poppins", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        usernameField = new JTextField();
        usernameField.setBorder(BorderFactory.createTitledBorder("Username"));

        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder("Password"));

        emailField = new JTextField();
        emailField.setBorder(BorderFactory.createTitledBorder("Email"));

        phoneField = new JTextField();
        phoneField.setBorder(BorderFactory.createTitledBorder("Phone Number"));

        emailPasswordField = new JPasswordField();
        emailPasswordField.setBorder(BorderFactory.createTitledBorder("Email App Password"));

        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(33, 150, 243));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFont(new Font("Poppins", Font.BOLD, 16));
        registerBtn.setFocusPainted(false);

        registerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                String email = emailField.getText();
                String phone = phoneField.getText();
                String emailPass = new String(emailPasswordField.getPassword());

                if (username.isEmpty() || password.isEmpty() || email.isEmpty() || phone.isEmpty() || emailPass.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields.");
                    return;
                }

                try {
                    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/appointment_db", "vaishnavi", "vaishnavi@1234");
                    String sql = "INSERT INTO users (username, password, email, phone, email_password) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setString(1, username);
                    stmt.setString(2, password);
                    stmt.setString(3, email);
                    stmt.setString(4, phone);
                    stmt.setString(5, emailPass);

                    int rows = stmt.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(null, "Registration successful.");
                        UserSession.setUser(username, email, phone, emailPass);
                        dispose();
                        new LoginFrame();
                        dispose(); // Close current frame
                        new BookingFrame(username);
                    } else {
                        JOptionPane.showMessageDialog(null, "Registration failed.");
                    }
                    stmt.close();
                    conn.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
                }
            }
        });

        formPanel.add(title);
        formPanel.add(usernameField);
        formPanel.add(passwordField);
        formPanel.add(emailField);
        formPanel.add(phoneField);
        formPanel.add(emailPasswordField);
        formPanel.add(registerBtn);

        backgroundPanel.add(formPanel);
        add(backgroundPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegisterFrame::new);
    }
}
