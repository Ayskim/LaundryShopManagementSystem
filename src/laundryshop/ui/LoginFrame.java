package laundryshop.ui;

import javax.swing.*;
import java.awt.*;
import laundryshop.dao.UserDAO;
import laundryshop.ui.admin.AdminDashboardFrame;
import laundryshop.ui.customer.CustomerDashboardFrame;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private final UserDAO userDAO = new UserDAO();

    public LoginFrame() {
        setTitle("LaundryTrack - Login");
        setSize(460, 390);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(239, 246, 252));

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 230, 240)),
                BorderFactory.createEmptyBorder(28, 35, 28, 35)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 5, 9, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel title = new JLabel("LAUNDRYTRACK", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(31, 91, 145));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        JLabel subtitle = new JLabel("Laundry Shop Management System", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(105, 120, 135));
        gbc.gridy = 1;
        panel.add(subtitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Username"), gbc);

        txtUsername = new JTextField(18);
        gbc.gridx = 1;
        panel.add(txtUsername, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Password"), gbc);

        txtPassword = new JPasswordField(18);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        JButton btnLogin = new JButton("Sign In");
        btnLogin.setBackground(new Color(31, 111, 180));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(18, 5, 5, 5);
        panel.add(btnLogin, gbc);

        btnLogin.addActionListener(e -> login());
        getRootPane().setDefaultButton(btnLogin);
        background.add(panel);
        add(background);
    }

    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your username and password.");
            return;
        }

        String role = userDAO.login(username, password);

        if (role == null) {
            JOptionPane.showMessageDialog(this, "Invalid username or password.");
            return;
        }

        if (role.equalsIgnoreCase("ADMIN")) {
            new AdminDashboardFrame(username).setVisible(true);
            dispose();
        } else if (role.equalsIgnoreCase("CUSTOMER")) {
            new CustomerDashboardFrame(username).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "This account role is not supported.");
        }
    }
}
