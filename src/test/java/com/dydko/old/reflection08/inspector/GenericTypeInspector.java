package com.dydko.old.reflection08.inspector;

import java.lang.reflect.*;

public class GenericTypeInspector {

    public static void inspect(Class<?> clazz) {

        System.out.println("\n========== GENERIC INSPECTOR ==========");

        System.out.println("Class: " + clazz.getSimpleName());

        for (Field field : clazz.getDeclaredFields()) {

            System.out.println("\nField: " + field.getName());

            Type genericType = field.getGenericType();

            inspectType(genericType);
        }

        System.out.println("\n=======================================");
    }

    private static void inspectType(Type type) {

        System.out.println("Type: " + type.getTypeName());

        if (type instanceof ParameterizedType parameterizedType) {

            System.out.println("Parameterized: true");

            Type[] arguments =
                    parameterizedType.getActualTypeArguments();

            for (int i = 0; i < arguments.length; i++) {

                System.out.println(
                        "Argument " + i + ": " +
                        arguments[i].getTypeName()
                );
            }

        } else if (type instanceof TypeVariable<?> variable) {

            System.out.println(
                    "Type variable: " + variable.getName()
            );

        } else if (type instanceof WildcardType wildcardType) {

            System.out.println(
                    "Wildcard upper bounds: " +
                    java.util.Arrays.toString(
                            wildcardType.getUpperBounds()
                    )
            );

            System.out.println(
                    "Wildcard lower bounds: " +
                    java.util.Arrays.toString(
                            wildcardType.getLowerBounds()
                    )
            );

        } else {

            System.out.println("Simple type");
        }
    }
}