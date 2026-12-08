package com.dydko.old.reflection08.examples;

public class Repository<T> {

    private T entity;

    public T getEntity() {
        return entity;
    }

    public void save(T entity) {
    }
}