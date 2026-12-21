
package com.example.cos;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GcdLcm {

    public static void main(String[] args) {
        int firstNumber = 54;
        int secondNumber = 63;

        Map<Integer, Integer> factorsA = getPrimeFactors(firstNumber);
        Map<Integer, Integer> factorsB = getPrimeFactors(secondNumber);

        long gcd = getGcd(factorsA, factorsB);
        long lcm = getLcm(factorsA, factorsB);

        System.out.println("Factors of " + firstNumber + ": " + factorsA);
        System.out.println("Factors of " + secondNumber + ": " + factorsB);
        System.out.println("GCD: " + gcd);
        System.out.println("LCM: " + lcm);
    }

    static Map<Integer, Integer> getPrimeFactors(int number) {
        Map<Integer, Integer> primeFactors = new HashMap<>();

        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            while (number % divisor == 0) {
                primeFactors.put(
                    divisor,
                    primeFactors.getOrDefault(divisor, 0) + 1
                );
                number /= divisor;
            }
        }

        if (number > 1) {
            primeFactors.put(number, primeFactors.getOrDefault(number, 0) + 1);
        }

        return primeFactors;
    }

    static long getGcd(Map<Integer, Integer> factorsA,
                       Map<Integer, Integer> factorsB) {
        long gcd = 1;

        for (int prime : factorsA.keySet()) {
            int exponent = Math.min(
                factorsA.get(prime),
                factorsB.getOrDefault(prime, 0)
            );

            for (int count = 0; count < exponent; count++) {
                gcd *= prime;
            }
        }

        return gcd;
    }

    static long getLcm(Map<Integer, Integer> factorsA,
                       Map<Integer, Integer> factorsB) {
        long lcm = 1;

        Set<Integer> allPrimes = new HashSet<>(factorsA.keySet());
        allPrimes.addAll(factorsB.keySet());

        for (int prime : allPrimes) {
            int exponent = Math.max(
                factorsA.getOrDefault(prime, 0),
                factorsB.getOrDefault(prime, 0)
            );

            for (int count = 0; count < exponent; count++) {
                lcm *= prime;
            }
        }

        return lcm;
    }
}
