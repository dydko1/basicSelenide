package com.dydko.old.reflection.runner;


import com.dydko.old.reflection.test.LoginTests;

public class Main1 {

    public static void main(String[] args) throws Exception {

        TestRunner.run(LoginTests.class);
//        Class<?> clazz = LoginTests.class;
//
//        System.out.println("Class: " + clazz.getSimpleName());
//
//        for (Method method : clazz.getDeclaredMethods()) {
//
//            if (method.isAnnotationPresent(Test.class)) {
//
//                Test test = method.getAnnotation(Test.class);
//
//                System.out.println("------------------------");
//                System.out.println("Method: " + method.getName());
//                System.out.println("Description: " + test.description());
//                System.out.println("Priority: " + test.priority());
//                System.out.println("Enabled: " + test.enabled());
//            }
//        }
    }
}