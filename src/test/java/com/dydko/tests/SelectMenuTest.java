package com.dydko.tests;
import com.dydko.pages.SelectMenuPage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SelectMenuTest {

    private final SelectMenuPage page = new SelectMenuPage();

    @Test
    void shouldSelectOptionByText() {

        page.open();

        page.oldStyleSelect()
                .select("Blue");

        assertThat(page.oldStyleSelect().selectedOption())
                .isEqualTo("Blue");
    }

    @Test
    void shouldSelectOptionByValue() {

        page.open();

        page.oldStyleSelect()
                .selectByValue("1");

        assertThat(page.oldStyleSelect().selectedOption())
                .isEqualTo("Blue");
    }
}