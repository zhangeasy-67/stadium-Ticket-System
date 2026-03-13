package com.stadium.dao;

import com.stadium.model.Message;
import com.stadium.model.User;
import com.stadium.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDao {
    
    public List<Message> getAllMessages() throws SQLException {
        List<Message> messages = new ArrayList<>();
        String sql = "SELECT m.*, u.username FROM message_info m " +
                    "JOIN user_info u ON m.user_id = u.user_id " +
                    "ORDER BY m.post_time DESC";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Message message = new Message();
                message.setMessageId(rs.getInt("message_id"));
                message.setUserId(rs.getInt("user_id"));
                message.setMessageContent(rs.getString("message_content"));
                message.setPostTime(rs.getTimestamp("post_time"));
                
                // 设置关联的用户信息
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                message.setUser(user);
                
                messages.add(message);
            }
        }
        return messages;
    }
    
    public boolean addMessage(Message message) throws SQLException {
        String sql = "INSERT INTO message_info (user_id, message_content, post_time) VALUES (?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, message.getUserId());
            stmt.setString(2, message.getMessageContent());
            stmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    public boolean deleteMessage(int messageId) throws SQLException {
        String sql = "DELETE FROM message_info WHERE message_id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, messageId);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public int getCount() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM message_info";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? rs.getInt("total") : 0;
        }
    }
} 