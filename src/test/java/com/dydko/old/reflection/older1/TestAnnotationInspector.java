package com.dydko.old.reflection.older1;

import com.dydko.old.reflection.annotation.Test;

import java.lang.reflect.Method;

public class TestAnnotationInspector {

    public static void inspect(Class<?> clazz) {

        for (Method method : clazz.getDeclaredMethods()) {

            if (method.isAnnotationPresent(Test.class)) {

                System.out.println(
                        "Found test: " + method.getName()
                );
            }
        }
    }
}