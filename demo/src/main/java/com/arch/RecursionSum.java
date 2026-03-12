package com.arch;

import java.util.ArrayList;
import java.util.Arrays;

public class RecursionSum {
    public static void main(String[] args) {
        int total = sum(new ArrayList<Integer>(Arrays.asList(2,4,6)), 0);
        System.out.println("The sum is: " + total);
    }

    public static int sum(ArrayList<Integer> numbers, int index) {
        if (index >= numbers.size()) {
            return 0;
        }
        return numbers.get(index) + sum(numbers, index + 1);
    }
}
