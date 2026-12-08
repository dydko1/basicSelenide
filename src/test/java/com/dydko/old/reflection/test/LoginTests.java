package com.dydko.old.reflection.test;

import com.dydko.old.reflection.annotation.After;
import com.dydko.old.reflection.annotation.Before;
import com.dydko.old.reflection.annotation.Priority;
import com.dydko.old.reflection.annotation.Test;

public class LoginTests {

    @Before
    public void setUp() {
        System.out.println("   [BEFORE] Opening browser");
    }

    @Test(description = "Login with valid credentials", priority = Priority.HIGH)
    public void shouldLogin() {
        System.out.println("   [TEST] Login successful");
    }

    @Test(description = "Login with invalid password", priority = Priority.MEDIUM)
    public void shouldRejectInvalidPassword() {
        System.out.println("   [TEST] Invalid password rejected");
    }

    @Test(description = "Login with locked account", priority = Priority.LOW, enabled = false)
    public void shouldRejectLockedAccount() {
        System.out.println("   [TEST] Locked account rejected");
    }

    @After
    public void tearDown() {
        System.out.println("   [AFTER] Closing browser");
    }

    public void helperMethod() {
        System.out.println("This is not a test");
    }
}