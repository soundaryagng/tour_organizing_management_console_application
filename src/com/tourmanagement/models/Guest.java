package com.tourmanagement.models;

public class Guest extends User {
    private static final long serialVersionUID = 1L;
    private String sessionId;
    private String ipAddress;
    private String browsingHistory;
    
    public Guest(String userId, String name, String email, String phone, String password, 
                 String sessionId, String ipAddress) {
        super(userId, name, email, phone, password);
        this.sessionId = sessionId;
        this.ipAddress = ipAddress;
        this.browsingHistory = "";
    }
    
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    
    public String getBrowsingHistory() { return browsingHistory; }
    public void addToBrowsingHistory(String page) { 
        this.browsingHistory += page + " | "; 
    }
    
    @Override
    public String getUserType() {
        return "Guest";
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(" | Session: %s | IP: %s", sessionId, ipAddress);
    }
}
