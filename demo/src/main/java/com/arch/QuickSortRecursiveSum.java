package com.arch;

public class QuickSortRecursiveSum {

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4};
        int total = sum(numbers);
        System.out.println("The sum is: " + total);
    }

    public static int sum(int[] numbers) {
        if (numbers.length == 0) {
            return 0; // Base case: if we've gone through all elements
        } else {
            return numbers[0] + sum(java.util.Arrays.copyOfRange(numbers, 1, numbers.length)); // Recursive case: add the first element to the sum of the rest of the array
        }
       
    }
}