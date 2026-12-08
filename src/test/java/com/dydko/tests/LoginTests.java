package com.dydko.tests;

import com.dydko.annotations.AfterEach;
import com.dydko.annotations.BeforeEach;
import com.dydko.annotations.Test;

public class LoginTests {

    private String username;

    @BeforeEach
    void setUp() {

        username = "tester";

        System.out.println("Preparing test...");
    }

    @Test
    void shouldLoginSuccessfully() {

        if (!"tester".equals(username)) {
            throw new AssertionError("Invalid username");
        }

        System.out.println("Login successful");
    }

    @Test
    void shouldRejectInvalidPassword() {

        throw new AssertionError("Expected login rejection");
    }

    @Test
    void shouldConnectToServer() {

        throw new RuntimeException("Server unavailable");
    }

    @AfterEach
    void tearDown() {

        username = null;

        System.out.println("Cleaning test...");
    }
}