package com.tourmanagement.models;

import java.io.Serializable;
import java.util.Date;

public class Review implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String reviewId;
    private String packageId;
    private String customerId;
    private int rating;
    private String comment;
    private Date reviewDate;
    private String title;
    private boolean verifiedPurchase;
    
    public Review(String reviewId, String packageId, String customerId, 
                  int rating, String comment, Date reviewDate) {
        this.reviewId = reviewId;
        this.packageId = packageId;
        this.customerId = customerId;
        this.rating = rating;
        this.comment = comment;
        this.reviewDate = reviewDate;
        this.title = "";
        this.verifiedPurchase = false;
    }
    
    public String getReviewId() { return reviewId; }
    public String getPackageId() { return packageId; }
    public String getCustomerId() { return customerId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public Date getReviewDate() { return reviewDate; }
    public String getTitle() { return title; }
    public boolean isVerifiedPurchase() { return verifiedPurchase; }
    
    public void setTitle(String title) { this.title = title; }
    public void setVerifiedPurchase(boolean verifiedPurchase) { this.verifiedPurchase = verifiedPurchase; }
    
    public void display() {
        System.out.println("\n========================================");
        System.out.println("Rating: " + rating + "/5");
        if (!title.isEmpty()) {
            System.out.println("Title: " + title);
        }
        System.out.println("----------------------------------------");
        System.out.println(comment);
        System.out.println("----------------------------------------");
        System.out.println("Customer: " + customerId);
        System.out.println("Date: " + reviewDate);
        if (verifiedPurchase) {
            System.out.println("✓ Verified Purchase");
        }
        System.out.println("========================================");
    }
    
    @Override
    public String toString() {
        return String.format("Rating: %d/5 | %s\n%s", rating, reviewDate, comment);
    }
}
