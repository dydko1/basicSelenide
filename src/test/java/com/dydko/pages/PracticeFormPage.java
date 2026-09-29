package com.dydko.pages;

import com.codeborne.selenide.SelenideElement;
import com.dydko.pages.components.FormComponent;

import static com.codeborne.selenide.Selenide.$;

public class PracticeFormPage extends BasePage {

    private static final String URL =
            "https://demoqa.com/automation-practice-form";

    private final FormComponent form =
            new FormComponent($("#userForm"));

    @Override
    protected String url() {
        return URL;
    }

    @Override
    protected SelenideElement pageIdentifier() {
        return $("#firstName");
    }

    public FormComponent form() {
        return form;
    }
}