package com.dydko.core;

import com.dydko.model.TestResult;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class TestRunner {

    private final TestScanner scanner = new TestScanner();
    private final TestExecutor executor = new TestExecutor();

    public List<TestResult> run(Class<?> testClass) {

        List<Method> tests = scanner.findTests(testClass);

        List<Method> beforeMethods =
                scanner.findBeforeMethods(testClass);

        List<Method> afterMethods =
                scanner.findAfterMethods(testClass);

        List<TestResult> results = new ArrayList<>();

        for (Method test : tests) {

            TestResult result = executor.execute(
                    testClass,
                    test,
                    beforeMethods,
                    afterMethods
            );

            results.add(result);
        }

        return results;
    }
}