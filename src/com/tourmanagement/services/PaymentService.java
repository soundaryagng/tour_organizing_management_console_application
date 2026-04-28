package com.tourmanagement.services;

import com.tourmanagement.models.*;
import java.util.*;

public class PaymentService {
    private Map<String, Payment> payments;
    private int paymentCounter;
    
    public PaymentService() {
        this.payments = new HashMap<>();
        loadData();
        if (payments.isEmpty()) {
            this.paymentCounter = 5000;
        }
    }
    
    private void loadData() {
        payments = FileService.loadPayments();
        if (payments == null) {
            payments = new HashMap<>();
        }
        int maxId = 5000;
        for (String id : payments.keySet()) {
            try {
                int num = Integer.parseInt(id.substring(1));
                if (num > maxId) maxId = num;
            } catch (NumberFormatException e) {}
        }
        paymentCounter = maxId;
    }
    
    private void saveData() {
        FileService.savePayments(payments);
    }
    
    public Payment processPayment(Booking booking, Customer customer, String paymentMethod, 
                                 String paymentDetails) {
        double amount = booking.getFinalAmount();
        String paymentId = "P" + (++paymentCounter);
        Payment payment = new Payment(paymentId, booking.getBookingId(), 
                                     customer.getUserId(), amount, new Date(), paymentMethod);
        
        if (paymentMethod.equals("Credit Card") || paymentMethod.equals("Debit Card")) {
            payment.setCardNumber(paymentDetails);
        } else if (paymentMethod.equals("UPI")) {
            payment.setUpiId(paymentDetails);
        }
        
        payments.put(paymentId, payment);
        
        booking.setPaymentStatus("Paid");
        booking.setStatus("Confirmed");
        
        customer.addToTotalSpent(amount);
        
        saveData();
        
        String receiptContent = generateReceiptContent(payment);
        FileService.saveReceipt(receiptContent, paymentId);
        
        return payment;
    }
    
    private String generateReceiptContent(Payment payment) {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("           PAYMENT RECEIPT\n");
        sb.append("========================================\n");
        sb.append("Payment ID: ").append(payment.getPaymentId()).append("\n");
        sb.append("Transaction ID: ").append(payment.getTransactionId()).append("\n");
        sb.append("Booking ID: ").append(payment.getBookingId()).append("\n");
        sb.append("Customer ID: ").append(payment.getCustomerId()).append("\n");
        sb.append("Date: ").append(payment.getPaymentDate()).append("\n");
        sb.append("----------------------------------------\n");
        sb.append("Amount: ₹").append(payment.getAmount()).append("\n");
        sb.append("Payment Method: ").append(payment.getPaymentMethod()).append("\n");
        if (payment.getCardNumber() != null) {
            sb.append("Card Number: ").append(payment.getCardNumber()).append("\n");
        }
        if (payment.getUpiId() != null) {
            sb.append("UPI ID: ").append(payment.getUpiId()).append("\n");
        }
        sb.append("Status: ").append(payment.getStatus()).append("\n");
        sb.append("========================================\n");
        return sb.toString();
    }
    
    public Payment getPayment(String paymentId) {
        return payments.get(paymentId);
    }
    
    public List<Payment> getCustomerPayments(String customerId) {
        List<Payment> customerPayments = new ArrayList<>();
        for (Payment payment : payments.values()) {
            if (payment.getCustomerId().equals(customerId)) {
                customerPayments.add(payment);
            }
        }
        return customerPayments;
    }
    
    public double getTotalRevenue() {
        double total = 0;
        for (Payment payment : payments.values()) {
            if (payment.getStatus().equals("Completed")) {
                total += payment.getAmount();
            }
        }
        return total;
    }
    
    public Map<String, Double> getPaymentMethodBreakdown() {
        Map<String, Double> breakdown = new HashMap<>();
        for (Payment payment : payments.values()) {
            breakdown.merge(payment.getPaymentMethod(), payment.getAmount(), Double::sum);
        }
        return breakdown;
    }
}
