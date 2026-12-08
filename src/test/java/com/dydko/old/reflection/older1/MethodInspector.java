package com.dydko.old.reflection.older1;

import java.lang.reflect.Method;

public class MethodInspector {

    public static void inspect(Class<?> clazz) {

        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {

            System.out.println("Method: " + method.getName());

            System.out.println("Return type: "
                    + method.getReturnType().getSimpleName());

            System.out.println("Parameter count: "
                    + method.getParameterCount());

            System.out.println("------------------------");
        }
    }
}