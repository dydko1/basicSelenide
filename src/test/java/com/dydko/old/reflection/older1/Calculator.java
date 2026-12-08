package com.dydko.old.reflection.older1;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public String format(String prefix, int value) {
        return prefix + ": " + value;
    }

    public static String getName() {
        return "QA Calculator";
    }

    private void reset() {
        System.out.println("Calculator reset");
    }

    public void fail() {
        throw new IllegalStateException("Calculation failed");
    }
}