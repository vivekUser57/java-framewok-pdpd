package com.practice.arrays;

/**
 * Finds the largest element in an array.
 */
public final class FindLargest {

    private FindLargest() {
        throw new IllegalStateException("Utility class");
    }

    public static int find(int[] array) {

        int largest = array[0];

        for (int number : array) {
            if (number > largest) {
                largest = number;
            }
        }

        return largest;
    }
}