package com.practice.runner;

import com.practice.arrays.ReverseArray;
import com.practice.arrays.ReverseString;
import com.practice.utilities.ArrayUtilities;
import com.practice.utilities.InputUtilities;
import com.practice.utilities.StringUtilities;

public class MainRunner {

    public static void main(String[] args) {
//        int[] numbers = ArrayUtilities.readIntArray();
//        ArrayUtilities.print("Input Array", numbers);
        /*
         * Problem: Find Largest Element
         */

//         int largest = FindLargest.find(numbers);
//         System.out.println("Largest Element : " + largest);

        /*
         * Problem: Find Smallest Element
         */
//        int smallest  = FindSmallest.find(numbers);
//        System.out.println("Smallest Element : " + smallest);

        /*
         * Problem: Reverse array using two pointer
         */

        /*
         * Problem: Reverse array using two pointer
         */
//        int[] reversedArray = ReverseArray.reverse(numbers);
//        ArrayUtilities.print("Reversed Array", reversedArray);

        String input = InputUtilities.readString("Enter String: ");
        String reversedString = ReverseString.reverse(input);
        StringUtilities.print("Original String", input);
        StringUtilities.print("Reversed String", reversedString);

        
    }


}