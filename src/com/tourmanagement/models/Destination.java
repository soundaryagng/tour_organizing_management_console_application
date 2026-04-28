package com.tourmanagement.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Destination implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String destinationId;
    private String destinationName;
    private String location;
    private String state;
    private String country;
    private String bestSeason;
    private List<String> attractions;
    private String climate;
    private double rating;
    private int totalReviews;
    
    public Destination(String destinationId, String destinationName, String location, 
                      String state, String country, String bestSeason, String climate) {
        this.destinationId = destinationId;
        this.destinationName = destinationName;
        this.location = location;
        this.state = state;
        this.country = country;
        this.bestSeason = bestSeason;
        this.climate = climate;
        this.attractions = new ArrayList<>();
        this.rating = 4.0;
        this.totalReviews = 0;
        setDefaultAttractions();
    }
    
    private void setDefaultAttractions() {
        switch (destinationName) {
            case "Manali":
                attractions.add("Rohtang Pass");
                attractions.add("Solang Valley");
                attractions.add("Hadimba Temple");
                attractions.add("Old Manali");
                attractions.add("River Rafting");
                break;
            case "Goa":
                attractions.add("Baga Beach");
                attractions.add("Calangute Beach");
                attractions.add("Fort Aguada");
                attractions.add("Basilica of Bom Jesus");
                attractions.add("Dudhsagar Falls");
                break;
            case "Jaipur":
                attractions.add("Amer Fort");
                attractions.add("City Palace");
                attractions.add("Hawa Mahal");
                attractions.add("Jantar Mantar");
                attractions.add("Jal Mahal");
                break;
            case "Kochi":
                attractions.add("Chinese Fishing Nets");
                attractions.add("Mattancherry Palace");
                attractions.add("Jewish Synagogue");
                attractions.add("Marine Drive");
                attractions.add("Kathakali Performance");
                break;
            case "Agra":
                attractions.add("Taj Mahal");
                attractions.add("Agra Fort");
                attractions.add("Fatehpur Sikri");
                attractions.add("Mehtab Bagh");
                attractions.add("Local Markets");
                break;
            case "Shimla":
                attractions.add("The Ridge");
                attractions.add("Mall Road");
                attractions.add("Jakhoo Temple");
                attractions.add("Kufri");
                break;
        }
    }
    
    public String getDestinationId() { return destinationId; }
    public String getDestinationName() { return destinationName; }
    public String getLocation() { return location; }
    public String getState() { return state; }
    public String getCountry() { return country; }
    public String getBestSeason() { return bestSeason; }
    public List<String> getAttractions() { return attractions; }
    public String getClimate() { return climate; }
    public double getRating() { return rating; }
    public int getTotalReviews() { return totalReviews; }
    
    public void setRating(double rating) { 
        this.rating = rating;
        this.totalReviews++;
    }
    
    @Override
    public String toString() {
        return String.format("%s (%s, %s) | Season: %s | Rating: %.1f/5",
                destinationName, location, state, bestSeason, rating);
    }
    
    public void displayDetails() {
        System.out.println("\n========================================");
        System.out.println("Destination: " + destinationName);
        System.out.println("========================================");
        System.out.println("Location: " + location + ", " + state + ", " + country);
        System.out.println("Best Season: " + bestSeason);
        System.out.println("Climate: " + climate);
        System.out.println("Rating: " + rating + "/5 (" + totalReviews + " reviews)");
        System.out.println("\nTop Attractions:");
        for (String attr : attractions) {
            System.out.println("  • " + attr);
        }
        System.out.println("========================================");
    }
}
