package com.tourmanagement.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TourPackage implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String packageId;
    private String packageName;
    private Destination destination;
    private String packageType;
    private int durationDays;
    private double basePrice;
    private double finalPrice;
    private int availableSeats;
    private List<String> inclusions;
    private List<String> exclusions;
    private String description;
    private boolean isActive;
    
    public TourPackage(String packageId, String packageName, Destination destination, 
                       String packageType, int durationDays, double basePrice, 
                       int availableSeats, String description) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.destination = destination;
        this.packageType = packageType;
        this.durationDays = durationDays;
        this.basePrice = basePrice;
        this.availableSeats = availableSeats;
        this.description = description;
        this.inclusions = new ArrayList<>();
        this.exclusions = new ArrayList<>();
        this.isActive = true;
        calculateFinalPrice();
        setDefaultInclusionsExclusions();
    }
    
    private void calculateFinalPrice() {
        double multiplier = 1.0;
        switch (packageType) {
            case "Economy":
                multiplier = 0.8;
                break;
            case "Standard":
                multiplier = 1.0;
                break;
            case "Premium":
                multiplier = 1.5;
                break;
            case "Luxury":
                multiplier = 2.5;
                break;
        }
        this.finalPrice = basePrice * multiplier;
    }
    
    private void setDefaultInclusionsExclusions() {
        switch (packageType) {
            case "Economy":
                inclusions.add("Basic Accommodation (3-star)");
                inclusions.add("Shared Transport");
                inclusions.add("Basic Meals (Breakfast only)");
                inclusions.add("Standard Sightseeing");
                exclusions.add("Adventure Activities");
                exclusions.add("Luxury Dining");
                exclusions.add("Personal Expenses");
                break;
            case "Standard":
                inclusions.add("Good Accommodation (4-star)");
                inclusions.add("Private Transport");
                inclusions.add("All Meals (Breakfast, Lunch, Dinner)");
                inclusions.add("All Major Sightseeing");
                inclusions.add("Basic Adventure Activities");
                exclusions.add("Premium Activities");
                exclusions.add("Spa Services");
                break;
            case "Premium":
                inclusions.add("Luxury Accommodation (5-star)");
                inclusions.add("Private Luxury Transport");
                inclusions.add("Gourmet Meals");
                inclusions.add("All Sightseeing with Guide");
                inclusions.add("Premium Adventure Activities");
                inclusions.add("Spa Services");
                exclusions.add("Personal Shopping");
                break;
            case "Luxury":
                inclusions.add("Ultra-Luxury Resorts");
                inclusions.add("Private Chauffeur");
                inclusions.add("Fine Dining Experience");
                inclusions.add("Private Guided Tours");
                inclusions.add("All Premium Activities");
                inclusions.add("24/7 Personal Butler");
                exclusions.add("Nothing - All Included");
                break;
        }
    }
    
    public String getPackageId() { return packageId; }
    public String getPackageName() { return packageName; }
    public Destination getDestination() { return destination; }
    public String getPackageType() { return packageType; }
    public int getDurationDays() { return durationDays; }
    public double getBasePrice() { return basePrice; }
    public double getFinalPrice() { return finalPrice; }
    public int getAvailableSeats() { return availableSeats; }
    public List<String> getInclusions() { return inclusions; }
    public List<String> getExclusions() { return exclusions; }
    public String getDescription() { return description; }
    public boolean isActive() { return isActive; }
    
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public void setActive(boolean active) { isActive = active; }
    
    public boolean bookSeats(int seats) {
        if (seats <= availableSeats && isActive) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (%s) | ₹%.2f | %d days | Seats: %d",
                packageName, destination.getDestinationName(), packageType, 
                finalPrice, durationDays, availableSeats);
    }
    
    public void displayDetails() {
        System.out.println("\n========================================");
        System.out.println("Package: " + packageName + " (" + packageType + ")");
        System.out.println("========================================");
        System.out.println("ID: " + packageId);
        System.out.println("Destination: " + destination.getDestinationName());
        System.out.println("Location: " + destination.getLocation());
        System.out.println("Duration: " + durationDays + " days");
        System.out.println("Price: ₹" + finalPrice + " per person");
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("\nInclusions:");
        for (String inc : inclusions) {
            System.out.println("" + inc);
        }
        System.out.println("\nExclusions:");
        for (String exc : exclusions) {
            System.out.println("" + exc);
        }
        System.out.println("\nDescription: " + description);
        System.out.println("========================================");
    }
}
