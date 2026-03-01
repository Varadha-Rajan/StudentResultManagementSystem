package dao;

import model.User;
import utils.DBUtil;

import java.sql.*;

/**
 * Handles all database operations for the 'users' table.
 *
 * Table structure expected:
 *   id INT AUTO_INCREMENT PRIMARY KEY,
 *   username VARCHAR(50) UNIQUE,
 *   password VARCHAR(255),
 *   role ENUM('ADMIN','STUDENT') DEFAULT 'STUDENT',
 *   full_name VARCHAR(100),
 *   student_id INT NULL
 */
public class UserDAO {

    /**
     * Find a user by username.
     * Returns null if not found.
     */
    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("full_name"),
                        rs.getObject("student_id") == null ? null : rs.getInt("student_id")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Authenticate user by username and password (plain text).
     * Returns User object if success, else null.
     */
    public User authenticate(String username, String password) {
        User user = findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    /**
     * Register new user (used when admin adds a student).
     * @param user The User object containing username, password, role, full_name, student_id.
     */
    public boolean registerUser(User user) {
        String sql = "INSERT INTO users (username, password, role, full_name, student_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());
            ps.setString(4, user.getFullName());

            if (user.getStudentId() == null)
                ps.setNull(5, Types.INTEGER);
            else
                ps.setInt(5, user.getStudentId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            // duplicate username (constraint violation)
            if (e.getErrorCode() == 1062) {
                System.out.println("⚠️ Username already exists: " + user.getUsername());
            } else {
                e.printStackTrace();
            }
        }
        return false;
    }

    /**
     * Delete a user by student_id (called when admin deletes a student).
     */
    public boolean deleteByStudentId(int studentId) {
        String sql = "DELETE FROM users WHERE student_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            return ps.executeUpdate() >= 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Optional: Delete user by username (if needed).
     */
    public boolean deleteByUsername(String username) {
        String sql = "DELETE FROM users WHERE username = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            return ps.executeUpdate() >= 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
