package ui;

import dao.MemberDAO;
import dao.PaymentDAO;
import model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MemberUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private MemberDAO memberDAO   = new MemberDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();
    private int memberID;

    private JTextField tfID, tfName, tfAge,
                       tfContact, tfFeeStatus;
    private JComboBox<String> cbMembership;


    private JTable payTable;
    private DefaultTableModel payModel;

    public MemberUI(int memberID) {
        this.memberID = memberID;

        setTitle("Member Portal");
        setSize(800, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("  Member Portal",
                                   SwingConstants.LEFT);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setOpaque(true);
        title.setBackground(new Color(0, 153, 153));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(0, 50));
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(0, 153, 153));

        JButton btnBack = new JButton("Back to Login");
        btnBack.setBackground(new Color(0, 100, 100));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);

        topPanel.add(title,   BorderLayout.CENTER);
        topPanel.add(btnBack, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        btnBack.addActionListener(e -> {
            dispose();
            new LoginUI();
        });
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("My Profile",  buildProfileTab());
        tabs.addTab("My Payments", buildPaymentsTab());
        add(tabs, BorderLayout.CENTER);

        // Load data
        loadProfile();
        loadPayments();

        setVisible(true);
    }

    private JPanel buildProfileTab() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(12, 1, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("My Profile"));
        form.setPreferredSize(new Dimension(300, 0));

        tfID        = new JTextField(); tfID.setEditable(false);
        tfName      = new JTextField(); tfName.setEditable(false);
        tfAge       = new JTextField(); tfAge.setEditable(false);
        tfContact   = new JTextField();
        tfFeeStatus = new JTextField(); tfFeeStatus.setEditable(false);
        cbMembership = new JComboBox<>(
            new String[]{"Monthly", "Quarterly", "Yearly"});

        form.add(new JLabel("  Member ID:"));
        form.add(tfID);
        form.add(new JLabel("  Name:"));
        form.add(tfName);
        form.add(new JLabel("  Age:"));
        form.add(tfAge);
        form.add(new JLabel("  Contact (editable):"));
        form.add(tfContact);
        form.add(new JLabel("  Membership (editable):"));
        form.add(cbMembership);
        form.add(new JLabel("  Fee Status:"));
        form.add(tfFeeStatus);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnSave = new JButton("Save Changes");
        btnSave.setBackground(new Color(0, 153, 76));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnPanel.add(btnSave);

        panel.add(form,     BorderLayout.WEST);
        panel.add(btnPanel, BorderLayout.SOUTH);

        btnSave.addActionListener(e -> {
            String contact    = tfContact.getText().trim();
            String membership = cbMembership.getSelectedItem().toString();
            if (contact.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Contact cannot be empty!");
                return;
            }
            if (memberDAO.updateProfile(memberID, contact, membership)) {
                JOptionPane.showMessageDialog(this, "Profile updated!");
                loadProfile();
            } else {
                JOptionPane.showMessageDialog(this, "Update failed!");
            }
        });

        return panel;
    }

    private JPanel buildPaymentsTab() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Add Payment"));
        form.setBackground(new Color(240, 240, 240));

        JTextField tfAmount = new JTextField(10);
        JTextField tfDate   = new JTextField(10);
        tfDate.setToolTipText("Format: YYYY-MM-DD");

        JButton btnAdd     = new JButton("Add Payment");
        JButton btnRefresh = new JButton("Refresh");

        btnAdd.setBackground(new Color(0, 153, 76));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFocusPainted(false);

        btnRefresh.setBackground(new Color(0, 102, 204));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);

        form.add(new JLabel("Amount:"));
        form.add(tfAmount);
        form.add(new JLabel("Date (YYYY-MM-DD):"));
        form.add(tfDate);
        form.add(btnAdd);
        form.add(btnRefresh);

        String[] cols = {"Payment ID", "Amount", "Date"};
        payModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        payTable = new JTable(payModel);
        payTable.setRowHeight(25);

        panel.add(form,                      BorderLayout.NORTH);
        panel.add(new JScrollPane(payTable), BorderLayout.CENTER);


        btnAdd.addActionListener(e -> {
            if (tfAmount.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Amount cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfDate.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Date cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!tfDate.getText().trim().matches(
                    "\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(this,
                    "Date format must be YYYY-MM-DD!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                double amount = Double.parseDouble(
                    tfAmount.getText().trim());
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Amount must be greater than 0!",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (paymentDAO.addPayment(memberID, amount,
                        tfDate.getText().trim())) {
                    JOptionPane.showMessageDialog(this,
                        "Payment added successfully!");
                    tfAmount.setText("");
                    tfDate.setText("");
                    loadPayments();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Amount must be a number!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnRefresh.addActionListener(e -> loadPayments());

        return panel;
    }


    private void loadProfile() {
        Member m = memberDAO.getMemberProfile(memberID);
        if (m == null) {
            JOptionPane.showMessageDialog(this,
                "Member ID " + memberID + " not found!");
            return;
        }
        tfID       .setText(String.valueOf(m.getMemberID()));
        tfName     .setText(m.getName());
        tfAge      .setText(String.valueOf(m.getAge()));
        tfContact  .setText(m.getContact());
        tfFeeStatus.setText(m.getFeeStatus());
        cbMembership.setSelectedItem(m.getMembershipType());
    }

   

    private void loadPayments() {
        payModel.setRowCount(0);
        memberDAO.getPayments(memberID)
                 .forEach(row -> payModel.addRow(row));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemberUI(1));
    }
}