package com.dydko.pages;

import com.codeborne.selenide.SelenideElement;
import com.dydko.pages.components.DynamicPropertiesComponent;

import static com.codeborne.selenide.Selenide.$;

public class DynamicPropertiesPage extends BasePage {

    private static final String URL =
            "https://demoqa.com/dynamic-properties";

    private final SelenideElement pageRoot =
            $(".container");

    private final DynamicPropertiesComponent dynamicProperties =
            new DynamicPropertiesComponent(pageRoot);

    @Override
    protected String url() {
        return URL;
    }

    @Override
    protected SelenideElement pageIdentifier() {
        return $("#enableAfter");
    }

    public DynamicPropertiesComponent dynamicProperties() {
        return dynamicProperties;
    }
}