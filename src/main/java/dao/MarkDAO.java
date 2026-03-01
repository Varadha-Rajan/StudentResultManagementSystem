package dao;

import model.Mark;
import utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarkDAO {

    /**
     * Find marks by student id.
     */
    public List<Mark> findByStudent(int studentId) {
        List<Mark> list = new ArrayList<>();
        String sql = "SELECT * FROM marks WHERE student_id = ? ORDER BY id DESC";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToMark(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Find all marks.
     */
    public List<Mark> findAll() {
        List<Mark> list = new ArrayList<>();
        String sql = "SELECT * FROM marks ORDER BY id DESC";
        try (Connection c = DBUtil.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRowToMark(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Find one mark by id.
     */
    public Mark findById(int id) {
        String sql = "SELECT * FROM marks WHERE id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRowToMark(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Insert a new mark.
     * created_at will be set to NOW() by the SQL if using the query below.
     */
    public boolean insert(Mark m) {
        String sql = "INSERT INTO marks (student_id, subject, semester, marks, max_marks, credit, created_at) VALUES (?, ?, ?, ?, ?, ?, NOW())";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, m.getStudentId());
            ps.setString(2, m.getSubject());
            ps.setInt(3, m.getSemester());
            ps.setInt(4, m.getMarks());
            ps.setInt(5, m.getMaxMarks());
            ps.setDouble(6, m.getCredit());
            int affected = ps.executeUpdate();
            if (affected == 1) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) m.setId(keys.getInt(1));
                }
                // fetch created_at to populate object (optional)
                Mark created = findById(m.getId());
                if (created != null) m.setCreatedAt(created.getCreatedAt());
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Delete a mark by id.
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM marks WHERE id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Delete all marks for a student (useful when deleting a student).
     */
    public boolean deleteByStudentId(int studentId) {
        String sql = "DELETE FROM marks WHERE student_id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Mark mapRowToMark(ResultSet rs) throws SQLException {
        Mark m = new Mark();
        m.setId(rs.getInt("id"));
        m.setStudentId(rs.getInt("student_id"));
        m.setSubject(rs.getString("subject"));
        m.setSemester(rs.getInt("semester"));
        m.setMarks(rs.getInt("marks"));
        m.setMaxMarks(rs.getInt("max_marks"));
        // handle numeric/double credit column
        try {
            m.setCredit(rs.getDouble("credit"));
        } catch (SQLException ignore) {
            m.setCredit(1.0);
        }
        // NEW: created_at as Timestamp
        try {
            Timestamp ts = rs.getTimestamp("created_at");
            m.setCreatedAt(ts);
        } catch (SQLException ignore) {
            m.setCreatedAt(null);
        }
        return m;
    }
}
