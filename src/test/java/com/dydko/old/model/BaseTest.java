package com.dydko.old.model;

public class BaseTest {

    public void setUp() {
        System.out.println("BaseTest: setUp");
    }

    protected void prepareEnvironment() {
        System.out.println("BaseTest: prepareEnvironment");
    }

    private void internalConfiguration() {
        System.out.println("BaseTest: internalConfiguration");
    }

    public static void printFrameworkInfo() {
        System.out.println("QA Framework");
    }
}