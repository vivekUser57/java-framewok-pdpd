package com.practice.runner;

import com.practice.arrays.FindLargest;
import com.practice.arrays.FindSmallest;
import com.practice.utilities.ArrayUtilities;

public class MainRunner {

    public static void main(String[] args) {
        int[] numbers = ArrayUtilities.readIntArray();
        ArrayUtilities.print("Input Array", numbers);
        /*
         * Problem: Find Largest Element
         */

        // int largest = FindLargest.find(numbers);
        // System.out.println("Largest Element : " + largest);

        /*
         * Problem: Find Smallest Element
         */
        int smallest  = FindSmallest.find(numbers);
        System.out.println("Smallest Element : " + smallest);
    }


}