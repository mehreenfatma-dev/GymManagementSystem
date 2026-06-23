package dao;

import db.DBConnection;
import java.sql.*;

public class UserDAO {

    private Connection con;

    public UserDAO() {
        con = DBConnection.getConnection();
    }

    /**
     * Check if username and password match in database
     * Returns role (Admin/Trainer) or null if not found
     */
    public String login(String username, String password) {
        String sql = "SELECT Role FROM Users WHERE Username=? AND Password=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("Role");
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null; // login failed
    }
}