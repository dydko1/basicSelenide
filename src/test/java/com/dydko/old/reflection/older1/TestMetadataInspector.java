package com.dydko.old.reflection.older1;

import com.dydko.old.reflection.annotation.Test;

import java.lang.reflect.Method;

public class TestMetadataInspector {

    public static void inspect(Class<?> clazz) {

        for (Method method : clazz.getDeclaredMethods()) {

            if (!method.isAnnotationPresent(Test.class)) {
                continue;
            }

            Test annotation = method.getAnnotation(Test.class);

            System.out.println("\nTest: " + method.getName());

            System.out.println(
                    "Description: " + annotation.description()
            );

            System.out.println(
                    "Priority: " + annotation.priority()
            );

            System.out.println(
                    "Enabled: " + annotation.enabled()
            );
        }
    }
}