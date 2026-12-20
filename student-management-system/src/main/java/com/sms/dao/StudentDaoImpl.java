package com.sms.dao;

import com.sms.model.Student;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** All student database work, written with plain JDBC (Connection, PreparedStatement, ResultSet). */
public class StudentDaoImpl implements StudentDao {

    private DataSource dataSource;

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // Converts the current row of a ResultSet into a Student object
    private Student mapRow(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setStudentId(rs.getInt("student_id"));
        s.setName(rs.getString("name"));
        s.setAge(rs.getInt("age"));
        s.setGender(rs.getString("gender"));
        s.setEmail(rs.getString("email"));
        s.setMobile(rs.getString("mobile"));
        s.setCourse(rs.getString("course"));
        s.setAddress(rs.getString("address"));
        s.setUsername(rs.getString("username"));
        s.setPassword(rs.getString("password_hash")); // this is the hash
        return s;
    }

    @Override
    public void save(Student s) {
        String sql = "INSERT INTO student (name, age, gender, email, mobile, course, address, username, password_hash) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getGender());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getMobile());
            ps.setString(6, s.getCourse());
            ps.setString(7, s.getAddress());
            ps.setString(8, s.getUsername());
            ps.setString(9, s.getPassword()); // already hashed by the controller
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Database error while saving student", e);
        }
    }

    @Override
    public List<Student> findAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student ORDER BY student_id";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while listing students", e);
        }
        return list;
    }

    @Override
    public Student findById(int studentId) {
        String sql = "SELECT * FROM student WHERE student_id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while finding student", e);
        }
        return null;
    }

    @Override
    public Student findByUsername(String username) {
        String sql = "SELECT * FROM student WHERE username = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while finding student", e);
        }
        return null;
    }

    @Override
    public void update(Student s) {
        String sql = "UPDATE student SET name=?, age=?, gender=?, email=?, mobile=?, course=?, address=? "
                   + "WHERE student_id=?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getGender());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getMobile());
            ps.setString(6, s.getCourse());
            ps.setString(7, s.getAddress());
            ps.setInt(8, s.getStudentId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Database error while updating student", e);
        }
    }

    @Override
    public void updateContact(int studentId, String mobile, String address) {
        String sql = "UPDATE student SET mobile=?, address=? WHERE student_id=?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mobile);
            ps.setString(2, address);
            ps.setInt(3, studentId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Database error while updating profile", e);
        }
    }

    @Override
    public void delete(int studentId) {
        String sql = "DELETE FROM student WHERE student_id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Database error while deleting student", e);
        }
    }

    @Override
    public boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM student WHERE username = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while checking username", e);
        }
    }

    @Override
    public boolean emailExists(String email, int excludeStudentId) {
        String sql = "SELECT COUNT(*) FROM student WHERE email = ? AND student_id <> ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setInt(2, excludeStudentId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while checking email", e);
        }
    }
}
