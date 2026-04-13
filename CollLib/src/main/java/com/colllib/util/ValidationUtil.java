package com.colllib.util;

import java.util.regex.Pattern;

/**
 * Validation utility class for input validation throughout the system.
 * Provides consistent validation rules for all forms and data entry.
 */
public class ValidationUtil {

    // ─── Regex Patterns ──────────────────────────────────────
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[0-9]{10,15}$");

    private static final Pattern NAME_PATTERN =
            Pattern.compile("^[a-zA-Z\\s'-]{2,100}$");

    // ISBN-10 or ISBN-13 (with or without hyphens)
    private static final Pattern ISBN_PATTERN =
            Pattern.compile("^(?:ISBN(?:-1[03])?:?\\s*)?(?=[0-9X]{10}$|(?=(?:[0-9]+[-\\s]){3})[-\\s0-9X]{13}$|97[89][0-9]{10}$|(?=(?:[0-9]+[-\\s]){4})[-\\s0-9]{17}$)(?:97[89][-\\s]?)?[0-9]{1,5}[-\\s]?[0-9]+[-\\s]?[0-9]+[-\\s]?[0-9X]$");

    // Simplified ISBN pattern (just digits, 10 or 13 chars)
    private static final Pattern ISBN_SIMPLE_PATTERN =
            Pattern.compile("^[0-9]{10}([0-9]{3})?$");

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&#])[A-Za-z\\d@$!%*?&#]{8,}$");

    // ─── Validation Methods ──────────────────────────────────

    /**
     * Check if a string is null or empty (after trimming).
     */
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Check if a string is not null and not empty (after trimming).
     */
    public static boolean isNotEmpty(String value) {
        return !isEmpty(value);
    }

    /**
     * Validate email format.
     */
    public static boolean isValidEmail(String email) {
        return isNotEmpty(email) && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validate phone number (10-15 digits only).
     */
    public static boolean isValidPhone(String phone) {
        return isNotEmpty(phone) && PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Validate name (letters, spaces, hyphens, apostrophes only; no numbers).
     */
    public static boolean isValidName(String name) {
        return isNotEmpty(name) && NAME_PATTERN.matcher(name.trim()).matches();
    }

    /**
     * Validate ISBN format (10 or 13 digits).
     */
    public static boolean isValidISBN(String isbn) {
        if (isEmpty(isbn)) return false;
        String clean = isbn.replaceAll("[\\s-]", "");
        return ISBN_SIMPLE_PATTERN.matcher(clean).matches();
    }

    /**
     * Validate password strength.
     * Requirements: 8+ chars, 1 uppercase, 1 lowercase, 1 digit, 1 special char.
     */
    public static boolean isValidPassword(String password) {
        return isNotEmpty(password) && PASSWORD_PATTERN.matcher(password).matches();
    }

    /**
     * Validate that a string represents a positive integer.
     */
    public static boolean isPositiveInteger(String value) {
        if (isEmpty(value)) return false;
        try {
            int num = Integer.parseInt(value.trim());
            return num > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validate that a string represents a non-negative integer.
     */
    public static boolean isNonNegativeInteger(String value) {
        if (isEmpty(value)) return false;
        try {
            int num = Integer.parseInt(value.trim());
            return num >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validate string length is within range.
     */
    public static boolean isValidLength(String value, int min, int max) {
        if (value == null) return min == 0;
        int len = value.trim().length();
        return len >= min && len <= max;
    }

    /**
     * Sanitize a string to prevent basic XSS attacks.
     */
    public static String sanitize(String input) {
        if (input == null) return null;
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }

    /**
     * Get a password strength message for the user.
     */
    public static String getPasswordRequirements() {
        return "Password must be at least 8 characters with 1 uppercase, 1 lowercase, 1 digit, and 1 special character (@$!%*?&#).";
    }
}
