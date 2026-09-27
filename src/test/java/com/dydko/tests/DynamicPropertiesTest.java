package com.dydko.tests;

import com.dydko.pages.DynamicPropertiesPage;
import org.junit.jupiter.api.Test;

class DynamicPropertiesTest {

    private final DynamicPropertiesPage page =
            new DynamicPropertiesPage();

    @Test
    void shouldEnableButtonAfterDelay() {
        page.open();

        page.dynamicProperties()
                .clickEnableAfter();
    }

    @Test
    void shouldChangeButtonColor() {
        page.open();

        page.dynamicProperties()
                .shouldHaveChangedColor();
    }

    @Test
    void shouldDisplayElementAfterDelay() {
        page.open();

        page.dynamicProperties()
                .shouldBeVisible();
    }
}