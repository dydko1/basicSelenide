package com.dydko.old.reflection.older1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MethodExecutor {

    public static Object execute(Object target, String methodName, Class<?>[] parameterTypes, Object... arguments) {
        try {

            Class<?> clazz = target != null
                    ? target.getClass()
                    : Calculator.class;

            Method method = clazz.getDeclaredMethod(
                    methodName,
                    parameterTypes
            );

            if (!method.trySetAccessible()) {
                throw new IllegalAccessException(
                        "Cannot access method: " + methodName
                );
            }

            return method.invoke(target, arguments);

        } catch (InvocationTargetException e) {

            throw new RuntimeException(
                    "Method execution failed: " + methodName,
                    e.getCause()
            );

        } catch (ReflectiveOperationException e) {

            throw new RuntimeException(
                    "Reflection error: " + methodName,
                    e
            );
        }
    }
}