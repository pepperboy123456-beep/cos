package com.example.cos;

import java.util.Arrays;

public class ArraysExample {
    public static void main(String[] args) {
        int[] numbers = {8, 3, 5, 1};
        Arrays.sort(numbers);

        System.out.println("Sorted: " + Arrays.toString(numbers));

        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        System.out.println("Total: " + total);
    }
}
