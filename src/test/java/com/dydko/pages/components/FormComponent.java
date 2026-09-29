package com.dydko.pages.components;

import com.codeborne.selenide.SelenideElement;

import java.util.List;

import static com.codeborne.selenide.Condition.visible;

public class FormComponent extends BaseComponent {

    private static final String LABEL_BY_TEXT_XPATH =
            ".//label[normalize-space()='%s']";

    public FormComponent(SelenideElement root) {
        super(root);
    }

    public FormComponent setFirstName(String firstName) {
        root.$("#firstName")
                .shouldBe(visible)
                .setValue(firstName);

        return this;
    }

    public FormComponent setLastName(String lastName) {
        root.$("#lastName")
                .shouldBe(visible)
                .setValue(lastName);

        return this;
    }

    public FormComponent setEmail(String email) {
        root.$("#userEmail")
                .shouldBe(visible)
                .setValue(email);
        return this;
    }

    public FormComponent selectGender(String gender) {
        root.$x(LABEL_BY_TEXT_XPATH.formatted(gender))
                .shouldBe(visible)
                .click();
        return this;
    }

    public FormComponent setMobile(String mobile) {
        root.$("#userNumber")
                .shouldBe(visible)
                .setValue(mobile);

        return this;
    }

    public FormComponent setSubjects(List<String> subjects) {
        SelenideElement input =
                root.$("#subjectsInput");
        for (String subject : subjects) {
            input
                    .shouldBe(visible)
                    .setValue(subject)
                    .pressEnter();
        }
        return this;
    }

    public FormComponent selectHobby(String hobby) {
        root.$x(LABEL_BY_TEXT_XPATH.formatted(hobby))
                .shouldBe(visible)
                .click();
        return this;
    }
}