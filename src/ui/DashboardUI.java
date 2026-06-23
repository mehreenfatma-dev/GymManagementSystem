package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {
    private static final long serialVersionUID = 1L;
    public DashboardUI() {
        setTitle("Gym Management System - Dashboard");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel header = new JLabel("GYM MANAGEMENT SYSTEM",
                                    SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setOpaque(true);
        header.setBackground(new Color(30, 30, 50));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 70));
        add(header, BorderLayout.NORTH);

        JLabel sub = new JLabel("Admin Dashboard",
                                 SwingConstants.CENTER);
        sub.setFont(new Font("Arial", Font.PLAIN, 13));
        sub.setForeground(new Color(100, 100, 100));
        add(sub, BorderLayout.CENTER);

        // 3 module buttons
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(
                                            60, 30, 60, 30));
        centerPanel.setBackground(new Color(245, 245, 250));

        JButton btnMembers  = dashBtn("Member Management",
                                       new Color(0, 102, 204));
        JButton btnTrainers = dashBtn("Trainer Management",
                                       new Color(204, 102, 0));
        JButton btnPayments = dashBtn("View All Payments",
                                       new Color(102, 0, 153));

        centerPanel.add(btnMembers);
        centerPanel.add(btnTrainers);
        centerPanel.add(btnPayments);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom bar
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(new Color(30, 30, 50));
        bottom.setPreferredSize(new Dimension(0, 40));

        JLabel lblStatus = new JLabel(
            "  Connected to Database  |  Gym MS v1.0",
            SwingConstants.LEFT);
        lblStatus.setForeground(new Color(0, 255, 150));
        lblStatus.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(200, 0, 0));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setBorderPainted(false);
        btnLogout.setFocusPainted(false);

        bottom.add(lblStatus, BorderLayout.CENTER);
        bottom.add(btnLogout, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        btnMembers.addActionListener(e -> new AdminUI());

        btnTrainers.addActionListener(e -> new TrainerUI(true));
        btnPayments.addActionListener(e -> new PaymentUI());

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginUI();
        });

        setVisible(true);
    }

    private JButton dashBtn(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DashboardUI::new);
    }
}