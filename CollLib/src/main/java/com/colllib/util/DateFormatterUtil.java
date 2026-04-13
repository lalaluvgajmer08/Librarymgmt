package com.colllib.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * Date formatting and utility methods used throughout the application.
 */
public class DateFormatterUtil {

    private static final String DATE_FORMAT = "yyyy-MM-dd";
    private static final String DATE_DISPLAY_FORMAT = "MMM dd, yyyy";
    private static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final String DATETIME_DISPLAY_FORMAT = "MMM dd, yyyy hh:mm a";

    /**
     * Format a Date to standard display format (e.g., "Mar 28, 2026").
     */
    public static String formatDate(Date date) {
        if (date == null) return "N/A";
        return new SimpleDateFormat(DATE_DISPLAY_FORMAT).format(date);
    }

    /**
     * Format a Date to ISO format (e.g., "2026-03-28").
     */
    public static String formatDateISO(Date date) {
        if (date == null) return "";
        return new SimpleDateFormat(DATE_FORMAT).format(date);
    }

    /**
     * Format a Date with time to display format.
     */
    public static String formatDateTime(Date date) {
        if (date == null) return "N/A";
        return new SimpleDateFormat(DATETIME_DISPLAY_FORMAT).format(date);
    }

    /**
     * Parse a date string in ISO format (yyyy-MM-dd).
     *
     * @param dateStr Date string to parse
     * @return Parsed Date object, or null if parsing fails
     */
    public static Date parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) return null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);
            sdf.setLenient(false);
            return sdf.parse(dateStr.trim());
        } catch (ParseException e) {
            System.err.println("[DateFormatterUtil] Failed to parse date: " + dateStr);
            return null;
        }
    }

    /**
     * Calculate the number of days between two dates.
     *
     * @param start Start date
     * @param end   End date
     * @return Number of days (can be negative if end is before start)
     */
    public static long daysBetween(Date start, Date end) {
        if (start == null || end == null) return 0;
        long diffMillis = end.getTime() - start.getTime();
        return TimeUnit.DAYS.convert(diffMillis, TimeUnit.MILLISECONDS);
    }

    /**
     * Check if a date is in the past (overdue).
     */
    public static boolean isOverdue(Date dueDate) {
        if (dueDate == null) return false;
        return new Date().after(dueDate);
    }

    /**
     * Get the number of overdue days from today.
     *
     * @param dueDate The due date
     * @return Number of overdue days (0 if not overdue)
     */
    public static long getOverdueDays(Date dueDate) {
        if (dueDate == null || !isOverdue(dueDate)) return 0;
        return daysBetween(dueDate, new Date());
    }

    /**
     * Add days to a date.
     *
     * @param date Date to add to
     * @param days Number of days to add
     * @return New date with added days
     */
    public static Date addDays(Date date, int days) {
        if (date == null) return null;
        long millis = date.getTime() + (days * 24L * 60 * 60 * 1000);
        return new Date(millis);
    }

    /**
     * Get a human-readable "time ago" string.
     */
    public static String timeAgo(Date date) {
        if (date == null) return "Unknown";
        long days = daysBetween(date, new Date());
        if (days == 0) return "Today";
        if (days == 1) return "Yesterday";
        if (days < 7) return days + " days ago";
        if (days < 30) return (days / 7) + " weeks ago";
        if (days < 365) return (days / 30) + " months ago";
        return (days / 365) + " years ago";
    }
}
