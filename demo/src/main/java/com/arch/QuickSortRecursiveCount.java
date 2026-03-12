package com.arch;

public class QuickSortRecursiveCount {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int count = count(numbers);
        System.out.println("The count is: " + count);
    }

    public static int count(int[] numbers) {
        if (numbers.length == 0) {
            return 0; // Base case: if we've gone through all elements
        } else {
            return 1 + count(java.util.Arrays.copyOfRange(numbers, 1, numbers.length)); // Recursive case: add 1 to the count of the rest of the array
        }
    }
}