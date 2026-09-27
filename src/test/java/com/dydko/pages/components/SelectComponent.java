package com.dydko.pages.components;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

public class SelectComponent extends BaseComponent {


    public SelectComponent(SelenideElement root) {
        super(root);
    }

    public SelectComponent select(String option) {
        root.selectOption(option);
        return this;
    }

    public SelectComponent selectByValue(String value) {
        root.selectOptionByValue(value);
        return this;
    }

    public String selectedOption() {
        return root.getSelectedOption().getText();
    }

    public void shouldHaveValue(String expected) {
        root.shouldHave(Condition.value(expected));
    }
}
