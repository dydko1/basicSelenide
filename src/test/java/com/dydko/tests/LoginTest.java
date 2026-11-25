
package com.dydko.tests;

import com.dydko.pages.DashboardPage;
import com.dydko.pages.LoginPage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LoginTest {

    private static final String USERNAME = "Admin";
    private static final String PASSWORD = "admin123";

    @Test
    void shouldLoginSuccessfully() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();

        DashboardPage dashboard = loginPage.loginAs(
                USERNAME,
                PASSWORD
        );

        dashboard.shouldBeDisplayed();
    }

    @Test
    void shouldDisplayErrorForInvalidCredentials() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();

        loginPage.loginWithInvalidCredentials(
                USERNAME,
                "wrong-password"
        );

        assertThat(loginPage.getErrorMessage().getText())
                .isEqualTo("Invalid credentials");
    }
}
