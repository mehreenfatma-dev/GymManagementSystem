package dao;

import db.DBConnection;
import model.Trainer;
import model.WorkoutPlan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainerDAO {

    private Connection con;

    public TrainerDAO() {
        con = DBConnection.getConnection();
    }

    public boolean addTrainer(Trainer t) {
        String sql = "INSERT INTO Trainers (Name, Schedule) VALUES (?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, t.getName());
            ps.setString(2, t.getSchedule());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Add trainer error: " + e.getMessage());
            return false;
        }
    }

    public List<Trainer> getAllTrainers() {
        List<Trainer> list = new ArrayList<>();
        String sql = "SELECT * FROM Trainers";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Trainer t = new Trainer(
                    rs.getInt   ("TrainerID"),
                    rs.getString("Name"),
                    rs.getString("Schedule")
                );
                list.add(t);
            }
        } catch (SQLException e) {
            System.out.println("View trainers error: " + e.getMessage());
        }
        return list;
    }

    public boolean updateTrainer(Trainer t) {
        String sql = "UPDATE Trainers SET Name=?, Schedule=? WHERE TrainerID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, t.getName());
            ps.setString(2, t.getSchedule());
            ps.setInt   (3, t.getTrainerID());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Update trainer error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteTrainer(int trainerID) {
        String sql = "DELETE FROM Trainers WHERE TrainerID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, trainerID);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Delete trainer error: " + e.getMessage());
            return false;
        }
    }

    public boolean addWorkoutPlan(WorkoutPlan wp) {
        String sql = "INSERT INTO WorkoutPlans (TrainerID, MemberID, Exercises, Duration) "
                   + "VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt   (1, wp.getTrainerID());
            ps.setInt   (2, wp.getMemberID());
            ps.setString(3, wp.getExercises());
            ps.setString(4, wp.getDuration());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Add plan error: " + e.getMessage());
            return false;
        }
    }

    public List<WorkoutPlan> getAllPlans() {
        List<WorkoutPlan> list = new ArrayList<>();
        String sql = "SELECT * FROM WorkoutPlans";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                WorkoutPlan wp = new WorkoutPlan(
                    rs.getInt   ("PlanID"),
                    rs.getInt   ("TrainerID"),
                    rs.getInt   ("MemberID"),
                    rs.getString("Exercises"),
                    rs.getString("Duration")
                );
                list.add(wp);
            }
        } catch (SQLException e) {
            System.out.println("View plans error: " + e.getMessage());
        }
        return list;
    }

    public boolean updateWorkoutPlan(WorkoutPlan wp) {
        String sql = "UPDATE WorkoutPlans SET TrainerID=?, MemberID=?, "
                   + "Exercises=?, Duration=? WHERE PlanID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt   (1, wp.getTrainerID());
            ps.setInt   (2, wp.getMemberID());
            ps.setString(3, wp.getExercises());
            ps.setString(4, wp.getDuration());
            ps.setInt   (5, wp.getPlanID());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Update plan error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteWorkoutPlan(int planID) {
        String sql = "DELETE FROM WorkoutPlans WHERE PlanID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, planID);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Delete plan error: " + e.getMessage());
            return false;
        }
    }

    public List<WorkoutPlan> searchByMemberID(int memberID) {
        List<WorkoutPlan> list = new ArrayList<>();
        String sql = "SELECT * FROM WorkoutPlans WHERE MemberID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, memberID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new WorkoutPlan(
                    rs.getInt   ("PlanID"),
                    rs.getInt   ("TrainerID"),
                    rs.getInt   ("MemberID"),
                    rs.getString("Exercises"),
                    rs.getString("Duration")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Search plan error: " + e.getMessage());
        }
        return list;
    }
}