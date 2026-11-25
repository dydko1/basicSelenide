package com.dydko.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class User1 {

    private final String name;
    private final String email;
    private final String role;
    private final String status;
}