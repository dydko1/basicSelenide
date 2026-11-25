package com.dydko.mappers;


import com.dydko.models.User1;

import java.util.List;
import java.util.Map;

public class UserMapper1 {

    public User1 toUser(Map<String, String> row) {

        if (row == null) {
            throw new IllegalArgumentException("Row cannot be null");
        }

        return new User1(
                getRequiredValue(row, "Name"),
                getRequiredValue(row, "Email"),
                getRequiredValue(row, "Role"),
                getRequiredValue(row, "Status")
        );
    }

    public List<User1> toUsers(List<Map<String, String>> rows) {

        if (rows == null) {
            throw new IllegalArgumentException("Rows cannot be null");
        }

        return rows.stream()
                .map(this::toUser)
                .toList();
    }

    protected String getRequiredValue(Map<String, String> row, String key) {

        String value = row.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Brak wymaganej wartości dla kolumny: " + key
            );
        }

        return value;
    }
}