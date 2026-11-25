
package com.dydko.pages.components;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.util.Objects;

public class SearchComponent2 extends BaseComponent1 {

    private static final String SEARCH_INPUT = "input[type='search']";

    public SearchComponent2(SelenideElement root) {
        super(root);
    }

    public void search(String phrase) {
        Objects.requireNonNull(phrase, "Search phrase cannot be null");

        searchInput()
                .setValue(phrase);
    }

    public void clear() {
        searchInput()
                .clear();
    }

    public String getValue() {
        return searchInput()
                .getValue();
    }

    private SelenideElement searchInput() {
        return root.$(SEARCH_INPUT)
                .shouldBe(Condition.visible);
    }
}
