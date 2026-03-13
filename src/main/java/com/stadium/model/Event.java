package com.stadium.model;

import java.math.BigDecimal;

public class Event {
    private int eventId;
    private String eventName;
    private String eventType;
    private String timeSchedule;
    private String stadium;
    private int seatsTotal;
    private int seatsAvailable;
    private BigDecimal ticketPrice;
    
    // Getters and Setters
    public int getEventId() {
        return eventId;
    }
    
    public void setEventId(int eventId) {
        this.eventId = eventId;
    }
    
    public String getEventName() {
        return eventName;
    }
    
    public void setEventName(String eventName) {
        this.eventName = eventName;
    }
    
    public String getEventType() {
        return eventType;
    }
    
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
    
    public String getTimeSchedule() {
        return timeSchedule;
    }
    
    public void setTimeSchedule(String timeSchedule) {
        this.timeSchedule = timeSchedule;
    }
    
    public String getStadium() {
        return stadium;
    }
    
    public void setStadium(String stadium) {
        this.stadium = stadium;
    }
    
    public int getSeatsTotal() {
        return seatsTotal;
    }
    
    public void setSeatsTotal(int seatsTotal) {
        this.seatsTotal = seatsTotal;
    }
    
    public int getSeatsAvailable() {
        return seatsAvailable;
    }
    
    public void setSeatsAvailable(int seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }
    
    public BigDecimal getTicketPrice() {
        return ticketPrice;
    }
    
    public void setTicketPrice(BigDecimal ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
} 