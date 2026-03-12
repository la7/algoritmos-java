package com.arch;

public class HashTablePriceOfGroceries {
    public static void main(String[] args) {
        java.util.Map<String, Double> book = new java.util.HashMap<>();
        book.put("milk", 1.99);
        book.put("bread", 2.49);
        book.put("eggs", 3.49);
        
        System.out.println(book.get("milk"));
    }
}
