package com.dydko.agent.reflection;

import com.dydko.agent.reflection.User;

public class ClassInspector {

    public static void inspect() {

        Class<?> clazz = User.class;

        System.out.println("Class name: " + clazz.getName());

        System.out.println("Simple name: " + clazz.getSimpleName());

        System.out.println("Package: " + clazz.getPackageName());

        System.out.println("Is interface: " + clazz.isInterface());

        System.out.println("Is enum: " + clazz.isEnum());
    }
}