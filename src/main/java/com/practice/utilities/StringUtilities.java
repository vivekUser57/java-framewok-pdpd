package com.practice.utilities;

/**
 * Utility class for common String operations.
 *
 * <p>Provides reusable helper methods used across
 * string practice problems and examples.</p>
 */
public final class StringUtilities {

    /**
     * Prevent instantiation.
     */
    private StringUtilities() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Prints a string with a custom message.
     *
     * @param message description of the string
     * @param value string value to print
     */
    public static void print(String message, String value) {
        System.out.printf("%s : %s%n", message, value);
    }

    /**
     * Checks whether a string is null or empty.
     *
     * @param value input string
     * @return true if null or empty, otherwise false
     */
    public static boolean isNullOrEmpty(String value) {
        return value == null || value.isEmpty();
    }

    /**
     * Checks whether a string contains only whitespace.
     *
     * @param value input string
     * @return true if blank, otherwise false
     */
    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Returns the length of the string.
     *
     * @param value input string
     * @return string length
     */
    public static int length(String value) {
        return value.length();
    }

    /**
     * Converts a string to uppercase.
     *
     * @param value input string
     * @return uppercase string
     */
    public static String toUpperCase(String value) {
        return value.toUpperCase();
    }

    /**
     * Converts a string to lowercase.
     *
     * @param value input string
     * @return lowercase string
     */
    public static String toLowerCase(String value) {
        return value.toLowerCase();
    }

    /**
     * Removes leading and trailing spaces.
     *
     * @param value input string
     * @return trimmed string
     */
    public static String trim(String value) {
        return value.trim();
    }
}