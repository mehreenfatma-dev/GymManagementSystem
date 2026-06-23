package ui;

import dao.MemberDAO;
import dao.UserDAO;
import model.Member;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    private static final long serialVersionUID = 1L;
    public LoginUI() {
        setTitle("Gym Management System - Login");
        setSize(420, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel("GYM MANAGEMENT SYSTEM",
                                   SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setOpaque(true);
        title.setBackground(new Color(30, 30, 50));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(0, 80));
        add(title, BorderLayout.NORTH);

        // Card
        JPanel card = new JPanel(new GridLayout(7, 1, 10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(
                                    30, 50, 30, 50));
        card.setBackground(new Color(245, 245, 245));

        JLabel lblRole = new JLabel("Select Your Role:",
                                     SwingConstants.CENTER);
        lblRole.setFont(new Font("Arial", Font.BOLD, 14));

        // Role buttons
        JButton btnAdmin   = new JButton("Login as Admin");
        JButton btnTrainer = new JButton("Login as Trainer");

        btnAdmin.setBackground(new Color(0, 102, 204));
        btnAdmin.setForeground(Color.WHITE);
        btnAdmin.setFont(new Font("Arial", Font.BOLD, 14));
        btnAdmin.setFocusPainted(false);

        btnTrainer.setBackground(new Color(204, 102, 0));
        btnTrainer.setForeground(Color.WHITE);
        btnTrainer.setFont(new Font("Arial", Font.BOLD, 14));
        btnTrainer.setFocusPainted(false);

        // Divider
        JLabel lblDivider = new JLabel("─── Member Login ───",
                                        SwingConstants.CENTER);
        lblDivider.setForeground(Color.GRAY);

        // Member ID field
        JLabel lblMemberID = new JLabel("Member ID:",
                                         SwingConstants.LEFT);
        lblMemberID.setFont(new Font("Arial", Font.BOLD, 13));

        JTextField tfMemberID = new JTextField();
        tfMemberID.setFont(new Font("Arial", Font.PLAIN, 13));
        tfMemberID.setHorizontalAlignment(JTextField.CENTER);

        JButton btnMember = new JButton("Login as Member");
        btnMember.setBackground(new Color(0, 153, 76));
        btnMember.setForeground(Color.WHITE);
        btnMember.setFont(new Font("Arial", Font.BOLD, 14));
        btnMember.setFocusPainted(false);

        card.add(lblRole);
        card.add(btnAdmin);
        card.add(btnTrainer);
        card.add(lblDivider);
        card.add(lblMemberID);
        card.add(tfMemberID);
        card.add(btnMember);

        add(card, BorderLayout.CENTER);

        JLabel footer = new JLabel("Gym MS v1.0",
                                    SwingConstants.CENTER);
        footer.setForeground(Color.GRAY);
        add(footer, BorderLayout.SOUTH);

        // ── EVENT HANDLERS ───────────────────────────────────

        // Admin Login → show popup for credentials
        btnAdmin.addActionListener(e -> {
            if (showLoginDialog("Admin")) {
                dispose();
                new DashboardUI();
            }
        });

        // Trainer Login → show popup for credentials
        btnTrainer.addActionListener(e -> {
            if (showLoginDialog("Trainer")) {
                dispose();
                new TrainerUI(false);
            }
        });

        // Member Login → just check Member ID
        btnMember.addActionListener(e -> {
            String idText = tfMemberID.getText().trim();
            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter your Member ID!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int id = Integer.parseInt(idText);
                MemberDAO memberDAO = new MemberDAO();
                Member m = memberDAO.getMemberProfile(id);
                if (m == null) {
                    JOptionPane.showMessageDialog(this,
                        "Member ID " + id + " not found!",
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                dispose();
                new MemberUI(id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Member ID must be a number!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            }
        });

        setVisible(true);
    }

    /**
     * Shows a popup asking for username and password.
     * Returns true if login successful for that role.
     */
    private boolean showLoginDialog(String role) {
        // Create custom panel for popup
        JPanel panel = new JPanel(new GridLayout(4, 1, 5, 5));

        JLabel lblInfo = new JLabel("Enter " + role + " credentials:");
        lblInfo.setFont(new Font("Arial", Font.BOLD, 13));

        JTextField tfUsername     = new JTextField();
        JPasswordField tfPassword = new JPasswordField();

        panel.add(lblInfo);
        panel.add(new JLabel("Username:"));
        panel.add(tfUsername);
        panel.add(new JLabel("Password:"));

        // We need 6 rows so add password separately
        JPanel fullPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        fullPanel.add(lblInfo);
        fullPanel.add(new JLabel("Username:"));
        fullPanel.add(tfUsername);
        fullPanel.add(new JLabel("Password:"));
        fullPanel.add(tfPassword);

        int result = JOptionPane.showConfirmDialog(
            this, fullPanel,
            role + " Login",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) return false;

        String username = tfUsername.getText().trim();
        String password = new String(tfPassword.getPassword()).trim();

        // Validation
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Username and Password cannot be empty!",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return false;
        }

        // Check credentials in database
        UserDAO userDAO = new UserDAO();
        String dbRole = userDAO.login(username, password);

        if (dbRole == null) {
            JOptionPane.showMessageDialog(this,
                "Invalid username or password!",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (!dbRole.equals(role)) {
            JOptionPane.showMessageDialog(this,
                "You are not authorized as " + role + "!",
                "Access Denied",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true; // login successful
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginUI::new);
    }
}