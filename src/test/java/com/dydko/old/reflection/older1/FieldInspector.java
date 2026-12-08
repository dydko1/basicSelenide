package com.dydko.old.reflection.older1;

import java.lang.reflect.Field;

public class FieldInspector {

    public static void inspect(Class<?> clazz) {

        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {

            System.out.println("Field name: " + field.getName());

            System.out.println("Field type: " + field.getType().getSimpleName());

            System.out.println("Modifiers: " + field.getModifiers());

            System.out.println("-------------------");
        }
    }
}