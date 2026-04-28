package com.tourmanagement.services;

import com.tourmanagement.models.*;
import java.util.*;

public class BookingService {
    private Map<String, Booking> bookings;
    private int bookingCounter;
    
    public BookingService() {
        this.bookings = new HashMap<>();
        loadData();
        if (bookings.isEmpty()) {
            this.bookingCounter = 1000;
        }
    }
    
    private void loadData() {
        bookings = FileService.loadBookings(new HashMap<>());
        if (bookings == null) {
            bookings = new HashMap<>();
        }
        int maxId = 1000;
        for (String id : bookings.keySet()) {
            try {
                int num = Integer.parseInt(id.substring(1));
                if (num > maxId) maxId = num;
            } catch (NumberFormatException e) {}
        }
        bookingCounter = maxId;
    }
    
    private void saveData() {
        FileService.saveBookings(bookings);
    }
    
    public Booking createBooking(Customer customer, TourPackage tourPackage, int seats) {
        if (tourPackage.bookSeats(seats)) {
            String bookingId = "B" + (++bookingCounter);
            Booking booking = new Booking(bookingId, customer.getUserId(), tourPackage, seats, new Date());
            
            double discountRate = customer.getMembershipCard().getDiscountRate();
            if (discountRate > 0) {
                booking.applyDiscount(discountRate);
            }
            
            bookings.put(bookingId, booking);
            customer.addBookingId(bookingId);
            saveData();
            return booking;
        }
        return null;
    }
    
    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking != null && !booking.getStatus().equals("Cancelled")) {
            booking.setStatus("Cancelled");
            booking.setPaymentStatus("Cancelled");
            
            TourPackage tourPackage = booking.getTourPackage();
            tourPackage.setAvailableSeats(tourPackage.getAvailableSeats() + booking.getNumberOfSeats());
            
            saveData();
            return true;
        }
        return false;
    }
    
    public Booking getBooking(String bookingId) {
        return bookings.get(bookingId);
    }
    
    public List<Booking> getCustomerBookings(String customerId) {
        List<Booking> customerBookings = new ArrayList<>();
        for (Booking booking : bookings.values()) {
            if (booking.getCustomerId().equals(customerId)) {
                customerBookings.add(booking);
            }
        }
        return customerBookings;
    }
    
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }
    
    public void updatePaymentStatus(String bookingId, String status) {
        Booking booking = bookings.get(bookingId);
        if (booking != null) {
            booking.setPaymentStatus(status);
            if (status.equals("Paid")) {
                booking.setStatus("Confirmed");
            }
            saveData();
        }
    }
    
    public void displayBookings(List<Booking> bookingList) {
        if (bookingList.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        
        for (Booking booking : bookingList) {
            booking.displayInvoice();
        }
    }
    
    public void generateBookingReport() {
        List<Booking> allBookings = getAllBookings();
        FileService.generateBookingReport(allBookings, "booking_report");
    }
}
