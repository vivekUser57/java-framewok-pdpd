package com.practice.arrays;

public class ReverseString {
public static String reverse(String ss) {
    char[] chars= ss.toCharArray();

    int left =0;
    int right = chars.length-1;

    while(left<right) {
        char temp = chars[left];
        chars[left] = chars[right];
        chars[right] = temp;

        left++;
        right--;
    }
    return String.valueOf(chars);
}
}
