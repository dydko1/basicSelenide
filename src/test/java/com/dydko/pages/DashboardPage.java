
package com.dydko.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class DashboardPage extends BasePage1 {

    private final SelenideElement dashboardHeader =
            $(".oxd-topbar-header-breadcrumb");

    private final SelenideElement dashboardTitle =
            $(".oxd-topbar-header-breadcrumb h6");

    @Override
    protected String url() {
        return "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
    }

    @Override
    protected SelenideElement pageIdentifier() {
        return dashboardHeader;
    }


    public void shouldBeDisplayed() {
        dashboardHeader.shouldBe(Condition.visible);
    }

    public String getTitle() {
        return dashboardTitle.shouldBe(Condition.visible).getText();
    }
}
