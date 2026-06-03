package com.practice.utilities;

import java.util.Arrays;

/**
 * Utility class for common array operations.
 *
 * <p>Provides helper methods for printing and reading arrays.</p>
 */
public final class ArrayUtilities {

    /**
     * Prevent instantiation.
     */
    private ArrayUtilities() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Prints the given integer array.
     *
     * @param array array to print
     */
    public static void print(int[] array) {
        validate(array);
        System.out.println(Arrays.toString(array));
    }

    /**
     * Prints the given integer array with a custom message.
     *
     * @param message description of the array
     * @param array   array to print
     */
    public static void print(String message, int[] array) {
        validate(array);
        System.out.printf("%s : %s%n", message, Arrays.toString(array));
    }

    /**
     * Reads an integer array from the console.
     *
     * @return populated integer array
     */
    public static int[] readIntArray() {

        int size = InputUtilities.readInt("Enter array size: ");

        int[] array = new int[size];

        for (int index = 0; index < size; index++) {
            array[index] =
                    InputUtilities.readInt(
                            String.format("Element[%d]: ", index));
        }

        return array;
    }

    /**
     * Validates array input.
     *
     * @param array array to validate
     */
    private static void validate(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException(
                    "Array cannot be null");
        }
    }
}