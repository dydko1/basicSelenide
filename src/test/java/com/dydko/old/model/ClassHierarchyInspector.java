package com.dydko.old.model;

import java.lang.reflect.Method;

public class ClassHierarchyInspector {

    public static void inspect(Class<?> clazz) {

        System.out.println("\n========== CLASS INSPECTOR ==========");

        System.out.println("Starting class: " + clazz.getSimpleName());

        inspectHierarchy(clazz);

        inspectPublicMethods(clazz);

        System.out.println("\n=====================================");
    }

    private static void inspectHierarchy(Class<?> clazz) {

        System.out.println("\nCLASS HIERARCHY:");

        Class<?> current = clazz;

        while (current != null) {

            System.out.println(
                    "Class: " + current.getSimpleName()
            );

            Class<?>[] interfaces = current.getInterfaces();

            for (Class<?> anInterface : interfaces) {

                System.out.println(
                        "  Interface: " + anInterface.getSimpleName()
                );
            }

            current = current.getSuperclass();
        }
    }

    private static void inspectPublicMethods(Class<?> clazz) {

        System.out.println("\nPUBLIC METHODS:");

        for (Method method : clazz.getMethods()) {

            System.out.println(
                    method.getDeclaringClass().getSimpleName()
                            + " -> "
                            + method.getName()
            );
        }
    }
}