package com.dydko.old.reflection08.examples;

import com.dydko.old.reflection08.model.Order;
import com.dydko.old.reflection08.model.User;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DataContainer {

    private String name;

    private List<User> users;

    private List<Order> orders;

    private Map<String, User> userMap;

    private Optional<User> optionalUser;

    private List<List<User>> nestedUsers;
}