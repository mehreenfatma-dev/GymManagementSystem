package ui;

import dao.PaymentDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PaymentUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private PaymentDAO paymentDAO = new PaymentDAO();

    private JTextField tfPaymentID, tfMemberID,
                       tfAmount, tfDate;

    private JTable table;
    private DefaultTableModel tableModel;

    public PaymentUI() {
        setTitle("Payment Management");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("  Payment Management",
                                   SwingConstants.LEFT);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setOpaque(true);
        title.setBackground(new Color(102, 0, 153));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(0, 50));
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(102, 0, 153));

        JButton btnBack = new JButton("Back to Dashboard");
        btnBack.setBackground(new Color(70, 0, 110));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);

        topPanel.add(title,   BorderLayout.CENTER);
        topPanel.add(btnBack, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        btnBack.addActionListener(e -> {
            dispose();
            new DashboardUI();
        });
        add(buildFormPanel(), BorderLayout.WEST);
        add(buildTablePanel(), BorderLayout.CENTER);

        loadTable();
        setVisible(true);
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new GridLayout(8, 1, 5, 5));
        panel.setPreferredSize(new Dimension(230, 0));
        panel.setBorder(BorderFactory.createTitledBorder(
                        "Payment Details"));
        panel.setBackground(new Color(240, 240, 240));

        tfPaymentID = new JTextField();
        tfPaymentID.setEditable(false);
        tfMemberID  = new JTextField();
        tfAmount    = new JTextField();
        tfDate      = new JTextField();
        tfDate.setToolTipText("Format: YYYY-MM-DD");

        panel.add(new JLabel("  Payment ID (auto):"));
        panel.add(tfPaymentID);
        panel.add(new JLabel("  Member ID:"));
        panel.add(tfMemberID);
        panel.add(new JLabel("  Amount:"));
        panel.add(tfAmount);
        panel.add(new JLabel("  Date (YYYY-MM-DD):"));
        panel.add(tfDate);

        return panel;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Search bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField tfSearch = new JTextField(15);
        JButton btnSearch  = new JButton("Search by Name");
        JButton btnShowAll = new JButton("Show All");
        searchPanel.add(new JLabel("Member Name: "));
        searchPanel.add(tfSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnShowAll);

        String[] columns = {"Payment ID", "Member Name",
                            "Amount", "Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnAdd    = new JButton("Add Payment");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear  = new JButton("Clear");

        btnAdd.setBackground(new Color(0, 153, 76));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFocusPainted(false);
        btnDelete.setBackground(new Color(204, 0, 0));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFocusPainted(false);

        btnPanel.add(btnAdd);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        panel.add(searchPanel,            BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel,               BorderLayout.SOUTH);


        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                tfPaymentID.setText(
                    tableModel.getValueAt(row, 0).toString());
            }
        });

        btnAdd.addActionListener(e -> {
            if (tfMemberID.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Member ID cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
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
            // Validate date format
            if (!tfDate.getText().trim().matches(
                    "\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(this,
                    "Date format must be YYYY-MM-DD!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int    memberID = Integer.parseInt(
                    tfMemberID.getText().trim());
                double amount   = Double.parseDouble(
                    tfAmount.getText().trim());

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Amount must be greater than 0!",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Check member exists
                dao.MemberDAO memberDAO = new dao.MemberDAO();
                model.Member m = memberDAO.getMemberProfile(memberID);
                if (m == null) {
                    JOptionPane.showMessageDialog(this,
                        "Member ID " + memberID + " does not exist!",
                        "Invalid ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (paymentDAO.addPayment(memberID, amount,
                        tfDate.getText().trim())) {
                    JOptionPane.showMessageDialog(this,
                        "Payment added successfully!");
                    clearForm();
                    loadTable();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Member ID and Amount must be numbers!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            if (tfPaymentID.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Select a payment first!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(
                this, "Delete this payment?");
            if (confirm == JOptionPane.YES_OPTION) {
                int id = Integer.parseInt(tfPaymentID.getText());
                if (paymentDAO.deletePayment(id)) {
                    JOptionPane.showMessageDialog(this,
                        "Payment deleted!");
                    clearForm();
                    loadTable();
                }
            }
        });

        btnClear.addActionListener(e -> clearForm());

        btnSearch.addActionListener(e -> {
            String name = tfSearch.getText().trim();
            if (name.isEmpty()) { loadTable(); return; }
            tableModel.setRowCount(0);
            paymentDAO.searchByMemberName(name)
                      .forEach(row -> tableModel.addRow(row));
        });

        // SHOW ALL
        btnShowAll.addActionListener(e -> {
            tfSearch.setText("");
            loadTable();
        });

        return panel;
    }


    private void loadTable() {
        tableModel.setRowCount(0);
        paymentDAO.getAllPayments()
                  .forEach(row -> tableModel.addRow(row));
    }

    private void clearForm() {
        tfPaymentID.setText("");
        tfMemberID .setText("");
        tfAmount   .setText("");
        tfDate     .setText("");
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PaymentUI::new);
    }
}