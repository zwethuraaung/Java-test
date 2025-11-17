package com.example.calc;

// Intentionally simple & slightly messy for refactor tests
public class SimpleCalculator {

    public int add(int a, int b) {
        return a + b;
    }

    // Code smell: average implemented with integer division and duplication
    public double average(int a, int b) {
        int sum = a + b;
            return sum / 2.0; // loses .5 for odd sums
    }
}
