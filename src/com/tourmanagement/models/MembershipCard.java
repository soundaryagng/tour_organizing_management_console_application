package com.tourmanagement.models;

import java.io.Serializable;

public class MembershipCard implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String cardId;
    private String customerName;
    private String membershipLevel;
    private double discountRate;
    private int points;
    private String validFrom;
    private String validUntil;
    
    public MembershipCard(String cardId, String customerName, String membershipLevel, double discountRate) {
        this.cardId = cardId;
        this.customerName = customerName;
        this.membershipLevel = membershipLevel;
        this.discountRate = discountRate;
        this.points = 0;
        this.validFrom = new java.util.Date().toString();
    }
    
    public String getCardId() { return cardId; }
    public String getCustomerName() { return customerName; }
    public String getMembershipLevel() { return membershipLevel; }
    public double getDiscountRate() { return discountRate; }
    public int getPoints() { return points; }
    public String getValidFrom() { return validFrom; }
    public String getValidUntil() { return validUntil; }
    
    public void setMembershipLevel(String membershipLevel) { this.membershipLevel = membershipLevel; }
    public void setDiscountRate(double discountRate) { this.discountRate = discountRate; }
    public void setPoints(int points) { this.points = points; }
    public void setValidUntil(String validUntil) { this.validUntil = validUntil; }
    
    public double applyDiscount(double amount) {
        return amount * (1 - discountRate / 100);
    }
    
    public String getCardDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("        MEMBERSHIP CARD\n");
        sb.append("========================================\n");
        sb.append("Card ID: ").append(cardId).append("\n");
        sb.append("Member Name: ").append(customerName).append("\n");
        sb.append("Membership Level: ").append(membershipLevel).append("\n");
        sb.append("Discount Rate: ").append(discountRate).append("%\n");
        sb.append("Loyalty Points: ").append(points).append("\n");
        sb.append("Valid From: ").append(validFrom).append("\n");
        if (validUntil != null) {
            sb.append("Valid Until: ").append(validUntil).append("\n");
        }
        sb.append("========================================");
        return sb.toString();
    }
    
    @Override
    public String toString() {
        return String.format("%s | Level: %s | Discount: %.1f%% | Points: %d",
                cardId, membershipLevel, discountRate, points);
    }
}
