package com.dydko.core;

import com.dydko.annotations.AfterEach;
import com.dydko.annotations.BeforeEach;
import com.dydko.annotations.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

public class TestScanner {

    public List<Method> findTests(Class<?> testClass) {

        return Arrays.stream(testClass.getDeclaredMethods())
                .filter(method ->
                        method.isAnnotationPresent(Test.class))
                .toList();
    }

    public List<Method> findBeforeMethods(Class<?> testClass) {

        return Arrays.stream(testClass.getDeclaredMethods())
                .filter(method ->
                        method.isAnnotationPresent(BeforeEach.class))
                .toList();
    }

    public List<Method> findAfterMethods(Class<?> testClass) {

        return Arrays.stream(testClass.getDeclaredMethods())
                .filter(method ->
                        method.isAnnotationPresent(AfterEach.class))
                .toList();
    }
}