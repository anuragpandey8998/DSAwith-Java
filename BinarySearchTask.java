package com.anurag;
import java.util.*;
public class BinarySearchTask {
    public static void main(String[] args) {
        int[] numbers = {2, 4, 7, 10, 14, 18, 21, 25, 30}; // Sorted array

        int target = 10; // Number to find
        int result = binarySearch(numbers, target);

        if (result == -1) {
            System.out.println("Number not found!");
        } else {
            System.out.println("Number found at index: " + result);
        }
    }

    // Complete binary search method
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) { // <-- MISSING CONDITION
            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                return mid; // Found at index mid
            } else if (arr[mid] < target) {
                left = mid + 1; // Search in right half
            } else {
                right = mid - 1; // Search in left half
            }
        }
        return -1; // Not found
    }
}


