package com.practice.runner;

import com.practice.arrays.FindLargest;
import com.practice.utilities.ArrayUtilities;

public class MainRunner {

    public static void main(String[] args) {
        int[] numbers = ArrayUtilities.readIntArray();
        ArrayUtilities.print("Input Array", numbers);
        int largest = FindLargest.find(numbers);
        System.out.println("Largest Element : " + largest);
    }
}