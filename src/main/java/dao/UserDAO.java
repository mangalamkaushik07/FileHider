package dao;

import db.MyConnection;
import model.User;

import java.sql.*;

public class UserDAO {

    // ✅ Check if a user already exists by email
    public static boolean isExists(String email) throws SQLException {
        Connection connection = MyConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement("SELECT email FROM users WHERE email = ?");
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();
        boolean exists = rs.next(); // returns true if at least one record found
        rs.close();
        ps.close();
        connection.close();
        return exists;
    }

    // ✅ Save a new user
    public static int saveUser(User user) throws SQLException {
        Connection connection = MyConnection.getConnection();

        // Correct SQL (no DEFAULT keyword, specify columns)
        String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, user.getName());     // or getUsername()
        ps.setString(2, user.getPassword());
        ps.setString(3, user.getEmail());

        int rows = ps.executeUpdate();

        ps.close();
        connection.close();
        return rows;
    }
}
