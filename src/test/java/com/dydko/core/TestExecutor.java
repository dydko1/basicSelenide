package com.dydko.core;

import com.dydko.model.TestResult;
import com.dydko.model.TestStatus;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

public class TestExecutor {

    public TestResult execute(
            Class<?> testClass,
            Method testMethod,
            List<Method> beforeMethods,
            List<Method> afterMethods) {

        long start = System.nanoTime();

        TestStatus status = TestStatus.PASS;
        Throwable failure = null;

        Object instance = null;

        try {

            instance = testClass
                    .getDeclaredConstructor()
                    .newInstance();

            for (Method before : beforeMethods) {
                invoke(before, instance);
            }

            invoke(testMethod, instance);

        } catch (Throwable exception) {

            failure = unwrap(exception);

            if (failure instanceof AssertionError) {
                status = TestStatus.FAIL;
            } else {
                status = TestStatus.ERROR;
            }

        } finally {

            if (instance != null) {

                for (Method after : afterMethods) {

                    try {
                        invoke(after, instance);

                    } catch (Throwable exception) {

                        Throwable cause = unwrap(exception);

                        if (failure == null) {
                            failure = cause;
                            status = TestStatus.ERROR;
                        } else {
                            failure.addSuppressed(cause);
                        }
                    }
                }
            }
        }

        long duration =
                (System.nanoTime() - start) / 1_000_000;

        return new TestResult(
                testMethod.getName(),
                status,
                failure,
                duration
        );
    }

    private void invoke(Method method, Object instance)
            throws Throwable {

        if (!method.trySetAccessible()) {
            throw new IllegalAccessException(
                    "Cannot access method: " + method.getName()
            );
        }

        try {

            method.invoke(instance);

        } catch (InvocationTargetException exception) {

            throw exception.getCause();
        }
    }

    private Throwable unwrap(Throwable exception) {

        if (exception instanceof InvocationTargetException invocation) {
            return invocation.getCause();
        }

        return exception;
    }
}