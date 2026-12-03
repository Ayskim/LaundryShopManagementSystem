package laundryshop.ui;

import javax.swing.*;
import java.awt.*;

public class CustomerDashboardFrame extends JFrame {

    private JLabel lblPage;
    private JTextArea txtContent;

    public CustomerDashboardFrame() {
        setTitle("Laundry Shop Management System - Customer");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel sidebar = new JPanel(new GridLayout(0, 1, 5, 5));
        sidebar.setPreferredSize(new Dimension(210, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel heading = new JLabel("CUSTOMER MENU", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        sidebar.add(heading);

        String[] menus = {
            "My Dashboard", "Place an Order", "My Orders",
            "Track Laundry", "Notifications", "My Profile", "Logout"
        };

        for (String menu : menus) {
            JButton button = new JButton(menu);
            sidebar.add(button);
            button.addActionListener(e -> openPage(menu));
        }

        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        lblPage = new JLabel("My Dashboard");
        lblPage.setFont(new Font("Arial", Font.BOLD, 24));

        txtContent = new JTextArea();
        txtContent.setEditable(false);
        txtContent.setFont(new Font("Arial", Font.PLAIN, 16));
        txtContent.setText("Welcome to your Laundry Shop account.\n\nChoose a menu to continue.");

        contentPanel.add(lblPage, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(txtContent), BorderLayout.CENTER);

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    private void openPage(String page) {
        if (page.equals("Logout")) {
            new LoginFrame().setVisible(true);
            dispose();
            return;
        }

        lblPage.setText(page);
        txtContent.setText(page + "\n\nThis section will display your laundry orders and account information.");
    }
}
