package com.dydko.old.reflection.annotation;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Test {

    String description() default "";

    Priority priority() default Priority.MEDIUM;

    boolean enabled() default true;
}