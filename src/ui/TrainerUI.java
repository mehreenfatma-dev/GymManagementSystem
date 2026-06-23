package ui;

import dao.TrainerDAO;
import model.Trainer;
import model.WorkoutPlan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TrainerUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private TrainerDAO trainerDAO = new TrainerDAO();

    private JTextField tfTrainerID, tfTrainerName, tfSchedule;

    private JTextField tfPlanID, tfPlanTrainerID, 
                       tfPlanMemberID, tfExercises, tfDuration;

    private JTable trainerTable, planTable;
    private DefaultTableModel trainerModel, planModel;

    public TrainerUI(boolean fromDashboard) {
        setTitle("Trainer Panel");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("  Trainer Management", SwingConstants.LEFT);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setOpaque(true);
        title.setBackground(new Color(204, 102, 0));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(0, 50));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(204, 102, 0));

        JButton btnBack = new JButton(fromDashboard ? 
            "Back to Dashboard" : "Back to Login");
        btnBack.setBackground(new Color(160, 80, 0));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);

        topPanel.add(title,   BorderLayout.CENTER);
        topPanel.add(btnBack, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        btnBack.addActionListener(e -> {
            dispose();
            if (fromDashboard) new DashboardUI();
            else new LoginUI();
        });
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Trainers",      buildTrainerTab());
        tabs.addTab("Workout Plans", buildPlanTab());
        add(tabs, BorderLayout.CENTER);

        loadTrainers();
        loadPlans();
        setVisible(true);
    }

    private JPanel buildTrainerTab() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(6, 1, 5, 5));
        form.setPreferredSize(new Dimension(220, 0));
        form.setBorder(BorderFactory.createTitledBorder("Trainer Details"));

        tfTrainerID   = new JTextField(); 
        tfTrainerID.setEditable(false);
        tfTrainerName = new JTextField();
        tfSchedule    = new JTextField();

        form.add(new JLabel("  Trainer ID (auto):"));
        form.add(tfTrainerID);
        form.add(new JLabel("  Name:"));
        form.add(tfTrainerName);
        form.add(new JLabel("  Schedule:"));
        form.add(tfSchedule);

        String[] cols = {"ID", "Name", "Schedule"};
        trainerModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        trainerTable = new JTable(trainerModel);
        trainerTable.setRowHeight(25);

        JPanel btnPanel = new JPanel(new FlowLayout());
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

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        panel.add(form,                        BorderLayout.WEST);
        panel.add(new JScrollPane(trainerTable), BorderLayout.CENTER);
        panel.add(btnPanel,                    BorderLayout.SOUTH);


        trainerTable.getSelectionModel().addListSelectionListener(e -> {
            int row = trainerTable.getSelectedRow();
            if (row >= 0) {
                tfTrainerID  .setText(trainerModel.getValueAt(row, 0).toString());
                tfTrainerName.setText(trainerModel.getValueAt(row, 1).toString());
                tfSchedule   .setText(trainerModel.getValueAt(row, 2).toString());
            }
        });

        btnAdd.addActionListener(e -> {
            if (tfTrainerName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Trainer name cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfSchedule.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Schedule cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Trainer t = new Trainer(
                0,
                tfTrainerName.getText().trim(),
                tfSchedule.getText().trim()
            );
            if (trainerDAO.addTrainer(t)) {
                JOptionPane.showMessageDialog(this, "Trainer added!");
                clearTrainerForm();
                loadTrainers();
            }
        }); 

        btnUpdate.addActionListener(e -> {
            if (tfTrainerID.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a trainer first!");
                return;
            }
            Trainer t = new Trainer(
                Integer.parseInt(tfTrainerID.getText()),
                tfTrainerName.getText(),
                tfSchedule.getText()
            );
            if (trainerDAO.updateTrainer(t)) {
                JOptionPane.showMessageDialog(this, "Trainer updated!");
                clearTrainerForm();
                loadTrainers();
            }
        });

        btnDelete.addActionListener(e -> {
            if (tfTrainerID.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a trainer first!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(
                this, "Delete this trainer?");
            if (confirm == JOptionPane.YES_OPTION) {
                trainerDAO.deleteTrainer(
                    Integer.parseInt(tfTrainerID.getText()));
                JOptionPane.showMessageDialog(this, "Trainer deleted!");
                clearTrainerForm();
                loadTrainers();
            }
        });

        btnClear.addActionListener(e -> clearTrainerForm());

        return panel;
    }

    private JPanel buildPlanTab() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(10, 1, 5, 5));
        form.setPreferredSize(new Dimension(220, 0));
        form.setBorder(BorderFactory.createTitledBorder("Plan Details"));

        tfPlanID       = new JTextField(); 
        tfPlanID.setEditable(false);
        tfPlanTrainerID = new JTextField();
        tfPlanMemberID  = new JTextField();
        tfExercises     = new JTextField();
        tfDuration      = new JTextField();

        form.add(new JLabel("  Plan ID (auto):"));
        form.add(tfPlanID);
        form.add(new JLabel("  Trainer ID:"));
        form.add(tfPlanTrainerID);
        form.add(new JLabel("  Member ID:"));
        form.add(tfPlanMemberID);
        form.add(new JLabel("  Exercises:"));
        form.add(tfExercises);
        form.add(new JLabel("  Duration:"));
        form.add(tfDuration);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField tfSearchID = new JTextField(10);
        JButton btnSearch = new JButton("Search by MemberID");
        JButton btnShowAll = new JButton("Show All");
        searchPanel.add(tfSearchID);
        searchPanel.add(btnSearch);
        searchPanel.add(btnShowAll);

        String[] cols = {"PlanID", "TrainerID", "MemberID", 
                         "Exercises", "Duration"};
        planModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        planTable = new JTable(planModel);
        planTable.setRowHeight(25);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnAdd    = new JButton("Add Plan");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear  = new JButton("Clear");

        btnAdd   .setBackground(new Color(0, 153, 76));
        btnAdd   .setForeground(Color.WHITE);
        btnUpdate.setBackground(new Color(0, 102, 204));
        btnUpdate.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(204, 0, 0));
        btnDelete.setForeground(Color.WHITE);

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(searchPanel,              BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(planTable), BorderLayout.CENTER);

        panel.add(form,        BorderLayout.WEST);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(btnPanel,    BorderLayout.SOUTH);


        planTable.getSelectionModel().addListSelectionListener(e -> {
            int row = planTable.getSelectedRow();
            if (row >= 0) {
                tfPlanID       .setText(planModel.getValueAt(row, 0).toString());
                tfPlanTrainerID.setText(planModel.getValueAt(row, 1).toString());
                tfPlanMemberID .setText(planModel.getValueAt(row, 2).toString());
                tfExercises    .setText(planModel.getValueAt(row, 3).toString());
                tfDuration     .setText(planModel.getValueAt(row, 4).toString());
            }
        });

        btnAdd.addActionListener(e -> {
            if (tfPlanTrainerID.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Trainer ID cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfPlanMemberID.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Member ID cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfExercises.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Exercises cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tfDuration.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Duration cannot be empty!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int trainerID = Integer.parseInt(
                    tfPlanTrainerID.getText().trim());
                int memberID  = Integer.parseInt(
                    tfPlanMemberID.getText().trim());

                // Check if trainer exists
                boolean trainerExists = trainerDAO.getAllTrainers()
                    .stream()
                    .anyMatch(t -> t.getTrainerID() == trainerID);

                if (!trainerExists) {
                    JOptionPane.showMessageDialog(this,
                        "Trainer ID " + trainerID + " does not exist!",
                        "Invalid ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if member exists
                dao.MemberDAO memberDAO = new dao.MemberDAO();
                model.Member m = memberDAO.getMemberProfile(memberID);
                if (m == null) {
                    JOptionPane.showMessageDialog(this,
                        "Member ID " + memberID + " does not exist!",
                        "Invalid ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                WorkoutPlan wp = new WorkoutPlan(
                    0, trainerID, memberID,
                    tfExercises.getText().trim(),
                    tfDuration.getText().trim()
                );
                if (trainerDAO.addWorkoutPlan(wp)) {
                    JOptionPane.showMessageDialog(this, "Plan added!");
                    clearPlanForm();
                    loadPlans();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Trainer ID and Member ID must be numbers!",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnUpdate.addActionListener(e -> {
            if (tfPlanID.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a plan first!");
                return;
            }
            WorkoutPlan wp = new WorkoutPlan(
                Integer.parseInt(tfPlanID.getText()),
                Integer.parseInt(tfPlanTrainerID.getText()),
                Integer.parseInt(tfPlanMemberID.getText()),
                tfExercises.getText(),
                tfDuration.getText()
            );
            if (trainerDAO.updateWorkoutPlan(wp)) {
                JOptionPane.showMessageDialog(this, "Plan updated!");
                clearPlanForm();
                loadPlans();
            }
        });

        btnDelete.addActionListener(e -> {
            if (tfPlanID.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a plan first!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(
                this, "Delete this plan?");
            if (confirm == JOptionPane.YES_OPTION) {
                trainerDAO.deleteWorkoutPlan(
                    Integer.parseInt(tfPlanID.getText()));
                JOptionPane.showMessageDialog(this, "Plan deleted!");
                clearPlanForm();
                loadPlans();
            }
        });

        btnClear.addActionListener(e -> clearPlanForm());

        btnSearch.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfSearchID.getText().trim());
                planModel.setRowCount(0);
                trainerDAO.searchByMemberID(id).forEach(this::addPlanRow);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid Member ID!");
            }
        });

        btnShowAll.addActionListener(e -> {
            tfSearchID.setText("");
            loadPlans();
        });

        return panel;
    }


    private void loadTrainers() {
        trainerModel.setRowCount(0);
        trainerDAO.getAllTrainers().forEach(t ->
            trainerModel.addRow(new Object[]{
                t.getTrainerID(), t.getName(), t.getSchedule()
            })
        );
    }

    private void loadPlans() {
        planModel.setRowCount(0);
        trainerDAO.getAllPlans().forEach(this::addPlanRow);
    }

    private void addPlanRow(WorkoutPlan wp) {
        planModel.addRow(new Object[]{
            wp.getPlanID(), wp.getTrainerID(), wp.getMemberID(),
            wp.getExercises(), wp.getDuration()
        });
    }

    private void clearTrainerForm() {
        tfTrainerID.setText("");
        tfTrainerName.setText("");
        tfSchedule.setText("");
        trainerTable.clearSelection();
    }
    private void clearPlanForm() {
        tfPlanID.setText("");
        tfPlanTrainerID.setText("");
        tfPlanMemberID.setText("");
        tfExercises.setText("");
        tfDuration.setText("");
        planTable.clearSelection();
    }

    public static void main(String[] args) {
    	SwingUtilities.invokeLater(() -> new TrainerUI(false));
    }
}