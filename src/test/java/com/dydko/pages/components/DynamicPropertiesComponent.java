package com.dydko.pages.components;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

public class DynamicPropertiesComponent extends BaseComponent {

    private final SelenideElement enableAfter;
    private final SelenideElement colorChange;
    private final SelenideElement visibleAfter;

    public DynamicPropertiesComponent(SelenideElement root) {
        super(root);

        enableAfter = root.$("#enableAfter");
        colorChange = root.$("#colorChange");
        visibleAfter = root.$("#visibleAfter");
    }

    public void clickEnableAfter() {
        enableAfter
                .shouldBe(Condition.enabled)
                .click();
    }

    public void shouldHaveChangedColor() {
        colorChange.shouldHave(
                Condition.cssClass("text-danger"),
                Duration.ofSeconds(7)
        );
    }

    public void shouldBeVisible() {
        visibleAfter.shouldBe(Condition.visible);
    }
}