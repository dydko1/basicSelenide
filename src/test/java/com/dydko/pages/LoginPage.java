
package com.dydko.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage1 {

    private final SelenideElement usernameInput =
            $("input[name='username']");

    private final SelenideElement passwordInput =
            $("input[name='password']");

    private final SelenideElement loginButton =
            $("button[type='submit']");

    private final SelenideElement errorMessage =
            $(".oxd-alert-content-text");

    @Override
    protected String url() {
        return "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    }

    @Override
    protected SelenideElement pageIdentifier() {
        return usernameInput;
    }

    public DashboardPage loginAs(String username, String password) {
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        loginButton.click();

        DashboardPage dashboardPage = new DashboardPage();
        dashboardPage.shouldBeDisplayed();

        return new DashboardPage();
    }

    public void loginWithInvalidCredentials(String username, String password) {
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        loginButton.click();
    }

    public SelenideElement getErrorMessage() {
        return errorMessage.shouldBe(Condition.visible);
    }
}
