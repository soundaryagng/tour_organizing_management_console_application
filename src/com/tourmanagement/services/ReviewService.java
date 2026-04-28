package com.tourmanagement.services;

import com.tourmanagement.models.*;
import java.util.*;
import java.util.stream.Collectors;

public class ReviewService {
    private Map<String, Review> reviews;
    private int reviewCounter;
    
    public ReviewService() {
        this.reviews = new HashMap<>();
        loadData();
        if (reviews.isEmpty()) {
            this.reviewCounter = 2000;
        }
    }
    
    private void loadData() {
        reviews = FileService.loadReviews();
        if (reviews == null) {
            reviews = new HashMap<>();
        }
        int maxId = 2000;
        for (String id : reviews.keySet()) {
            try {
                int num = Integer.parseInt(id.substring(1));
                if (num > maxId) maxId = num;
            } catch (NumberFormatException e) {}
        }
        reviewCounter = maxId;
    }
    
    private void saveData() {
        FileService.saveReviews(reviews);
    }
    
    public Review addReview(Customer customer, TourPackage tourPackage, int rating, 
                           String title, String comment) {
        String reviewId = "R" + (++reviewCounter);
        Review review = new Review(reviewId, tourPackage.getPackageId(), 
                                   customer.getUserId(), rating, comment, new Date());
        review.setTitle(title);
        review.setVerifiedPurchase(true);
        
        reviews.put(reviewId, review);
        customer.addReviewId(reviewId);
        
        // Update destination rating
        Destination dest = tourPackage.getDestination();
        double currentRating = dest.getRating();
        int totalReviews = dest.getTotalReviews();
        double newRating = (currentRating * totalReviews + rating) / (totalReviews + 1);
        dest.setRating(newRating);
        
        saveData();
        return review;
    }
    
    public List<Review> getPackageReviews(String packageId) {
        return reviews.values().stream()
                .filter(r -> r.getPackageId().equals(packageId))
                .collect(Collectors.toList());
    }
    
    public List<Review> getCustomerReviews(String customerId) {
        return reviews.values().stream()
                .filter(r -> r.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }
    
    public double getAverageRating(String packageId) {
        List<Review> packageReviews = getPackageReviews(packageId);
        if (packageReviews.isEmpty()) {
            return 0;
        }
        
        double total = 0;
        for (Review review : packageReviews) {
            total += review.getRating();
        }
        return total / packageReviews.size();
    }
    
    public void displayReviews(String packageId) {
        List<Review> packageReviews = getPackageReviews(packageId);
        if (packageReviews.isEmpty()) {
            System.out.println("No reviews for this package yet.");
            return;
        }
        
        System.out.println("\n========================================");
        System.out.println("        CUSTOMER REVIEWS");
        System.out.println("========================================");
        
        for (Review review : packageReviews) {
            review.display();
        }
        System.out.println("\nAverage Rating: " + getAverageRating(packageId) + "/5");
    }
}
