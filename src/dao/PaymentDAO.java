package dao;

import db.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    private Connection con;

    public PaymentDAO() {
        con = DBConnection.getConnection();
    }

    public boolean addPayment(int memberID, double amount, String date) {
        String sql = "INSERT INTO Payments (MemberID, Amount, Date) "
                   + "VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt   (1, memberID);
            ps.setDouble(2, amount);
            ps.setString(3, date);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Add payment error: " + e.getMessage());
            return false;
        }
    }

    public List<Object[]> getAllPayments() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT p.PaymentID, m.Name, p.Amount, p.Date "
                   + "FROM Payments p "
                   + "JOIN Members m ON p.MemberID = m.MemberID "
                   + "ORDER BY p.Date DESC";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt   ("PaymentID"),
                    rs.getString("Name"),
                    rs.getDouble("Amount"),
                    rs.getDate  ("Date")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("View payments error: " + e.getMessage());
        }
        return list;
    }

    public boolean deletePayment(int paymentID) {
        String sql = "DELETE FROM Payments WHERE PaymentID=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, paymentID);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Delete payment error: " + e.getMessage());
            return false;
        }
    }

    public List<Object[]> searchByMemberName(String name) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT p.PaymentID, m.Name, p.Amount, p.Date "
                   + "FROM Payments p "
                   + "JOIN Members m ON p.MemberID = m.MemberID "
                   + "WHERE m.Name LIKE ? "
                   + "ORDER BY p.Date DESC";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt   ("PaymentID"),
                    rs.getString("Name"),
                    rs.getDouble("Amount"),
                    rs.getDate  ("Date")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Search payment error: " + e.getMessage());
        }
        return list;
    }
}