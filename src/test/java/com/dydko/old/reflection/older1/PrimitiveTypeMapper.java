package com.dydko.old.reflection.older1;

import java.util.Map;

public class PrimitiveTypeMapper {

    private static final Map<Class<?>, Class<?>> WRAPPER_TO_PRIMITIVE =
            Map.of(
                    Integer.class, int.class,
                    Long.class, long.class,
                    Double.class, double.class,
                    Float.class, float.class,
                    Boolean.class, boolean.class,
                    Byte.class, byte.class,
                    Short.class, short.class,
                    Character.class, char.class
            );

    public static Class<?> toPrimitive(Class<?> type) {

        return WRAPPER_TO_PRIMITIVE.getOrDefault(type, type);
    }
}