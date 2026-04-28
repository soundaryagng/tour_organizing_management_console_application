package com.tourmanagement.utils;

import java.util.regex.Pattern;
import java.util.Date;
import java.text.SimpleDateFormat;

public class InputValidator {
    
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) return false;
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return Pattern.matches(emailRegex, email);
    }
    
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) return false;
        String phoneRegex = "^[0-9]{10}$";
        return Pattern.matches(phoneRegex, phone);
    }
    
    public static boolean isValidPassword(String password) {
        if (password == null || password.trim().isEmpty()) return false;
        return password.length() >= 6;
    }
    
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) return false;
        String nameRegex = "^[A-Za-z\\s]{2,50}$";
        return Pattern.matches(nameRegex, name.trim());
    }
    
    public static boolean isValidRating(int rating) {
        return rating >= 1 && rating <= 5;
    }
    
    public static boolean isValidSeats(int seats, int availableSeats) {
        return seats > 0 && seats <= availableSeats;
    }
    
    public static boolean isValidPrice(double price) {
        return price > 0;
    }
    
    public static boolean isValidDate(String date) {
        if (date == null || date.trim().isEmpty()) return false;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try {
            sdf.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public static boolean isValidAge(String dateOfBirth) {
        if (!isValidDate(dateOfBirth)) return false;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date birthDate = sdf.parse(dateOfBirth);
            Date currentDate = new Date();
            long ageInMillis = currentDate.getTime() - birthDate.getTime();
            long ageInYears = ageInMillis / (1000L * 60 * 60 * 24 * 365);
            return ageInYears >= 18;
        } catch (Exception e) {
            return false;
        }
    }
    
    public static boolean isValidGender(String gender) {
        if (gender == null || gender.trim().isEmpty()) return false;
        String genderUpper = gender.toUpperCase();
        return genderUpper.equals("M") || genderUpper.equals("F") || genderUpper.equals("OTHER");
    }
    
    public static boolean isInRange(int value, int min, int max) {
        return value >= min && value <= max;
    }
    
    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }
}
