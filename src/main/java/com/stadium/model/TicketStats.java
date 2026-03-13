package com.stadium.model;

public class TicketStats {
    private String eventName;
    private int totalTickets;
    private int soldTickets;
    private int remainingTickets;
    private double revenue;
    
    public String getEventName() {
        return eventName;
    }
    
    public void setEventName(String eventName) {
        this.eventName = eventName;
    }
    
    public int getTotalTickets() {
        return totalTickets;
    }
    
    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
    }
    
    public int getSoldTickets() {
        return soldTickets;
    }
    
    public void setSoldTickets(int soldTickets) {
        this.soldTickets = soldTickets;
    }
    
    public int getRemainingTickets() {
        return remainingTickets;
    }
    
    public void setRemainingTickets(int remainingTickets) {
        this.remainingTickets = remainingTickets;
    }
    
    public double getRevenue() {
        return revenue;
    }
    
    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }
} 