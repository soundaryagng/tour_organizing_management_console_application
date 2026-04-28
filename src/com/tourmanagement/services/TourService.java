package com.tourmanagement.services;

import com.tourmanagement.models.*;
import java.util.*;
import java.util.stream.Collectors;

public class TourService {
    private Map<String, TourPackage> tourPackages;
    private Map<String, Destination> destinations;
    private Scanner scanner;
    
    public TourService() {
        this.tourPackages = new HashMap<>();
        this.destinations = new HashMap<>();
        this.scanner = new Scanner(System.in);
        loadData();
        if (tourPackages.isEmpty()) {
            initializeDestinations();
            initializeTourPackages();
            saveData();
        }
    }
    
    private void loadData() {
        destinations = FileService.loadDestinations();
        if (destinations == null) {
            destinations = new HashMap<>();
        }
        
        tourPackages = FileService.loadTours(destinations);
        if (tourPackages == null) {
            tourPackages = new HashMap<>();
        }
    }
    
    private void saveData() {
        FileService.saveDestinations(destinations);
        FileService.saveTours(tourPackages);
    }
    
    private void initializeDestinations() {
        destinations.put("D001", new Destination("D001", "Manali", "Kullu Valley", 
                         "Himachal Pradesh", "India", "May-Oct", "Pleasant"));
        destinations.put("D002", new Destination("D002", "Shimla", "Himalayan Foothills", 
                         "Himachal Pradesh", "India", "Apr-Aug", "Cool"));
        destinations.put("D003", new Destination("D003", "Agra", "Yamuna Riverbank", 
                         "Uttar Pradesh", "India", "Oct-Mar", "Extreme"));
        destinations.put("D004", new Destination("D004", "Jaipur", "Thar Desert", 
                         "Rajasthan", "India", "Nov-Mar", "Dry"));
        destinations.put("D005", new Destination("D005", "Goa", "Western Coast", 
                         "Goa", "India", "Oct-Mar", "Tropical"));
    }
    
    private void initializeTourPackages() {
        createPackageForDestination("D001", "Himalayan Adventure", 5, 15000, 20);
        createPackageForDestination("D002", "Queen of Hills", 4, 12000, 25);
        createPackageForDestination("D003", "Taj Mahal Heritage", 2, 8000, 30);
        createPackageForDestination("D004", "Royal Rajasthan", 4, 18000, 22);
        createPackageForDestination("D005", "Goa Beach Fun", 3, 10000, 35);
    }
    
    private void createPackageForDestination(String destId, String name, int duration, 
                                            double basePrice, int seats) {
        Destination dest = destinations.get(destId);
        if (dest != null) {
            String ecoId = "P" + (tourPackages.size() + 1);
            TourPackage ecoPackage = new TourPackage(ecoId, name + " - Economy", dest, 
                                     "Economy", duration, basePrice * 0.7, seats, 
                                     "Budget-friendly package");
            tourPackages.put(ecoId, ecoPackage);
            
            String stdId = "P" + (tourPackages.size() + 1);
            TourPackage stdPackage = new TourPackage(stdId, name + " - Standard", dest, 
                                     "Standard", duration, basePrice, seats, 
                                     "Comfortable package");
            tourPackages.put(stdId, stdPackage);
            
            String preId = "P" + (tourPackages.size() + 1);
            TourPackage prePackage = new TourPackage(preId, name + " - Premium", dest, 
                                     "Premium", duration, basePrice * 1.5, seats - 5, 
                                     "Luxury package");
            tourPackages.put(preId, prePackage);
        }
    }
    
    public List<TourPackage> getAllPackages() {
        return new ArrayList<>(tourPackages.values());
    }
    
    public TourPackage getPackage(String packageId) {
        return tourPackages.get(packageId);
    }
    
    public List<TourPackage> getPackagesByDestination(String destinationName) {
        return tourPackages.values().stream()
                .filter(pkg -> pkg.getDestination().getDestinationName()
                        .toLowerCase().contains(destinationName.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public List<TourPackage> getPackagesByPriceRange(double minPrice, double maxPrice) {
        return tourPackages.values().stream()
                .filter(pkg -> pkg.getFinalPrice() >= minPrice && pkg.getFinalPrice() <= maxPrice)
                .collect(Collectors.toList());
    }
    
    public List<TourPackage> getPackagesByType(String packageType) {
        return tourPackages.values().stream()
                .filter(pkg -> pkg.getPackageType().equalsIgnoreCase(packageType))
                .collect(Collectors.toList());
    }
    
    public void displayAllPackages() {
        System.out.println("\n========================================");
        System.out.println("        ALL TOUR PACKAGES");
        System.out.println("========================================");
        
        for (TourPackage pkg : tourPackages.values()) {
            pkg.displayDetails();
        }
    }
    
    public void searchPackages() {
        System.out.println("\n========================================");
        System.out.println("        SEARCH PACKAGES");
        System.out.println("========================================");
        System.out.println("1. Search by Destination");
        System.out.println("2. Search by Price Range");
        System.out.println("3. Search by Package Type");
        System.out.print("Enter choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                System.out.print("Enter destination: ");
                String dest = scanner.nextLine();
                displayPackages(getPackagesByDestination(dest));
                break;
            case 2:
                System.out.print("Min price: ₹");
                double min = getDoubleInput();
                System.out.print("Max price: ₹");
                double max = getDoubleInput();
                displayPackages(getPackagesByPriceRange(min, max));
                break;
            case 3:
                System.out.print("Package type (Economy/Standard/Premium): ");
                String type = scanner.nextLine();
                displayPackages(getPackagesByType(type));
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private void displayPackages(List<TourPackage> packages) {
        if (packages.isEmpty()) {
            System.out.println("No packages found.");
            return;
        }
        
        System.out.println("\n========================================");
        System.out.println("        SEARCH RESULTS");
        System.out.println("========================================");
        
        for (TourPackage pkg : packages) {
            pkg.displayDetails();
        }
    }
    
    private int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    private double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
