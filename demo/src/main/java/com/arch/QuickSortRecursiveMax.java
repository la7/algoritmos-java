package com.arch;

public class QuickSortRecursiveMax {
    public static void main(String[] args) {
        int[] numbers = {3, 1, 4, 1, 5, 9};
        int max = max(numbers);
        System.out.println("The maximum number is: " + max);
    }

    public static int max(int[] numbers) {
        if (numbers.length == 2) {
            return numbers[0] > numbers[1] ? numbers[0] : numbers[1]; // Base case: compare the two elements
        } else {
            int subMax = max(java.util.Arrays.copyOfRange(numbers, 1, numbers.length));
            return numbers[0] > subMax ? numbers[0] : subMax; // Recursive case: compare the first element with the maximum of the rest of the array
        }
    }
}
