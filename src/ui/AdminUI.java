package ui;

import dao.AdminDAO;
import model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private AdminDAO adminDAO = new AdminDAO();

    private JTextField tfID, tfName, tfAge, tfContact, tfSearch;
    private JComboBox<String> cbMembership, cbFeeStatus;

    private JTable table;
    private DefaultTableModel tableModel;

    public AdminUI() {
        setTitle("Admin Panel - Member Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("  Member Management", SwingConstants.LEFT);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setOpaque(true);
        title.setBackground(new Color(0, 102, 204));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(0, 50));
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(0, 102, 204));

        JButton btnBack = new JButton("Back to Dashboard");
        btnBack.setBackground(new Color(0, 70, 160));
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
        JPanel panel = new JPanel(new GridLayout(10, 1, 5, 5));
        panel.setPreferredSize(new Dimension(250, 0));
        panel.setBorder(BorderFactory.createTitledBorder("Member Details"));
        panel.setBackground(new Color(240, 240, 240));

        tfID = new JTextField();
        tfID.setEditable(false); 

        tfName    = new JTextField();
        tfAge     = new JTextField();
        tfContact = new JTextField();

        cbMembership = new JComboBox<>(
            new String[]{"Monthly", "Quarterly", "Yearly"});
        cbFeeStatus = new JComboBox<>(
            new String[]{"Paid", "Unpaid"});

        panel.add(new JLabel("  Member ID (auto):"));
        panel.add(tfID);
        panel.add(new JLabel("  Name:"));
        panel.add(tfName);
        panel.add(new JLabel("  Age:"));
        panel.add(tfAge);
        panel.add(new JLabel("  Contact:"));
        panel.add(tfContact);
        panel.add(new JLabel("  Membership:"));
        panel.add(cbMembership);

        return panel;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tfSearch = new JTextField(15);
        JButton btnSearch = new JButton("Search");
        JButton btnShowAll = new JButton("Show All");
        searchPanel.add(new JLabel("Search (Name or ID): "));
        searchPanel.add(tfSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnShowAll);

        String[] columns = {"ID", "Name", "Age", 
                            "Contact", "Membership", "Fee Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnAdd    = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear  = new JButton("Clear");

        btnAdd   .setBackground(new Color(0, 153, 76));
        btnAdd   .setForeground(Color.WHITE);
        btnUpdate.setBackground(new Color(0, 102, 204));
        btnUpdate.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(204, 0, 0));
        btnDelete.setForeground(Color.WHITE);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane,  BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);


        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                tfID     .setText(tableModel.getValueAt(row, 0).toString());
                tfName   .setText(tableModel.getValueAt(row, 1).toString());
                tfAge    .setText(tableModel.getValueAt(row, 2).toString());
                tfContact.setText(tableModel.getValueAt(row, 3).toString());
                cbMembership.setSelectedItem(
                    tableModel.getValueAt(row, 4).toString());
                cbFeeStatus.setSelectedItem(
                    tableModel.getValueAt(row, 5).toString());
            }
        });

        btnAdd.addActionListener(e -> {

            if (tfName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Name cannot be empty!", "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfAge.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Age cannot be empty!", "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int age = Integer.parseInt(tfAge.getText().trim());
                if (age < 10 || age > 100) {
                    JOptionPane.showMessageDialog(this,
                        "Age must be between 10 and 100!",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Age must be a number!", "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfContact.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Contact cannot be empty!", "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfContact.getText().trim().length() < 10) {
                JOptionPane.showMessageDialog(this,
                    "Contact must be at least 10 digits!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Member m = new Member(
                0,
                tfName.getText().trim(),
                Integer.parseInt(tfAge.getText().trim()),
                tfContact.getText().trim(),
                cbMembership.getSelectedItem().toString(),
                cbFeeStatus.getSelectedItem().toString()
            );
            if (adminDAO.addMember(m)) {
                JOptionPane.showMessageDialog(this, "Member added!");
                clearForm();
                loadTable();
            }
        }); 
        
        btnUpdate.addActionListener(e -> {
            if (tfID.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please select a member from table first!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Name cannot be empty!", "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int age = Integer.parseInt(tfAge.getText().trim());
                if (age < 10 || age > 100) {
                    JOptionPane.showMessageDialog(this,
                        "Age must be between 10 and 100!",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Age must be a number!", "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfContact.getText().trim().length() < 10) {
                JOptionPane.showMessageDialog(this,
                    "Contact must be at least 10 digits!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Member m = new Member(
                Integer.parseInt(tfID.getText()),
                tfName.getText().trim(),
                Integer.parseInt(tfAge.getText().trim()),
                tfContact.getText().trim(),
                cbMembership.getSelectedItem().toString(),
                cbFeeStatus.getSelectedItem().toString()
            );
            if (adminDAO.updateMember(m)) {
                JOptionPane.showMessageDialog(this, "Member updated!");
                clearForm();
                loadTable();
            }
        });
        btnDelete.addActionListener(e -> {
            if (tfID.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a member first!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to delete?");
            if (confirm == JOptionPane.YES_OPTION) {
                adminDAO.deleteMember(Integer.parseInt(tfID.getText()));
                JOptionPane.showMessageDialog(this, "Member deleted!");
                clearForm();
                loadTable();
            }
        });

        btnClear.addActionListener(e -> clearForm());

        btnSearch.addActionListener(e -> {
            String q = tfSearch.getText().trim();
            tableModel.setRowCount(0);
            try {
                int id = Integer.parseInt(q);
                Member m = adminDAO.searchByID(id);
                if (m != null) addRowToTable(m);
            } catch (NumberFormatException ex) {
                List<Member> results = adminDAO.searchByName(q);
                results.forEach(this::addRowToTable);
            }
        });

        btnShowAll.addActionListener(e -> {
            tfSearch.setText("");
            loadTable();
        });

        return panel;
    }

    private void loadTable() {
        tableModel.setRowCount(0); 
        List<Member> members = adminDAO.getAllMembers();
        members.forEach(this::addRowToTable);
    }

    private void addRowToTable(Member m) {
        tableModel.addRow(new Object[]{
            m.getMemberID(),
            m.getName(),
            m.getAge(),
            m.getContact(),
            m.getMembershipType(),
            m.getFeeStatus()
        });
    }

    private void clearForm() {
        tfID.setText("");
        tfName.setText("");
        tfAge.setText("");
        tfContact.setText("");
        cbMembership.setSelectedIndex(0);
        cbFeeStatus.setSelectedIndex(0);
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AdminUI::new);
    }
}