package com.tourmanagement.services;

import com.tourmanagement.models.*;
import java.io.*;
import java.util.*;

public class FileService {
    private static final String DATA_DIR = "data/";
    
    static {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    // ==================== USER METHODS ====================
    
    public static void saveUsers(Map<String, User> users) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "users.txt"))) {
            writer.println("=== USER DATA ===");
            writer.println("Format: UserType|UserId|Name|Email|Phone|Password|RegistrationDate|AdditionalInfo");
            writer.println("===========================================");
            
            for (User user : users.values()) {
                if (user instanceof Admin) {
                    Admin admin = (Admin) user;
                    writer.printf("Admin|%s|%s|%s|%s|%s|%s|%s|%s\n",
                        admin.getUserId(), admin.getName(), admin.getEmail(),
                        admin.getPhone(), admin.getPassword(), admin.getRegistrationDate(),
                        admin.getAdminLevel(), admin.getDepartment());
                } else if (user instanceof Customer) {
                    Customer customer = (Customer) user;
                    writer.printf("Customer|%s|%s|%s|%s|%s|%s|%.2f|%d|%s|%s|%s\n",
                        customer.getUserId(), customer.getName(), customer.getEmail(),
                        customer.getPhone(), customer.getPassword(), customer.getRegistrationDate(),
                        customer.getTotalSpent(), customer.getLoyaltyPoints(),
                        customer.getDateOfBirth(), customer.getGender(),
                        customer.getMembershipCard().getMembershipLevel());
                }
            }
            System.out.println(" Users saved to users.txt");
        } catch (IOException e) {
            System.err.println(" Error saving users: " + e.getMessage());
        }
    }
    
    public static Map<String, User> loadUsers() {
        Map<String, User> users = new HashMap<>();
        File file = new File(DATA_DIR + "users.txt");
        
        if (!file.exists()) {
            return users;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Admin|")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 9) {
                        Admin admin = new Admin(parts[1], parts[2], parts[3], 
                                               parts[4], parts[5], parts[7], parts[8]);
                        users.put(parts[1], admin);
                    }
                } else if (line.startsWith("Customer|")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 12) {
                        Customer customer = new Customer(parts[1], parts[2], parts[3], 
                                                         parts[4], parts[5]);
                        customer.addToTotalSpent(Double.parseDouble(parts[7]));
                        customer.setLoyaltyPoints(Integer.parseInt(parts[8]));
                        customer.setDateOfBirth(parts[9]);
                        customer.setGender(parts[10]);
                        users.put(parts[1], customer);
                    }
                }
            }
            System.out.println(" Users loaded from users.txt");
        } catch (IOException e) {
            System.err.println(" Error loading users: " + e.getMessage());
        }
        return users;
    }
    
    // ==================== TOUR METHODS ====================
    
    public static void saveTours(Map<String, TourPackage> tours) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "tours.txt"))) {
            writer.println("=== TOUR PACKAGES ===");
            writer.println("Format: PackageId|PackageName|Destination|Type|Duration|Price|Seats|Description");
            writer.println("===========================================");
            
            for (TourPackage tour : tours.values()) {
                writer.printf("%s|%s|%s|%s|%d|%.2f|%d|%s\n",
                    tour.getPackageId(), tour.getPackageName(),
                    tour.getDestination().getDestinationName(),
                    tour.getPackageType(), tour.getDurationDays(),
                    tour.getFinalPrice(), tour.getAvailableSeats(),
                    tour.getDescription());
            }
            System.out.println(" Tours saved to tours.txt");
        } catch (IOException e) {
            System.err.println(" Error saving tours: " + e.getMessage());
        }
    }
    
    public static Map<String, TourPackage> loadTours(Map<String, Destination> destinations) {
        Map<String, TourPackage> tours = new HashMap<>();
        File file = new File(DATA_DIR + "tours.txt");
        
        if (!file.exists()) {
            return tours;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("|") && !line.startsWith("===") && !line.startsWith("Format")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 8) {
                        Destination dest = destinations.values().stream()
                            .filter(d -> d.getDestinationName().equals(parts[2]))
                            .findFirst()
                            .orElse(null);
                        
                        if (dest != null) {
                            TourPackage tour = new TourPackage(parts[0], parts[1], dest, 
                                                              parts[3], Integer.parseInt(parts[4]),
                                                              Double.parseDouble(parts[5]), 
                                                              Integer.parseInt(parts[6]), parts[7]);
                            tours.put(parts[0], tour);
                        }
                    }
                }
            }
            System.out.println(" Tours loaded from tours.txt");
        } catch (IOException e) {
            System.err.println(" Error loading tours: " + e.getMessage());
        }
        return tours;
    }
    
    // ==================== DESTINATION METHODS ====================
    
    public static void saveDestinations(Map<String, Destination> destinations) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "destinations.txt"))) {
            writer.println("=== DESTINATIONS ===");
            writer.println("Format: DestId|Name|Location|State|Country|BestSeason|Climate|Rating|Reviews");
            writer.println("===========================================");
            
            for (Destination dest : destinations.values()) {
                writer.printf("%s|%s|%s|%s|%s|%s|%s|%.1f|%d\n",
                    dest.getDestinationId(), dest.getDestinationName(),
                    dest.getLocation(), dest.getState(), dest.getCountry(),
                    dest.getBestSeason(), dest.getClimate(),
                    dest.getRating(), dest.getTotalReviews());
            }
            System.out.println("Destinations saved to destinations.txt");
        } catch (IOException e) {
            System.err.println(" Error saving destinations: " + e.getMessage());
        }
    }
    
    public static Map<String, Destination> loadDestinations() {
        Map<String, Destination> destinations = new HashMap<>();
        File file = new File(DATA_DIR + "destinations.txt");
        
        if (!file.exists()) {
            return destinations;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("|") && !line.startsWith("===") && !line.startsWith("Format")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 9) {
                        Destination dest = new Destination(parts[0], parts[1], parts[2], 
                                                          parts[3], parts[4], parts[5], parts[6]);
                        destinations.put(parts[0], dest);
                    }
                }
            }
            System.out.println(" Destinations loaded from destinations.txt");
        } catch (IOException e) {
            System.err.println(" Error loading destinations: " + e.getMessage());
        }
        return destinations;
    }
    
    // ==================== BOOKING METHODS ====================
    
    public static void saveBookings(Map<String, Booking> bookings) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "bookings.txt"))) {
            writer.println("=== BOOKINGS ===");
            writer.println("Format: BookingId|CustomerId|PackageId|Seats|TotalAmount|FinalAmount|Status|PaymentStatus|Date|SpecialRequests");
            writer.println("===========================================");
            
            for (Booking booking : bookings.values()) {
                writer.printf("%s|%s|%s|%d|%.2f|%.2f|%s|%s|%s|%s\n",
                    booking.getBookingId(), booking.getCustomerId(),
                    booking.getTourPackage().getPackageId(),
                    booking.getNumberOfSeats(), booking.getTotalAmount(),
                    booking.getFinalAmount(), booking.getStatus(),
                    booking.getPaymentStatus(), booking.getBookingDate(),
                    booking.getSpecialRequests());
            }
            System.out.println(" Bookings saved to bookings.txt");
        } catch (IOException e) {
            System.err.println(" Error saving bookings: " + e.getMessage());
        }
    }
    
    public static Map<String, Booking> loadBookings(Map<String, TourPackage> tours) {
        Map<String, Booking> bookings = new HashMap<>();
        File file = new File(DATA_DIR + "bookings.txt");
        
        if (!file.exists()) {
            return bookings;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("|") && !line.startsWith("===") && !line.startsWith("Format")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 10) {
                        TourPackage tour = tours.get(parts[2]);
                        if (tour != null) {
                            Booking booking = new Booking(parts[0], parts[1], tour, 
                                                         Integer.parseInt(parts[3]), new Date());
                            bookings.put(parts[0], booking);
                        }
                    }
                }
            }
            System.out.println(" Bookings loaded from bookings.txt");
        } catch (IOException e) {
            System.err.println(" Error loading bookings: " + e.getMessage());
        }
        return bookings;
    }
    
    // ==================== PAYMENT METHODS ====================
    
    public static void savePayments(Map<String, Payment> payments) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "payments.txt"))) {
            writer.println("=== PAYMENTS ===");
            writer.println("Format: PaymentId|BookingId|CustomerId|Amount|Method|Status|Date|TransactionId");
            writer.println("===========================================");
            
            for (Payment payment : payments.values()) {
                writer.printf("%s|%s|%s|%.2f|%s|%s|%s|%s\n",
                    payment.getPaymentId(), payment.getBookingId(),
                    payment.getCustomerId(), payment.getAmount(),
                    payment.getPaymentMethod(), payment.getStatus(),
                    payment.getPaymentDate(), payment.getTransactionId());
            }
            System.out.println(" Payments saved to payments.txt");
        } catch (IOException e) {
            System.err.println(" Error saving payments: " + e.getMessage());
        }
    }
    
    public static Map<String, Payment> loadPayments() {
        Map<String, Payment> payments = new HashMap<>();
        File file = new File(DATA_DIR + "payments.txt");
        
        if (!file.exists()) {
            return payments;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("|") && !line.startsWith("===") && !line.startsWith("Format")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 8) {
                        Payment payment = new Payment(parts[0], parts[1], parts[2],
                                                     Double.parseDouble(parts[3]), new Date(), parts[4]);
                        payments.put(parts[0], payment);
                    }
                }
            }
            System.out.println(" Payments loaded from payments.txt");
        } catch (IOException e) {
            System.err.println(" Error loading payments: " + e.getMessage());
        }
        return payments;
    }
    
    // ==================== REVIEW METHODS ====================
    
    public static void saveReviews(Map<String, Review> reviews) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "reviews.txt"))) {
            writer.println("=== REVIEWS ===");
            writer.println("Format: ReviewId|PackageId|CustomerId|Rating|Title|Comment|Date");
            writer.println("===========================================");
            
            for (Review review : reviews.values()) {
                writer.printf("%s|%s|%s|%d|%s|%s|%s\n",
                    review.getReviewId(), review.getPackageId(),
                    review.getCustomerId(), review.getRating(),
                    review.getTitle(), review.getComment(),
                    review.getReviewDate());
            }
            System.out.println(" Reviews saved to reviews.txt");
        } catch (IOException e) {
            System.err.println(" Error saving reviews: " + e.getMessage());
        }
    }
    
    public static Map<String, Review> loadReviews() {
        Map<String, Review> reviews = new HashMap<>();
        File file = new File(DATA_DIR + "reviews.txt");
        
        if (!file.exists()) {
            return reviews;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("|") && !line.startsWith("===") && !line.startsWith("Format")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 7) {
                        Review review = new Review(parts[0], parts[1], parts[2],
                                                  Integer.parseInt(parts[3]), parts[5], new Date());
                        review.setTitle(parts[4]);
                        reviews.put(parts[0], review);
                    }
                }
            }
            System.out.println(" Reviews loaded from reviews.txt");
        } catch (IOException e) {
            System.err.println(" Error loading reviews: " + e.getMessage());
        }
        return reviews;
    }
    
    // ==================== REPORT METHODS ====================
    
    public static void generateBookingReport(List<Booking> bookings, String reportName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + reportName + ".txt"))) {
            writer.println("========================================");
            writer.println("           BOOKING REPORT");
            writer.println("========================================");
            writer.println("Generated on: " + new Date());
            writer.println("========================================");
            
            for (Booking booking : bookings) {
                writer.println("\nBooking ID: " + booking.getBookingId());
                writer.println("Customer ID: " + booking.getCustomerId());
                writer.println("Package: " + booking.getTourPackage().getPackageName());
                writer.println("Seats: " + booking.getNumberOfSeats());
                writer.println("Amount: ₹" + booking.getFinalAmount());
                writer.println("Status: " + booking.getStatus());
                writer.println("----------------------------------------");
            }
            
            writer.println("\nTotal Bookings: " + bookings.size());
            writer.println("========================================");
            System.out.println("✓ Report generated: " + reportName + ".txt");
        } catch (IOException e) {
            System.err.println("Error generating report: " + e.getMessage());
        }
    }
    
    public static void exportToCSV(List<String[]> data, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + filename + ".csv"))) {
            for (String[] row : data) {
                writer.println(String.join(",", row));
            }
            System.out.println("✓ Data exported to " + filename + ".csv");
        } catch (IOException e) {
            System.err.println("Error exporting data: " + e.getMessage());
        }
    }
    
    public static void saveReceipt(String receiptContent, String receiptId) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "receipt_" + receiptId + ".txt"))) {
            writer.println(receiptContent);
            System.out.println("✓ Receipt saved: receipt_" + receiptId + ".txt");
        } catch (IOException e) {
            System.err.println("Error saving receipt: " + e.getMessage());
        }
    }
    
    public static void backupAllData() {
        String backupDir = DATA_DIR + "backup_" + System.currentTimeMillis() + "/";
        File dir = new File(backupDir);
        dir.mkdirs();
        
        File dataDir = new File(DATA_DIR);
        File[] files = dataDir.listFiles((d, name) -> name.endsWith(".txt") || name.endsWith(".csv"));
        
        if (files != null) {
            for (File file : files) {
                try {
                    copyFile(file, new File(backupDir + file.getName()));
                } catch (IOException e) {
                    System.err.println("Error backing up " + file.getName());
                }
            }
            System.out.println("✓ Backup completed: " + backupDir);
        }
    }
    
    private static void copyFile(File source, File dest) throws IOException {
        try (InputStream is = new FileInputStream(source);
             OutputStream os = new FileOutputStream(dest)) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
        }
    }
}
