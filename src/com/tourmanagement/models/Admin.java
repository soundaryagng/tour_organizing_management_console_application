package com.tourmanagement.models;

public class Admin extends User {
    private static final long serialVersionUID = 1L;
    private String adminLevel;
    private String department;
    
    public Admin(String userId, String name, String email, String phone, String password, 
                 String adminLevel, String department) {
        super(userId, name, email, phone, password);
        this.adminLevel = adminLevel;
        this.department = department;
    }
    
    public String getAdminLevel() { return adminLevel; }
    public void setAdminLevel(String adminLevel) { this.adminLevel = adminLevel; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    @Override
    public String getUserType() {
        return "Admin";
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(" | Level: %s | Dept: %s", adminLevel, department);
    }
}
