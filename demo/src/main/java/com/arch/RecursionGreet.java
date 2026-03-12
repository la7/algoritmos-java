package com.arch;

public class RecursionGreet {
    private static void greet2(String name){
        System.out.println("how are you, "+name+ "?");
    }
    public static void main(String[] args) {
        greet("adit");
    }

    private static void greet(String name) {
        System.out.println("Hello "+name+"!");
        greet2(name);
        System.out.println("getting ready to say bye...");
        bye();
    }

    private static void bye() {
        System.out.println("Ok Bye!");
    }
}