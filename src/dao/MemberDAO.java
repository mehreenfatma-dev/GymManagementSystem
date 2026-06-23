package dao;

import db.DBConnection;
import model.Member;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    private Connection con;

    public MemberDAO() {
        con = DBConnection.getConnection();
    }

    public Member getMemberProfile(int memberID) {
        String sql = "SELECT * FROM Members WHERE MemberID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, memberID);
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
            System.out.println("Get profile error: " + e.getMessage());
        }
        return null;
    }

    public boolean updateProfile(int memberID, String contact, 
                                 String membershipType) {
        String sql = "UPDATE Members SET Contact=?, MembershipType=? "
                   + "WHERE MemberID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, contact);
            ps.setString(2, membershipType);
            ps.setInt   (3, memberID);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Update profile error: " + e.getMessage());
            return false;
        }
    }

    public List<Object[]> getAttendance(int memberID) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE MemberID=? ORDER BY Date DESC";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, memberID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // Object[] holds one row: ID, Date, Status
                Object[] row = {
                    rs.getInt   ("AttendanceID"),
                    rs.getDate  ("Date"),
                    rs.getString("Status")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Get attendance error: " + e.getMessage());
        }
        return list;
    }

    public List<Object[]> searchAttendanceByDate(int memberID, String date) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE MemberID=? AND Date=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt   (1, memberID);
            ps.setString(2, date);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt   ("AttendanceID"),
                    rs.getDate  ("Date"),
                    rs.getString("Status")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Search attendance error: " + e.getMessage());
        }
        return list;
    }

    public List<Object[]> getPayments(int memberID) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT * FROM Payments WHERE MemberID=? "
                   + "ORDER BY Date DESC";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, memberID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt   ("PaymentID"),
                    rs.getDouble("Amount"),
                    rs.getDate  ("Date")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Get payments error: " + e.getMessage());
        }
        return list;
    }
}