package com.dydko.pages.components;

import com.codeborne.selenide.SelenideElement;

public abstract class BaseComponent1 {

    protected final SelenideElement root;

    protected BaseComponent1(SelenideElement root) {
        this.root = root;
    }
}
