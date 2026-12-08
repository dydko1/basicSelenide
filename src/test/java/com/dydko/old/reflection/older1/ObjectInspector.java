package com.dydko.old.reflection.older1;

import java.lang.reflect.Field;

public class ObjectInspector {

    public static void inspect(Object object) {

        Class<?> clazz = object.getClass();

        System.out.println("Class: " + clazz.getSimpleName());

        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {

            try {

                field.setAccessible(true);

                Object value = field.get(object);

                System.out.println(
                        field.getName() + " = " + value
                );

            } catch (IllegalAccessException | SecurityException e) {

                System.out.println(
                        "Cannot access field: " + field.getName()
                );
            }
        }
    }
}