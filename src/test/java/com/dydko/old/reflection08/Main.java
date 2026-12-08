package com.dydko.old.reflection08;


import com.dydko.old.reflection08.examples.DataContainer;
import com.dydko.old.reflection08.inspector.GenericTypeInspector;

public class Main {

    public static void main(String[] args) {
        GenericTypeInspector.inspect(DataContainer.class);
    }
}