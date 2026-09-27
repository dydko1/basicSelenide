package com.dydko.pages;

import com.codeborne.selenide.SelenideElement;
import com.dydko.pages.components.SelectComponent;

import static com.codeborne.selenide.Selenide.$;

public class SelectMenuPage extends BasePage {

    private static final String URL =
            "https://demoqa.com/select-menu";

    private final SelectComponent oldStyleSelect =
            new SelectComponent($("#oldSelectMenu"));

    @Override
    protected String url() {
        return URL;
    }

    @Override
    protected SelenideElement pageIdentifier() {
        return $("#oldSelectMenu");
    }

    public SelectComponent oldStyleSelect() {
        return oldStyleSelect;
    }
}
