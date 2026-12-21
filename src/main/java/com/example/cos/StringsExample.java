package com.example.cos;

public class StringsExample {
    public static void main(String[] args) {
        String message = "Hello, Java!";

        System.out.println("Original: " + message);
        System.out.println("Length: " + message.length());
        System.out.println("Reversed: " + new StringBuilder(message).reverse());
    }
}
