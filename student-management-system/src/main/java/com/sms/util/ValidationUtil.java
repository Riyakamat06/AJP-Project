package com.sms.util;

import com.sms.model.Student;

/** Server-side input validation. Each method returns an error message, or null if everything is valid. */
public class ValidationUtil {

    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    /** checkCredentials = true when username/password must also be validated (registration, admin add). */
    public static String validateStudent(Student s, boolean checkCredentials) {
        if (isBlank(s.getName()) || !s.getName().matches("[A-Za-z ]{2,100}")) {
            return "Name must contain only letters and spaces (at least 2 characters).";
        }
        if (s.getAge() < 15 || s.getAge() > 100) {
            return "Age must be a number between 15 and 100.";
        }
        String g = s.getGender();
        if (!"Male".equals(g) && !"Female".equals(g) && !"Other".equals(g)) {
            return "Please select a gender.";
        }
        if (isBlank(s.getEmail()) || !s.getEmail().matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            return "Please enter a valid email address.";
        }
        if (isBlank(s.getMobile()) || !s.getMobile().matches("[0-9]{10}")) {
            return "Mobile number must be exactly 10 digits.";
        }
        if (isBlank(s.getCourse())) {
            return "Course is required.";
        }
        if (isBlank(s.getAddress())) {
            return "Address is required.";
        }
        if (checkCredentials) {
            if (isBlank(s.getUsername()) || !s.getUsername().matches("[A-Za-z0-9_]{4,20}")) {
                return "Username must be 4-20 characters (letters, digits, underscore).";
            }
            if (isBlank(s.getPassword()) || s.getPassword().length() < 6) {
                return "Password must be at least 6 characters.";
            }
        }
        return null;
    }

    /** Used when a student updates only mobile and address. */
    public static String validateContact(String mobile, String address) {
        if (isBlank(mobile) || !mobile.matches("[0-9]{10}")) {
            return "Mobile number must be exactly 10 digits.";
        }
        if (isBlank(address)) {
            return "Address is required.";
        }
        return null;
    }
}
