package com.dydko.old.reflection10.model;

public class Product {

    private String name;
    private double price;
    private String[] tags;
    private int[] ratings;
    private Status[] statuses;

    public Product(String name, double price,
                   String[] tags, int[] ratings,
                   Status[] statuses) {

        this.name = name;
        this.price = price;
        this.tags = tags;
        this.ratings = ratings;
        this.statuses = statuses;
    }
}