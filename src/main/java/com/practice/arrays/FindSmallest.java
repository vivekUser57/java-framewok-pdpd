package com.practice.arrays;

/**
 * Finds the smallest element in an array.
 */
public final class FindSmallest {

    private FindSmallest() {
        throw new IllegalStateException("Utility class");
    }

    public static int find(int[] array) {
        int smallest = array[0];
        for (int number : array) {
            if (number < smallest) {
                smallest = number;
            }
        }

        return smallest;
    }
}