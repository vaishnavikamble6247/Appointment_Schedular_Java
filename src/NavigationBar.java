//import javax.swing.*;
//import java.awt.*;
//
//public class NavigationBar extends JPanel {
//
//    public NavigationBar() {
//        setBackground(new Color(25, 42, 86));
//        setLayout(new FlowLayout(FlowLayout.LEFT, 30, 15));
//
//
//        String[] navItems = {"Home", "About Us", "Book", "Reschedule", "Cancel", "History", "Reminder", "Contact Us", "Logout"};
//        for (String item : navItems) {
//            JLabel label = new JLabel(item);
//            label.setForeground(Color.WHITE);
//            label.setFont(new Font("Poppins", Font.BOLD, 16));
//            label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//            add(label);
//        }
//    }
//}

import javax.swing.*;
import java.awt.*;

public class NavigationBar extends JPanel {

    public NavigationBar() {
        setBackground(new Color(20, 40, 85));
        setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        String[] buttons = {"Home", "About Us", "Book", "Reschedule", "Cancel", "History", "Reminder", "Contact Us", "Logout"};

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setForeground(Color.WHITE);
            btn.setBackground(new Color(20, 40, 85));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setFont(new Font("Poppins", Font.BOLD, 14));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            btn.addActionListener(e -> handleNavigation(text));

            add(btn);
        }

        setPreferredSize(new Dimension(0, 50));
    }

    private void handleNavigation(String page) {
        JFrame current = (JFrame) SwingUtilities.getWindowAncestor(this);
        current.dispose(); // Close current frame

        switch (page) {
            case "🏠Home":
                new HomePage();
                break;
            case "About Us":
                new AboutUsFrame();
                break;
            case "Book":
                new BookingFrame("sampleuser");
                break;
            case "Reschedule":
                new RescheduleFrame();
                break;
            case "Cancel":
                new CancelFrame();
                break;
            case "History":
                new HistoryFrame();
                break;
            case "Reminder":
                new ReminderFrame();
                break;
            case "Contact Us":
                new ContactPage();
                break;
            case "Logout":
                new LogoutPage();
                break;
        }
    }
}
