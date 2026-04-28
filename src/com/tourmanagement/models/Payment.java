package com.tourmanagement.models;

import java.io.Serializable;
import java.util.Date;

public class Payment implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String paymentId;
    private String bookingId;
    private String customerId;
    private double amount;
    private Date paymentDate;
    private String paymentMethod;
    private String status;
    private String transactionId;
    private String cardNumber;
    private String upiId;
    
    public Payment(String paymentId, String bookingId, String customerId, 
                   double amount, Date paymentDate, String paymentMethod) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.status = "Completed";
        this.transactionId = "TXN" + System.currentTimeMillis();
    }
    
    public String getPaymentId() { return paymentId; }
    public String getBookingId() { return bookingId; }
    public String getCustomerId() { return customerId; }
    public double getAmount() { return amount; }
    public Date getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getStatus() { return status; }
    public String getTransactionId() { return transactionId; }
    public String getCardNumber() { return cardNumber; }
    public String getUpiId() { return upiId; }
    
    public void setStatus(String status) { this.status = status; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
    public void setUpiId(String upiId) { this.upiId = upiId; }
    
    public void displayReceipt() {
        System.out.println("\n========================================");
        System.out.println("           PAYMENT RECEIPT");
        System.out.println("========================================");
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Date: " + paymentDate);
        System.out.println("----------------------------------------");
        System.out.println("Amount: ₹" + amount);
        System.out.println("Payment Method: " + paymentMethod);
        if (cardNumber != null) {
            System.out.println("Card Number: " + cardNumber);
        }
        if (upiId != null) {
            System.out.println("UPI ID: " + upiId);
        }
        System.out.println("Status: " + status);
        System.out.println("========================================");
    }
    
    @Override
    public String toString() {
        return String.format("Payment ID: %s | Booking: %s | Amount: ₹%.2f | Method: %s",
                paymentId, bookingId, amount, paymentMethod);
    }
}

