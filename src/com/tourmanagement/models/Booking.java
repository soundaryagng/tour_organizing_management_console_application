package com.tourmanagement.models;

import java.io.Serializable;
import java.util.Date;

public class Booking implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String bookingId;
    private String customerId;
    private TourPackage tourPackage;
    private int numberOfSeats;
    private double totalAmount;
    private double discountAmount;
    private double finalAmount;
    private Date bookingDate;
    private String status;
    private String specialRequests;
    private String paymentStatus;
    
    public Booking(String bookingId, String customerId, TourPackage tourPackage, 
                   int numberOfSeats, Date bookingDate) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.tourPackage = tourPackage;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = bookingDate;
        this.status = "Pending Payment";
        this.paymentStatus = "Unpaid";
        this.totalAmount = tourPackage.getFinalPrice() * numberOfSeats;
        this.discountAmount = 0;
        this.finalAmount = totalAmount;
        this.specialRequests = "";
    }
    
    public String getBookingId() { return bookingId; }
    public String getCustomerId() { return customerId; }
    public TourPackage getTourPackage() { return tourPackage; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public double getTotalAmount() { return totalAmount; }
    public double getDiscountAmount() { return discountAmount; }
    public double getFinalAmount() { return finalAmount; }
    public Date getBookingDate() { return bookingDate; }
    public String getStatus() { return status; }
    public String getSpecialRequests() { return specialRequests; }
    public String getPaymentStatus() { return paymentStatus; }
    
    public void setStatus(String status) { this.status = status; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    
    public void applyDiscount(double discountRate) {
        this.discountAmount = totalAmount * (discountRate / 100);
        this.finalAmount = totalAmount - discountAmount;
    }
    
    @Override
    public String toString() {
        return String.format("Booking ID: %s | Package: %s | Seats: %d | Amount: ₹%.2f | Status: %s",
                bookingId, tourPackage.getPackageName(), numberOfSeats, finalAmount, status);
    }
    
    public void displayInvoice() {
        System.out.println("\n========================================");
        System.out.println("           BOOKING INVOICE");
        System.out.println("========================================");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Booking Date: " + bookingDate);
        System.out.println("----------------------------------------");
        System.out.println("Package: " + tourPackage.getPackageName());
        System.out.println("Destination: " + tourPackage.getDestination().getDestinationName());
        System.out.println("Duration: " + tourPackage.getDurationDays() + " days");
        System.out.println("Number of Seats: " + numberOfSeats);
        System.out.println("Price per Seat: ₹" + tourPackage.getFinalPrice());
        System.out.println("----------------------------------------");
        System.out.println("Total Amount: ₹" + totalAmount);
        if (discountAmount > 0) {
            System.out.println("Discount: ₹" + discountAmount);
            System.out.println("Final Amount: ₹" + finalAmount);
        }
        System.out.println("----------------------------------------");
        System.out.println("Payment Status: " + paymentStatus);
        System.out.println("Booking Status: " + status);
        if (!specialRequests.isEmpty()) {
            System.out.println("Special Requests: " + specialRequests);
        }
        System.out.println("========================================");
    }
}
