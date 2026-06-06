package com.practice.utilities;

import java.util.Scanner;

/**
 * Utility class for handling console input.
 */
public final class InputUtilities {

    private static final Scanner SCANNER = new Scanner(System.in);
    private InputUtilities() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Reads an integer from the console.
     *
     * @param message prompt message
     * @return entered integer value
     */
    public static int readInt(String message) {
        System.out.print(message);
        return SCANNER.nextInt();
    }

    /**
     * Reads a String from the console.
     *
     * @param message prompt message
     * @return entered String value
     */
    public static String readString(String message) {
        System.out.print(message);
        return SCANNER.next();
    }

    /**
     * Reads a double from the console.
     *
     * @param message prompt message
     * @return entered double value
     */
    public static double readDouble(String message) {
        System.out.print(message);
        return SCANNER.nextDouble();
    }

    /**
     * Reads a complete line from the console.
     *
     * @param message prompt message
     * @return entered line
     */
    public static String readLine(String message) {
        System.out.print(message);
        return SCANNER.nextLine();
    }
}