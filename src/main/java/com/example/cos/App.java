package com.example.cos;

public final class App {
    private App() {
    }

    public static String greeting(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        return "Hello, " + name.strip() + "!";
    }

    public static void main(String[] args) {
        System.out.println(greeting(args.length == 0 ? "World" : args[0]));
    }
}
