package com.sms.dao;

import com.sms.model.Admin;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Plain JDBC. The DataSource is injected by Spring (see applicationContext.xml). */
public class AdminDaoImpl implements AdminDao {

    private DataSource dataSource;

    // Setter injection: Spring calls this because of <property name="dataSource" .../> in the XML
    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Admin findByUsername(String username) {
        String sql = "SELECT id, username, password_hash FROM admin WHERE username = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Admin a = new Admin();
                    a.setId(rs.getInt("id"));
                    a.setUsername(rs.getString("username"));
                    a.setPasswordHash(rs.getString("password_hash"));
                    return a;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error while finding admin", e);
        }
        return null;
    }
}
