package com.stadium.dao;

import com.stadium.model.Ticket;
import com.stadium.model.Event;
import com.stadium.model.TicketStats;
import com.stadium.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDao {
    
    public List<Ticket> getTicketsByUserId(int userId) throws SQLException {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT t.*, e.* FROM ticket_sales_info t " +
                    "JOIN event_info e ON t.event_id = e.event_id " +
                    "WHERE t.user_id = ? ORDER BY t.purchase_time DESC";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Ticket ticket = new Ticket();
                ticket.setSalesId(rs.getInt("sales_id"));
                ticket.setUserId(rs.getInt("user_id"));
                ticket.setEventId(rs.getInt("event_id"));
                ticket.setSeatId(rs.getString("seat_id"));
                ticket.setPurchaseTime(rs.getTimestamp("purchase_time"));
                ticket.setOrderStatus(rs.getString("order_status"));
                
                Event event = new Event();
                event.setEventId(rs.getInt("event_id"));
                event.setEventName(rs.getString("event_name"));
                event.setEventType(rs.getString("event_type"));
                event.setTimeSchedule(rs.getString("time_schedule"));
                event.setStadium(rs.getString("stadium"));
                
                ticket.setEvent(event);
                tickets.add(ticket);
            }
        }
        return tickets;
    }
    
    public boolean purchaseTicket(Ticket ticket) throws SQLException {
        String sql = "INSERT INTO ticket_sales_info (user_id, event_id, seat_id, purchase_time, order_status) " +
                    "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, ticket.getUserId());
            stmt.setInt(2, ticket.getEventId());
            stmt.setString(3, ticket.getSeatId());
            stmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
            stmt.setString(5, "已订票");
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    public boolean insert(Ticket ticket) throws SQLException {
        String sql = "INSERT INTO ticket_sales_info (user_id, event_id, seat_id) VALUES (?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, ticket.getUserId());
            stmt.setInt(2, ticket.getEventId());
            stmt.setString(3, ticket.getSeatId());
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    public List<Ticket> getAllTickets() throws SQLException {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT t.*, e.* FROM ticket_sales_info t " +
                    "JOIN event_info e ON t.event_id = e.event_id " +
                    "ORDER BY t.purchase_time DESC";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Ticket ticket = new Ticket();
                ticket.setSalesId(rs.getInt("sales_id"));
                ticket.setUserId(rs.getInt("user_id"));
                ticket.setEventId(rs.getInt("event_id"));
                ticket.setSeatId(rs.getString("seat_id"));
                ticket.setPurchaseTime(rs.getTimestamp("purchase_time"));
                ticket.setOrderStatus(rs.getString("order_status"));
                
                Event event = new Event();
                event.setEventId(rs.getInt("event_id"));
                event.setEventName(rs.getString("event_name"));
                event.setEventType(rs.getString("event_type"));
                event.setTimeSchedule(rs.getString("time_schedule"));
                event.setStadium(rs.getString("stadium"));
                
                ticket.setEvent(event);
                tickets.add(ticket);
            }
        }
        return tickets;
    }
    
    public int getCount() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM ticket_sales_info";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? rs.getInt("total") : 0;
        }
    }
    
    public int getSoldCount() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM ticket_sales_info WHERE order_status = '已付款'";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? rs.getInt("total") : 0;
        }
    }
    
    public double getTotalRevenue() throws SQLException {
        String sql = "SELECT SUM(e.ticket_price) as total FROM ticket_sales_info t " +
                    "JOIN event_info e ON t.event_id = e.event_id " +
                    "WHERE t.order_status = '已付款'";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? rs.getDouble("total") : 0.0;
        }
    }
    
    public List<TicketStats> getEventStats() throws SQLException {
        List<TicketStats> stats = new ArrayList<>();
        String sql = "SELECT e.event_name, e.seats_total, " +
                    "COUNT(t.sales_id) as sold_tickets, " +
                    "SUM(e.ticket_price) as revenue " +
                    "FROM event_info e " +
                    "LEFT JOIN ticket_sales_info t ON e.event_id = t.event_id " +
                    "GROUP BY e.event_id";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                TicketStats stat = new TicketStats();
                stat.setEventName(rs.getString("event_name"));
                stat.setTotalTickets(rs.getInt("seats_total"));
                stat.setSoldTickets(rs.getInt("sold_tickets"));
                stat.setRemainingTickets(stat.getTotalTickets() - stat.getSoldTickets());
                stat.setRevenue(rs.getDouble("revenue"));
                stats.add(stat);
            }
        }
        return stats;
    }
} 