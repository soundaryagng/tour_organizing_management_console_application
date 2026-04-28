
package com.tourmanagement.main;

import com.tourmanagement.models.*;
import com.tourmanagement.services.*;
import com.tourmanagement.utils.InputValidator;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, User> users = new HashMap<>();
    private static TourService tourService = new TourService();
    private static BookingService bookingService = new BookingService();
    private static PaymentService paymentService = new PaymentService();
    private static ReviewService reviewService = new ReviewService();
    private static User currentUser = null;
    private static Guest currentGuest = null;
    private static int guestCounter = 1000;
    
    public static void main(String[] args) {
        loadUsers();
        initializeAdmin();
        
        System.out.println("\n========================================");
        System.out.println("     TOUR MANAGEMENT SYSTEM");
        System.out.println("========================================");
        
        while (true) {
            if (currentUser == null && currentGuest == null) {
                showMainMenu();
            } else if (currentUser != null) {
                showUserDashboard();
            } else if (currentGuest != null) {
                showGuestMenu();
            }
        }
    }
    
    private static void loadUsers() {
        users = FileService.loadUsers();
        if (users == null) {
            users = new HashMap<>();
        }
    }
    
    private static void saveUsers() {
        FileService.saveUsers(users);
    }
    
    private static void initializeAdmin() {
        if (!users.containsKey("ADMIN001")) {
            Admin admin = new Admin("ADMIN001", "System Administrator", 
                                   "admin@tourmanagement.com", "9999999999", 
                                   "admin123", "Super", "IT");
            users.put("ADMIN001", admin);
            saveUsers();
            System.out.println("Default admin created: ADMIN001 / admin123");
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n========================================");
        System.out.println("         MAIN MENU");
        System.out.println("========================================");
        System.out.println("1. Customer Login");
        System.out.println("2. Admin Login");
        System.out.println("3. Continue as Guest");
        System.out.println("4. Register as Customer");
        System.out.println("5. Browse Packages (Guest)");
        System.out.println("6. Search Packages (Guest)");
        System.out.println("7. View Destination Information");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                customerLogin();
                break;
            case 2:
                adminLogin();
                break;
            case 3:
                continueAsGuest();
                break;
            case 4:
                registerCustomer();
                break;
            case 5:
                browseAsGuest();
                break;
            case 6:
                searchAsGuest();
                break;
            case 7:
                viewDestinationInfo();
                break;
            case 8:
                System.out.println("\nThank you for using Tour Management System!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Please enter 1-8.");
        }
    }
    
    private static void continueAsGuest() {
        String guestId = "GUEST" + (++guestCounter);
        String sessionId = "SESS" + System.currentTimeMillis();
        String ipAddress = "127.0.0.1";
        
        currentGuest = new Guest(guestId, "Guest User", "guest@temp.com", "0000000000", 
                                 "guest123", sessionId, ipAddress);
        
        System.out.println("\n Continuing as Guest!");
        System.out.println("Guest ID: " + guestId);
        System.out.println("You can browse packages but cannot book without registration.");
        
        // Automatically show guest menu after creating guest session
        showGuestMenu();
    }
    
    private static void browseAsGuest() {
        if (currentGuest == null) {
            System.out.println("\nPlease continue as guest first!");
            System.out.println("Select option 3 from main menu to continue as guest.");
            return;
        }
        
        System.out.println("\n========================================");
        System.out.println("     BROWSING AS GUEST");
        System.out.println("========================================");
        tourService.displayAllPackages();
        
        currentGuest.addToBrowsingHistory("Viewed all packages");
        
        System.out.println("\nWould you like to register to book packages?");
        System.out.println("1. Yes, register now");
        System.out.println("2. No, continue browsing");
        System.out.println("3. Login to existing account");
        System.out.print("Enter choice: ");
        
        int choice = getIntInput();
        switch (choice) {
            case 1:
                registerCustomer();
                break;
            case 2:
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
                break;
            case 3:
                customerLogin();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void searchAsGuest() {
        if (currentGuest == null) {
            System.out.println("\nPlease continue as guest first!");
            System.out.println("Select option 3 from main menu to continue as guest.");
            return;
        }
        
        System.out.println("\n========================================");
        System.out.println("     SEARCH AS GUEST");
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
                List<TourPackage> results = tourService.getPackagesByDestination(dest);
                displayGuestSearchResults(results);
                break;
            case 2:
                System.out.print("Min price: $");
                double min = getDoubleInput();
                System.out.print("Max price: $");
                double max = getDoubleInput();
                List<TourPackage> priceResults = tourService.getPackagesByPriceRange(min, max);
                displayGuestSearchResults(priceResults);
                break;
            case 3:
                System.out.print("Package type (Economy/Standard/Premium): ");
                String type = scanner.nextLine();
                List<TourPackage> typeResults = tourService.getPackagesByType(type);
                displayGuestSearchResults(typeResults);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void displayGuestSearchResults(List<TourPackage> packages) {
        if (packages.isEmpty()) {
            System.out.println("No packages found.");
        } else {
            System.out.println("\n========================================");
            System.out.println("        SEARCH RESULTS");
            System.out.println("========================================");
            for (TourPackage pkg : packages) {
                pkg.displayDetails();
            }
        }
        
        if (currentGuest != null) {
            currentGuest.addToBrowsingHistory("Searched packages");
        }
        
        System.out.println("\nTo book a package, please register or login.");
        System.out.println("1. Register now");
        System.out.println("2. Login");
        System.out.println("3. Continue browsing");
        System.out.print("Enter choice: ");
        
        int choice = getIntInput();
        switch (choice) {
            case 1:
                registerCustomer();
                break;
            case 2:
                customerLogin();
                break;
            case 3:
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void showGuestMenu() {
        if (currentGuest == null) {
            System.out.println("\nError: Guest session not initialized!");
            return;
        }
        
        while (true) {
            System.out.println("\n========================================");
            System.out.println("        GUEST DASHBOARD");
            System.out.println("========================================");
            System.out.println("Guest ID: " + currentGuest.getUserId());
            System.out.println("Session: " + currentGuest.getSessionId());
            System.out.println("----------------------------------------");
            System.out.println("1. Browse All Packages");
            System.out.println("2. Search Packages");
            System.out.println("3. View Destination Information");
            System.out.println("4. Register as Customer");
            System.out.println("5. Login to Existing Account");
            System.out.println("6. Exit Guest Mode");
            System.out.print("Enter choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    tourService.displayAllPackages();
                    if (currentGuest != null) {
                        currentGuest.addToBrowsingHistory("Browsed packages");
                    }
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                    break;
                case 2:
                    searchAsGuest();
                    break;
                case 3:
                    viewDestinationInfo();
                    break;
                case 4:
                    registerCustomer();
                    if (currentUser != null) {
                        currentGuest = null;
                        return;
                    }
                    break;
                case 5:
                    customerLogin();
                    if (currentUser != null) {
                        currentGuest = null;
                        return;
                    }
                    break;
                case 6:
                    currentGuest = null;
                    System.out.println("Exited guest mode.");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void customerLogin() {
        System.out.println("\n========================================");
        System.out.println("         CUSTOMER LOGIN");
        System.out.println("========================================");
        
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        
        User user = users.get(userId);
        if (user != null && user instanceof Customer && user.getPassword().equals(password)) {
            currentUser = user;
            currentGuest = null;
            System.out.println("\nWelcome back, " + user.getName() + "!");
        } else {
            System.out.println("\nInvalid credentials!");
        }
    }
    
    private static void adminLogin() {
        System.out.println("\n========================================");
        System.out.println("         ADMIN LOGIN");
        System.out.println("========================================");
        
        System.out.print("Enter Admin ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        
        User user = users.get(userId);
        if (user != null && user instanceof Admin && user.getPassword().equals(password)) {
            currentUser = user;
            currentGuest = null;
            System.out.println("\nWelcome Admin, " + user.getName() + "!");
        } else {
            System.out.println("\nInvalid admin credentials!");
        }
    }
    
    private static void registerCustomer() {
        System.out.println("\n========================================");
        System.out.println("     CUSTOMER REGISTRATION");
        System.out.println("========================================");
        
        String name = "";
        while (true) {
            System.out.print("Enter Name: ");
            name = scanner.nextLine();
            if (InputValidator.isValidName(name)) {
                break;
            }
            System.out.println("Invalid name! Use only letters and spaces (2-50 characters).");
        }
        
        String email = "";
        while (true) {
            System.out.print("Enter Email: ");
            email = scanner.nextLine();
            if (InputValidator.isValidEmail(email)) {
                break;
            }
            System.out.println("Invalid email format! Example: name@domain.com");
        }
        
        String phone = "";
        while (true) {
            System.out.print("Enter Phone (10 digits): ");
            phone = scanner.nextLine();
            if (InputValidator.isValidPhone(phone)) {
                break;
            }
            System.out.println("Invalid phone number! Must be 10 digits.");
        }
        
        String password = "";
        while (true) {
            System.out.print("Enter Password (min 6 characters): ");
            password = scanner.nextLine();
            if (InputValidator.isValidPassword(password)) {
                break;
            }
            System.out.println("Password must be at least 6 characters!");
        }
        
        String dob = "";
        while (true) {
            System.out.print("Enter Date of Birth (DD/MM/YYYY): ");
            dob = scanner.nextLine();
            if (InputValidator.isValidDate(dob) && InputValidator.isValidAge(dob)) {
                break;
            }
            System.out.println("Invalid date or age must be at least 18 years!");
        }
        
        String gender = "";
        while (true) {
            System.out.print("Enter Gender (M/F/Other): ");
            gender = scanner.nextLine();
            if (InputValidator.isValidGender(gender)) {
                break;
            }
            System.out.println("Invalid gender! Enter M, F, or Other.");
        }
        
        String userId = "CUST" + (users.size() + 100);
        Customer customer = new Customer(userId, name, email, phone, password);
        customer.setDateOfBirth(dob);
        customer.setGender(gender.toUpperCase());
        
        users.put(userId, customer);
        saveUsers();
        
        System.out.println("\n  Registration Successful!");
        System.out.println("Your User ID: " + userId);
        System.out.println("Please login to continue.");
        
        if (currentGuest != null) {
            System.out.println("\nWould you like to login now? (yes/no): ");
            String loginNow = scanner.nextLine();
            if (loginNow.equalsIgnoreCase("yes")) {
                currentUser = customer;
                currentGuest = null;
                System.out.println("\nWelcome, " + customer.getName() + "!");
            }
        }
    }
    
    private static void viewDestinationInfo() {
        System.out.println("\n========================================");
        System.out.println("   DESTINATION INFORMATION");
        System.out.println("========================================");
        System.out.println("Popular Destinations:");
        System.out.println("1. Manali - Himalayan Paradise");
        System.out.println("2. Goa - Beach Capital");
        System.out.println("3. Jaipur - Pink City");
        System.out.println("4. Agra - City of Taj");
        System.out.print("Enter choice (1-4): ");
        
        int choice = getIntInput();
        
        String destName = "";
        switch (choice) {
            case 1: destName = "Manali"; break;
            case 2: destName = "Goa"; break;
            case 3: destName = "Jaipur"; break;
            case 4: destName = "Agra"; break;
            default: 
                System.out.println("Invalid choice!"); 
                return;
        }
        
        System.out.println("\nDestination: " + destName);
        System.out.println("Best Time: October to March");
        System.out.println("Climate: Pleasant");
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private static void showUserDashboard() {
        if (currentUser instanceof Admin) {
            showAdminMenu();
        } else if (currentUser instanceof Customer) {
            showCustomerMenu();
        }
    }
    
    private static void showAdminMenu() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("        ADMIN DASHBOARD");
            System.out.println("========================================");
            System.out.println("Welcome, " + currentUser.getName());
            System.out.println("----------------------------------------");
            System.out.println("1. View All Packages");
            System.out.println("2. View All Bookings");
            System.out.println("3. View All Customers");
            System.out.println("4. View All Payments");
            System.out.println("5. Generate Reports");
            System.out.println("6. Backup System Data");
            System.out.println("7. View Revenue Report");
            System.out.println("8. Logout");
            System.out.print("Enter choice (1-8): ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    tourService.displayAllPackages();
                    break;
                case 2:
                    bookingService.displayBookings(bookingService.getAllBookings());
                    break;
                case 3:
                    viewAllCustomers();
                    break;
                case 4:
                    viewAllPayments();
                    break;
                case 5:
                    generateReports();
                    break;
                case 6:
                    FileService.backupAllData();
                    break;
                case 7:
                    viewRevenueReport();
                    break;
                case 8:
                    currentUser = null;
                    System.out.println("Logged out!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void showCustomerMenu() {
        Customer customer = (Customer) currentUser;
        
        while (true) {
            System.out.println("\n========================================");
            System.out.println("      CUSTOMER DASHBOARD");
            System.out.println("========================================");
            System.out.println("Welcome, " + customer.getName());
            System.out.println("----------------------------------------");
            System.out.println("1. Browse All Packages");
            System.out.println("2. Search Packages");
            System.out.println("3. Book a Package");
            System.out.println("4. View My Bookings");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Make Payment");
            System.out.println("7. Add Review");
            System.out.println("8. View My Reviews");
            System.out.println("9. View Payment History");
            System.out.println("10. View Membership Card");
            System.out.println("11. Logout");
            System.out.print("Enter choice (1-11): ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    tourService.displayAllPackages();
                    break;
                case 2:
                    tourService.searchPackages();
                    break;
                case 3:
                    bookPackage(customer);
                    break;
                case 4:
                    viewMyBookings(customer);
                    break;
                case 5:
                    cancelBooking(customer);
                    break;
                case 6:
                    makePayment(customer);
                    break;
                case 7:
                    addReview(customer);
                    break;
                case 8:
                    viewMyReviews(customer);
                    break;
                case 9:
                    viewPaymentHistory(customer);
                    break;
                case 10:
                    viewMembershipCard(customer);
                    break;
                case 11:
                    currentUser = null;
                    System.out.println("Logged out!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void viewAllCustomers() {
        System.out.println("\n========================================");
        System.out.println("     REGISTERED CUSTOMERS");
        System.out.println("========================================");
        
        int count = 0;
        for (User user : users.values()) {
            if (user instanceof Customer) {
                count++;
                Customer c = (Customer) user;
                System.out.println("\nID: " + c.getUserId());
                System.out.println("Name: " + c.getName());
                System.out.println("Email: " + c.getEmail());
                System.out.println("Phone: " + c.getPhone());
                System.out.println("Total Spent: ₹" + c.getTotalSpent());
                System.out.println("----------------------------------------");
            }
        }
        
        if (count == 0) {
            System.out.println("No customers registered.");
        }
    }
    
    private static void viewAllPayments() {
        System.out.println("\n========================================");
        System.out.println("        ALL PAYMENTS");
        System.out.println("========================================");
        System.out.println("Total Revenue: ₹" + paymentService.getTotalRevenue());
        System.out.println("\nPayment Method Breakdown:");
        Map<String, Double> breakdown = paymentService.getPaymentMethodBreakdown();
        if (breakdown.isEmpty()) {
            System.out.println("No payments recorded.");
        } else {
            for (Map.Entry<String, Double> entry : breakdown.entrySet()) {
                System.out.printf("  %s: ₹%.2f\n", entry.getKey(), entry.getValue());
            }
        }
    }
    
    private static void generateReports() {
        System.out.println("\n========================================");
        System.out.println("       GENERATE REPORTS");
        System.out.println("========================================");
        System.out.println("1. Generate Booking Report");
        System.out.println("2. Export Customer Data to CSV");
        System.out.print("Enter choice (1-2): ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                bookingService.generateBookingReport();
                break;
            case 2:
                exportCustomersToCSV();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void exportCustomersToCSV() {
        List<String[]> data = new ArrayList<>();
        data.add(new String[]{"User ID", "Name", "Email", "Phone", "Total Spent", "Points"});
        
        for (User user : users.values()) {
            if (user instanceof Customer) {
                Customer c = (Customer) user;
                data.add(new String[]{
                    c.getUserId(),
                    c.getName(),
                    c.getEmail(),
                    c.getPhone(),
                    String.valueOf(c.getTotalSpent()),
                    String.valueOf(c.getLoyaltyPoints())
                });
            }
        }
        
        FileService.exportToCSV(data, "customers_export");
    }
    
    private static void viewRevenueReport() {
        System.out.println("\n========================================");
        System.out.println("        REVENUE REPORT");
        System.out.println("========================================");
        System.out.println("Total Revenue: ₹" + paymentService.getTotalRevenue());
        System.out.println("\nPayment Method Breakdown:");
        Map<String, Double> breakdown = paymentService.getPaymentMethodBreakdown();
        if (breakdown.isEmpty()) {
            System.out.println("No payments recorded.");
        } else {
            for (Map.Entry<String, Double> entry : breakdown.entrySet()) {
                System.out.printf("  %s: ₹%.2f\n", entry.getKey(), entry.getValue());
            }
        }
    }
    
    private static void bookPackage(Customer customer) {
        System.out.println("\n========================================");
        System.out.println("        BOOK A PACKAGE");
        System.out.println("========================================");
        
        tourService.displayAllPackages();
        
        System.out.print("\nEnter Package ID: ");
        String packageId = scanner.nextLine();
        
        TourPackage tourPackage = tourService.getPackage(packageId);
        if (tourPackage == null) {
            System.out.println("Package not found!");
            return;
        }
        
        tourPackage.displayDetails();
        
        int seats = 0;
        while (true) {
            System.out.print("\nEnter number of seats: ");
            seats = getIntInput();
            if (InputValidator.isValidSeats(seats, tourPackage.getAvailableSeats())) {
                break;
            }
            System.out.println("Invalid seats! Available: " + tourPackage.getAvailableSeats());
        }
        
        System.out.print("Any special requests? (Enter to skip): ");
        String specialRequests = scanner.nextLine();
        
        Booking booking = bookingService.createBooking(customer, tourPackage, seats);
        if (booking != null) {
            booking.setSpecialRequests(specialRequests);
            
            System.out.println("\n✓ Booking Created!");
            System.out.println("Booking ID: " + booking.getBookingId());
            System.out.println("Total: ₹" + booking.getTotalAmount());
            if (booking.getDiscountAmount() > 0) {
                System.out.println("Discount: ₹" + booking.getDiscountAmount());
                System.out.println("Final: ₹" + booking.getFinalAmount());
            }
            System.out.println("\nMake payment from main menu.");
        }
    }
    
    private static void viewMyBookings(Customer customer) {
        List<Booking> bookings = bookingService.getCustomerBookings(customer.getUserId());
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found.");
        } else {
            bookingService.displayBookings(bookings);
        }
    }
    
    private static void cancelBooking(Customer customer) {
        viewMyBookings(customer);
        System.out.print("\nEnter Booking ID to cancel: ");
        String bookingId = scanner.nextLine();
        
        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            if (bookingService.cancelBooking(bookingId)) {
                System.out.println("✓ Booking cancelled!");
            } else {
                System.out.println("Cancellation failed.");
            }
        }
    }
    
    private static void makePayment(Customer customer) {
        List<Booking> bookings = bookingService.getCustomerBookings(customer.getUserId());
        List<Booking> unpaid = new ArrayList<>();
        
        for (Booking booking : bookings) {
            if (!booking.getPaymentStatus().equals("Paid") && 
                !booking.getStatus().equals("Cancelled")) {
                unpaid.add(booking);
            }
        }
        
        if (unpaid.isEmpty()) {
            System.out.println("\nNo pending payments.");
            return;
        }
        
        System.out.println("\n========================================");
        System.out.println("        PENDING PAYMENTS");
        System.out.println("========================================");
        
        for (Booking booking : unpaid) {
            System.out.println("\nBooking ID: " + booking.getBookingId());
            System.out.println("Package: " + booking.getTourPackage().getPackageName());
            System.out.println("Amount: ₹" + booking.getFinalAmount());
        }
        
        System.out.print("\nEnter Booking ID: ");
        String bookingId = scanner.nextLine();
        
        Booking booking = bookingService.getBooking(bookingId);
        if (booking == null || !booking.getCustomerId().equals(customer.getUserId())) {
            System.out.println("Booking not found!");
            return;
        }
        
        System.out.println("\nPayment Methods:");
        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. UPI");
        System.out.println("4. Net Banking");
        System.out.print("Choose (1-4): ");
        
        int method = getIntInput();
        
        String paymentMethod = "";
        String details = "";
        
        switch (method) {
            case 1:
                paymentMethod = "Credit Card";
                System.out.print("Card number (last 4): ");
                details = "****-****-****-" + scanner.nextLine();
                break;
            case 2:
                paymentMethod = "Debit Card";
                System.out.print("Card number (last 4): ");
                details = "****-****-****-" + scanner.nextLine();
                break;
            case 3:
                paymentMethod = "UPI";
                System.out.print("UPI ID: ");
                details = scanner.nextLine();
                break;
            case 4:
                paymentMethod = "Net Banking";
                System.out.print("Bank name: ");
                details = scanner.nextLine();
                break;
            default:
                paymentMethod = "Cash";
                details = "Cash";
        }
        
        System.out.println("\nProcessing...");
        Payment payment = paymentService.processPayment(booking, customer, paymentMethod, details);
        payment.displayReceipt();
        System.out.println("✓ Payment successful!");
    }
    
    private static void addReview(Customer customer) {
        List<Booking> bookings = bookingService.getCustomerBookings(customer.getUserId());
        List<Booking> completed = new ArrayList<>();
        
        for (Booking booking : bookings) {
            if (booking.getPaymentStatus().equals("Paid")) {
                completed.add(booking);
            }
        }
        
        if (completed.isEmpty()) {
            System.out.println("\nNo completed bookings to review.");
            return;
        }
        
        System.out.println("\n========================================");
        System.out.println("        ADD A REVIEW");
        System.out.println("========================================");
        System.out.println("\nYour Completed Bookings:");
        
        for (int i = 0; i < completed.size(); i++) {
            Booking b = completed.get(i);
            System.out.println((i+1) + ". " + b.getTourPackage().getPackageName() + 
                             " (ID: " + b.getBookingId() + ")");
        }
        
        System.out.print("\nSelect booking: ");
        int selection = getIntInput();
        
        if (selection < 1 || selection > completed.size()) {
            System.out.println("Invalid selection!");
            return;
        }
        
        Booking selected = completed.get(selection - 1);
        TourPackage pkg = selected.getTourPackage();
        
        int rating = 0;
        while (true) {
            System.out.print("Rating (1-5): ");
            rating = getIntInput();
            if (InputValidator.isValidRating(rating)) {
                break;
            }
            System.out.println("Rating must be between 1 and 5!");
        }
        
        System.out.print("Title: ");
        String title = scanner.nextLine();
        
        System.out.print("Comment: ");
        String comment = scanner.nextLine();
        
        reviewService.addReview(customer, pkg, rating, title, comment);
        System.out.println("✓ Review added! Thank you!");
    }
    
    private static void viewMyReviews(Customer customer) {
        List<Review> reviews = reviewService.getCustomerReviews(customer.getUserId());
        if (reviews.isEmpty()) {
            System.out.println("\nNo reviews found.");
        } else {
            System.out.println("\n========================================");
            System.out.println("        MY REVIEWS");
            System.out.println("========================================");
            for (Review review : reviews) {
                review.display();
            }
        }
    }
    
    private static void viewPaymentHistory(Customer customer) {
        List<Payment> payments = paymentService.getCustomerPayments(customer.getUserId());
        if (payments.isEmpty()) {
            System.out.println("\nNo payment history.");
        } else {
            System.out.println("\n========================================");
            System.out.println("        PAYMENT HISTORY");
            System.out.println("========================================");
            for (Payment payment : payments) {
                payment.displayReceipt();
            }
        }
    }
    
    private static void viewMembershipCard(Customer customer) {
        System.out.println(customer.getMembershipCard().getCardDetails());
        
        double nextAmount = 0;
        String nextTier = "";
        switch (customer.getMembershipCard().getMembershipLevel()) {
            case "Basic":
                nextTier = "Silver";
                nextAmount = 10000 - customer.getTotalSpent();
                break;
            case "Silver":
                nextTier = "Gold";
                nextAmount = 25000 - customer.getTotalSpent();
                break;
            case "Gold":
                nextTier = "Platinum";
                nextAmount = 50000 - customer.getTotalSpent();
                break;
        }
        
        if (nextAmount > 0) {
            System.out.println("\nNext Tier: " + nextTier);
            System.out.println("Need ₹" + nextAmount + " more");
        }
    }
    
    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    private static double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
