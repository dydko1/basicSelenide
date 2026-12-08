package com.dydko.old.reflection.runner;


import com.dydko.old.reflection.annotation.After;
import com.dydko.old.reflection.annotation.Before;
import com.dydko.old.reflection.annotation.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

public class TestRunner {

    public static void run(Class<?> testClass) throws Exception {

        Object testInstance = testClass
                .getDeclaredConstructor()
                .newInstance();

        Method[] methods = testClass.getDeclaredMethods();

        Method beforeMethod = Arrays.stream(methods)
                .filter(method ->
                        method.isAnnotationPresent(Before.class))
                .findFirst()
                .orElse(null);

        Method afterMethod = Arrays.stream(methods)
                .filter(method ->
                        method.isAnnotationPresent(After.class))
                .findFirst()
                .orElse(null);

        var testMethods = Arrays.stream(methods)
                .filter(method ->
                        method.isAnnotationPresent(Test.class))
                .filter(method ->
                        method.getAnnotation(Test.class).enabled())
                .sorted(Comparator.comparingInt(method ->
                        method.getAnnotation(Test.class)
                                .priority().ordinal()))
                .toList();

        System.out.println("\n========== TEST RUNNER ==========");

        for (Method testMethod : testMethods) {

            Test annotation = testMethod.getAnnotation(Test.class);

            System.out.println("\nRunning: " + testMethod.getName());
            System.out.println("Description: " + annotation.description());
            System.out.println("Priority: " + annotation.priority());

            try {

                if (beforeMethod != null) {
                    beforeMethod.invoke(testInstance);
                }

                testMethod.invoke(testInstance);

            } finally {

                if (afterMethod != null) {
                    afterMethod.invoke(testInstance);
                }
            }
        }

        System.out.println("\n========== FINISHED ==========");
    }
}