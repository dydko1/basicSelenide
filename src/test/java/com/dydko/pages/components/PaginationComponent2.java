
package com.dydko.pages.components;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

public class PaginationComponent2 extends BaseComponent1 {

    private static final String NEXT_BUTTON = "button.next";
    private static final String PREVIOUS_BUTTON = "button.previous";

    private static final String PAGE_BUTTONS =
            "button.dt-paging-button:not(.first):not(.previous):not(.next):not(.last)";

    private static final String CURRENT_PAGE =
            "button.dt-paging-button.current";

    public PaginationComponent2(SelenideElement root) {
        super(root);
    }

    public void nextPage() {
        int expectedPage = getCurrentPage() + 1;

        nextButton()
                .shouldBe(Condition.visible, Condition.enabled)
                .click();

        currentPageButton()
                .shouldHave(Condition.exactText(String.valueOf(expectedPage)));
    }

    public void previousPage() {
        int expectedPage = getCurrentPage() - 1;

        previousButton()
                .shouldBe(Condition.visible, Condition.enabled)
                .click();

        currentPageButton()
                .shouldHave(Condition.exactText(String.valueOf(expectedPage)));
    }

    public void goToPage(int pageNumber) {
        if (pageNumber < 1) {
            throw new IllegalArgumentException(
                    "Page number must be greater than 0: " + pageNumber
            );
        }

        root.$$(PAGE_BUTTONS)
                .findBy(Condition.exactText(String.valueOf(pageNumber)))
                .shouldBe(Condition.visible, Condition.enabled)
                .click();

        currentPageButton()
                .shouldHave(Condition.exactText(String.valueOf(pageNumber)));
    }

    public int getCurrentPage() {
        return Integer.parseInt(
                currentPageButton().text()
        );
    }

    public int getVisiblePagesCount() {
        return root.$$(PAGE_BUTTONS).size();
    }

    public boolean isNextEnabled() {
        return isButtonEnabled(nextButton());
    }

    public boolean isPreviousEnabled() {
        return isButtonEnabled(previousButton());
    }

    private boolean isButtonEnabled(SelenideElement button) {
        return button.isEnabled()
                && !"true".equals(button.getAttribute("aria-disabled"))
                && !button.has(Condition.cssClass("disabled"));
    }

    private SelenideElement nextButton() {
        return root.$(NEXT_BUTTON)
                .shouldBe(Condition.visible);
    }

    private SelenideElement previousButton() {
        return root.$(PREVIOUS_BUTTON)
                .shouldBe(Condition.visible);
    }

    private SelenideElement currentPageButton() {
        return root.$(CURRENT_PAGE)
                .shouldBe(Condition.visible);
    }
}
