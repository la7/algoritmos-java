package com.arch;

public class QuickSortLoopSum {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4};
        int total = sum(numbers);
        System.out.println("The sum is: " + total);
    }

    public static int sum(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }
}
