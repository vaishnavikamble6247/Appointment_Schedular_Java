import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class HistoryFrame extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private JTextField searchField;

    public HistoryFrame() {
        setTitle("Appointment History");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        add(new NavigationBar(), BorderLayout.NORTH);

        // Main background panel
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(173, 216, 230)); // light blue
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout());

        // Top search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        searchPanel.setOpaque(false);
        searchField = new JTextField(30);
        searchField.setFont(new Font("Poppins", Font.PLAIN, 16));
        searchField.setBorder(BorderFactory.createTitledBorder("Search by Username or Appointment ID"));

        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Poppins", Font.BOLD, 16));
        searchBtn.setBackground(new Color(30, 144, 255));
        searchBtn.setForeground(Color.WHITE);

        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        // Table panel
        String[] columns = {"Username", "Appointment ID", "Date", "Venue"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Poppins", Font.PLAIN, 14));
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        // Load data from database
        loadAppointmentHistory();

        // Search filter action
        searchBtn.addActionListener(e -> filterTable());

        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void loadAppointmentHistory() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT username, id, date, venue FROM appointments")) {

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("username"));
                row.add(rs.getString("id"));
                row.add(rs.getString("date"));
                row.add(rs.getString("venue"));
                model.addRow(row);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading appointment history.", "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void filterTable() {
        String keyword = searchField.getText().trim().toLowerCase();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        if (keyword.length() == 0) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + keyword));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HistoryFrame::new);
    }
}
