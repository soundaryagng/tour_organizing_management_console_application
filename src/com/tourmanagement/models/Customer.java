package com.tourmanagement.models;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User {
    private static final long serialVersionUID = 1L;
    private MembershipCard membershipCard;
    private List<String> bookingIds;
    private List<String> reviewIds;
    private double totalSpent;
    private int loyaltyPoints;
    private String dateOfBirth;
    private String gender;
    
    public Customer(String userId, String name, String email, String phone, String password) {
        super(userId, name, email, phone, password);
        this.bookingIds = new ArrayList<>();
        this.reviewIds = new ArrayList<>();
        this.totalSpent = 0.0;
        this.loyaltyPoints = 0;
        this.membershipCard = new MembershipCard(userId, name, "Basic", 0.0);
    }
    
    public MembershipCard getMembershipCard() { return membershipCard; }
    public void setMembershipCard(MembershipCard membershipCard) { this.membershipCard = membershipCard; }
    
    public List<String> getBookingIds() { return bookingIds; }
    public void addBookingId(String bookingId) { 
        this.bookingIds.add(bookingId);
        updateMembershipLevel();
    }
    
    public List<String> getReviewIds() { return reviewIds; }
    public void addReviewId(String reviewId) { this.reviewIds.add(reviewId); }
    
    public double getTotalSpent() { return totalSpent; }
    public void addToTotalSpent(double amount) { 
        this.totalSpent += amount;
        this.loyaltyPoints += (int)(amount / 100);
        updateMembershipLevel();
    }
    
    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(int loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
    
    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    private void updateMembershipLevel() {
        if (totalSpent >= 50000) {
            membershipCard.setMembershipLevel("Platinum");
            membershipCard.setDiscountRate(15.0);
        } else if (totalSpent >= 25000) {
            membershipCard.setMembershipLevel("Gold");
            membershipCard.setDiscountRate(10.0);
        } else if (totalSpent >= 10000) {
            membershipCard.setMembershipLevel("Silver");
            membershipCard.setDiscountRate(5.0);
        } else {
            membershipCard.setMembershipLevel("Basic");
            membershipCard.setDiscountRate(0.0);
        }
        membershipCard.setPoints(loyaltyPoints);
    }
    
    @Override
    public String getUserType() {
        return "Customer";
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format("\nTotal Spent: ₹%.2f | Points: %d",
                totalSpent, loyaltyPoints);
    }
}
