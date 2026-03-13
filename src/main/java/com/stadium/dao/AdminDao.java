package com.stadium.dao;

import com.stadium.model.Admin;
import com.stadium.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDao {
    
    public Admin login(String username, String password) throws SQLException {
        String sql = "SELECT * FROM admin_info WHERE username = ? AND password = ?";
        System.out.println("尝试管理员登录 - 用户名: " + username);
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("找到管理员账号");
                    Admin admin = new Admin();
                    admin.setId(rs.getInt("id"));
                    admin.setUsername(rs.getString("username"));
                    admin.setRole(rs.getString("role"));
                    return admin;
                }
                System.out.println("未找到管理员账号");
            }
        }
        return null;
    }
} 