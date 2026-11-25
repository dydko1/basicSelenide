
package com.dydko.tests;

import com.dydko.pages.DashboardPage;
import com.dydko.pages.LoginPage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class DashboardTest {

    private static final String USERNAME = "Admin";
    private static final String PASSWORD = "admin123";

    @Test
    void shouldDisplayDashboardAfterLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();

        DashboardPage dashboard = loginPage.loginAs(
                USERNAME,
                PASSWORD
        );

        dashboard.shouldBeDisplayed();

        assertThat(dashboard.getTitle())
                .isEqualTo("Dashboard");
    }
}
