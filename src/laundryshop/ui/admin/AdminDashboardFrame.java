package laundryshop.ui.admin;

import javax.swing.*;
import java.awt.*;
import laundryshop.ui.LoginFrame;

public class AdminDashboardFrame extends JFrame {

    private JLabel lblPage;
    private JPanel contentPanel;

    public AdminDashboardFrame(String username) {
        setTitle("LaundryTrack - Admin Dashboard");
        setSize(1180, 740);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(245, 248, 252));

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(225, 0));
        sidebar.setBackground(new Color(29, 75, 115));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 20, 15));

        JLabel brand = new JLabel("LAUNDRYTRACK");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("Arial", Font.BOLD, 20));
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(brand);

        JLabel role = new JLabel("ADMIN PANEL");
        role.setForeground(new Color(195, 218, 239));
        role.setFont(new Font("Arial", Font.PLAIN, 12));
        role.setBorder(BorderFactory.createEmptyBorder(5, 0, 25, 0));
        role.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(role);

        String[] menus = {"Dashboard", "Customers", "Laundry Services", "Orders",
            "Laundry Processing", "Payments", "Inventory", "Notifications", "Reports"};

        for (String menu : menus) {
            JButton button = new JButton(menu);
            button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(29, 75, 115));
            button.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 8));
            button.setFocusPainted(false);
            button.addActionListener(e -> showPage(menu));
            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(5));
        }

        sidebar.add(Box.createVerticalGlue());

        JButton logout = new JButton("Logout");
        logout.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        logout.setAlignmentX(Component.LEFT_ALIGNMENT);
        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        sidebar.add(logout);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        lblPage = new JLabel("Dashboard");
        lblPage.setFont(new Font("Arial", Font.BOLD, 24));
        top.add(lblPage, BorderLayout.WEST);
        JLabel welcome = new JLabel("Welcome, " + username + "   ");
        welcome.setForeground(new Color(75, 95, 115));
        top.add(welcome, BorderLayout.EAST);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(245, 248, 252));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        showPage("Dashboard");

        JPanel center = new JPanel(new BorderLayout());
        center.add(top, BorderLayout.NORTH);
        center.add(contentPanel, BorderLayout.CENTER);

        root.add(sidebar, BorderLayout.WEST);
        root.add(center, BorderLayout.CENTER);
        add(root);
    }

    private void showPage(String page) {
        lblPage.setText(page);
        contentPanel.removeAll();

        if (page.equals("Dashboard")) {
            JPanel cards = new JPanel(new GridLayout(2, 2, 18, 18));
            cards.setOpaque(false);
            cards.add(createCard("CUSTOMERS", "Customer records"));
            cards.add(createCard("ACTIVE ORDERS", "Monitor laundry orders"));
            cards.add(createCard("READY FOR PICKUP", "Check completed laundry"));
            cards.add(createCard("LOW STOCK ITEMS", "Review inventory levels"));
            contentPanel.add(cards, BorderLayout.NORTH);

            JLabel note = new JLabel("Select a module from the left menu to manage your laundry shop.");
            note.setForeground(new Color(90, 105, 120));
            note.setBorder(BorderFactory.createEmptyBorder(25, 3, 0, 0));
            contentPanel.add(note, BorderLayout.CENTER);
        } else {
            JLabel message = new JLabel("<html><h2>" + page + "</h2><p>This module is prepared for its database functions.</p></html>");
            message.setForeground(new Color(55, 75, 95));
            contentPanel.add(message, BorderLayout.NORTH);
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JPanel createCard(String title, String description) {
        JPanel card = new JPanel(new BorderLayout(5, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 232, 240)),
                BorderFactory.createEmptyBorder(22, 22, 22, 22)));
        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 15));
        heading.setForeground(new Color(31, 91, 145));
        JLabel detail = new JLabel(description);
        detail.setForeground(new Color(100, 115, 130));
        card.add(heading, BorderLayout.NORTH);
        card.add(detail, BorderLayout.CENTER);
        return card;
    }
}
