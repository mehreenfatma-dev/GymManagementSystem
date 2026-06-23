package dao;

import db.DBConnection;
import model.Member;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    private Connection con;

    public AdminDAO() {
        con = DBConnection.getConnection();
    }

    public boolean addMember(Member m) {
        String sql = "INSERT INTO Members (Name, Age, Contact, MembershipType, FeeStatus) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, m.getName());
            ps.setInt   (2, m.getAge());
            ps.setString(3, m.getContact());
            ps.setString(4, m.getMembershipType());
            ps.setString(5, m.getFeeStatus());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Add member error: " + e.getMessage());
            return false;
        }
    }

    public List<Member> getAllMembers() {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM Members";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Member m = new Member(
                    rs.getInt   ("MemberID"),
                    rs.getString("Name"),
                    rs.getInt   ("Age"),
                    rs.getString("Contact"),
                    rs.getString("MembershipType"),
                    rs.getString("FeeStatus")
                );
                list.add(m);
            }
        } catch (SQLException e) {
            System.out.println("View members error: " + e.getMessage());
        }
        return list;
    }

    public boolean updateMember(Member m) {
        String sql = "UPDATE Members SET Name=?, Age=?, Contact=?, "
                   + "MembershipType=?, FeeStatus=? WHERE MemberID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, m.getName());
            ps.setInt   (2, m.getAge());
            ps.setString(3, m.getContact());
            ps.setString(4, m.getMembershipType());
            ps.setString(5, m.getFeeStatus());
            ps.setInt   (6, m.getMemberID());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Update member error: " + e.getMessage());
            return false;
        }
    }

    // ── DELETE MEMBER ───────────────────────────────────────
    public boolean deleteMember(int memberID) {
        String sql = "DELETE FROM Members WHERE MemberID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, memberID);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Delete member error: " + e.getMessage());
            return false;
        }
    }

    public List<Member> searchByName(String name) {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM Members WHERE Name LIKE ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Member m = new Member(
                    rs.getInt   ("MemberID"),
                    rs.getString("Name"),
                    rs.getInt   ("Age"),
                    rs.getString("Contact"),
                    rs.getString("MembershipType"),
                    rs.getString("FeeStatus")
                );
                list.add(m);
            }
        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }
        return list;
    }

    public Member searchByID(int id) {
        String sql = "SELECT * FROM Members WHERE MemberID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Member(
                    rs.getInt   ("MemberID"),
                    rs.getString("Name"),
                    rs.getInt   ("Age"),
                    rs.getString("Contact"),
                    rs.getString("MembershipType"),
                    rs.getString("FeeStatus")
                );
            }
        } catch (SQLException e) {
            System.out.println("Search by ID error: " + e.getMessage());
        }
        return null;
    }

    public boolean addAttendance(int memberID, String date, String status) {
        String sql = "INSERT INTO Attendance (MemberID, Date, Status) "
                   + "VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt   (1, memberID);
            ps.setString(2, date);
            ps.setString(3, status);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Add attendance error: " + e.getMessage());
            return false;
        }
    }
}