package com.practice.arrays;

/**
 * Reverses an integer array using the two-pointer approach.
 */

public class ReverseArray {

    public static int[] reverse(int[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }

        return array;
    }
}