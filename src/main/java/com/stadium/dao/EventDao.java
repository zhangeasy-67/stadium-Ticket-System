package com.stadium.dao;

import com.stadium.model.Event;
import com.stadium.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDao {
    
    public List<Event> getAllEvents() throws SQLException {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM event_info ORDER BY event_id DESC";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Event event = new Event();
                event.setEventId(rs.getInt("event_id"));
                event.setEventName(rs.getString("event_name"));
                event.setEventType(rs.getString("event_type"));
                event.setTimeSchedule(rs.getString("time_schedule"));
                event.setStadium(rs.getString("stadium"));
                event.setSeatsTotal(rs.getInt("seats_total"));
                event.setSeatsAvailable(rs.getInt("seats_available"));
                event.setTicketPrice(rs.getBigDecimal("ticket_price"));
                events.add(event);
            }
        }
        return events;
    }
    
    public boolean insert(Event event) throws SQLException {
        String sql = "INSERT INTO event_info (event_name, event_type, time_schedule, stadium, seats_total, seats_available, ticket_price) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, event.getEventName());
            stmt.setString(2, event.getEventType());
            stmt.setString(3, event.getTimeSchedule());
            stmt.setString(4, event.getStadium());
            stmt.setInt(5, event.getSeatsTotal());
            stmt.setInt(6, event.getSeatsTotal());
            stmt.setBigDecimal(7, event.getTicketPrice());
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    public Event findById(int eventId) throws SQLException {
        String sql = "SELECT * FROM event_info WHERE event_id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, eventId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Event event = new Event();
                event.setEventId(rs.getInt("event_id"));
                event.setEventName(rs.getString("event_name"));
                event.setEventType(rs.getString("event_type"));
                event.setTimeSchedule(rs.getString("time_schedule"));
                event.setStadium(rs.getString("stadium"));
                event.setSeatsTotal(rs.getInt("seats_total"));
                event.setSeatsAvailable(rs.getInt("seats_available"));
                event.setTicketPrice(rs.getBigDecimal("ticket_price"));
                return event;
            }
        }
        return null;
    }
    
    public boolean update(Event event) throws SQLException {
        String sql = "UPDATE event_info SET event_name = ?, event_type = ?, time_schedule = ?, " +
                    "stadium = ?, seats_total = ?, seats_available = ?, ticket_price = ? WHERE event_id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, event.getEventName());
            stmt.setString(2, event.getEventType());
            stmt.setString(3, event.getTimeSchedule());
            stmt.setString(4, event.getStadium());
            stmt.setInt(5, event.getSeatsTotal());
            stmt.setInt(6, event.getSeatsAvailable());
            stmt.setBigDecimal(7, event.getTicketPrice());
            stmt.setInt(8, event.getEventId());
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    public boolean delete(int eventId) throws SQLException {
        // 先删除相关的票务记录
        String deleteTicketsSql = "DELETE FROM ticket_sales_info WHERE event_id = ?";
        // 再删除相关的订单记录
        String deleteOrdersSql = "DELETE FROM order_detail_info WHERE event_id = ?";
        // 最后删除赛事
        String sql = "DELETE FROM event_info WHERE event_id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ticketStmt = conn.prepareStatement(deleteTicketsSql);
             PreparedStatement orderStmt = conn.prepareStatement(deleteOrdersSql);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // 删除票务记录
            ticketStmt.setInt(1, eventId);
            ticketStmt.executeUpdate();
            
            // 删除订单记录
            orderStmt.setInt(1, eventId);
            orderStmt.executeUpdate();
            
            // 删除赛事
            stmt.setInt(1, eventId);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public int getCount() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM event_info";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? rs.getInt("total") : 0;
        }
    }
} 