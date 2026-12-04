package laundryshop.ui.customer;

import javax.swing.*;
import java.awt.*;
import laundryshop.ui.LoginFrame;

public class CustomerDashboardFrame extends JFrame {

    private JLabel lblPage;
    private JPanel contentPanel;

    public CustomerDashboardFrame(String username) {
        setTitle("LaundryTrack - Customer Dashboard");
        setSize(1080, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(245, 248, 252));

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(new Color(29, 75, 115));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 20, 15));

        JLabel brand = new JLabel("LAUNDRYTRACK");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("Arial", Font.BOLD, 20));
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(brand);

        JLabel role = new JLabel("CUSTOMER PORTAL");
        role.setForeground(new Color(195, 218, 239));
        role.setFont(new Font("Arial", Font.PLAIN, 12));
        role.setBorder(BorderFactory.createEmptyBorder(5, 0, 25, 0));
        role.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(role);

        String[] menus = {"My Dashboard", "Place an Order", "My Orders",
            "Track Laundry", "Notifications", "My Profile"};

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
        lblPage = new JLabel("My Dashboard");
        lblPage.setFont(new Font("Arial", Font.BOLD, 24));
        top.add(lblPage, BorderLayout.WEST);
        top.add(new JLabel("Welcome, " + username + "   "), BorderLayout.EAST);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(245, 248, 252));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        showPage("My Dashboard");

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

        JLabel message = new JLabel("<html><h2>" + page + "</h2><p>View your laundry information and updates here.</p></html>");
        message.setForeground(new Color(55, 75, 95));
        contentPanel.add(message, BorderLayout.NORTH);

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}
