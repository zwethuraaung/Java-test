package com.example.calc;

public class Main {
    public static void main(String[] args) {
        SimpleCalculator calc = new SimpleCalculator();
        System.out.println("Sum: " + calc.add(2, 3));
        System.out.println("Average: " + calc.average(2, 3));
    }
}
