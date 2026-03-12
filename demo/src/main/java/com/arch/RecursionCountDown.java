package com.arch;

public class RecursionCountDown {

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Counting down from " + n + ":");
        countDown(n);
    }

    public static void countDown(int n) {
        if (n <= 0) {
            return;
        } else {
            System.out.println(n);
            countDown(n - 1);
        }
    }
}