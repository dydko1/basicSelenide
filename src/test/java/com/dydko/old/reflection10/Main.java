package com.dydko.old.reflection10;

import java.lang.reflect.Array;

public class Main {

    public static void main(String[] args) {

        String[] names = {"Marek", "Anna", "Tomasz"};

        inspectArray(names);
    }

    private static void inspectArray(Object array) {

        int length = Array.getLength(array);

        System.out.println("Length: " + length);

        for (int i = 0; i < length; i++) {

            Object value = Array.get(array, i);

            System.out.println(
                    "Index " + i + " -> " + value
            );
        }
    }
}