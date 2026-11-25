
package com.dydko.tests;

import com.dydko.pages.DataTablesPage2;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DataTablesPagination2Test {

    @Test
    void shouldNavigateToNextPage() {
        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        assertThat(page.getPagination().getCurrentPage())
                .isEqualTo(1);

        page.getPagination().nextPage();

        assertThat(page.getPagination().getCurrentPage())
                .isEqualTo(2);

        assertThat(page.getTable().getRows())
                .isNotEmpty();
    }

    @Test
    void shouldNavigateToPreviousPage() {
        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        page.getPagination().nextPage();
        page.getPagination().previousPage();

        assertThat(page.getPagination().getCurrentPage())
                .isEqualTo(1);
    }

    @Test
    void shouldNavigateToSelectedPage() {
        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        page.getPagination().goToPage(3);

        assertThat(page.getPagination().getCurrentPage())
                .isEqualTo(3);
    }

    @Test
    void shouldReturnVisiblePagesCount() {
        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        assertThat(page.getPagination().getVisiblePagesCount())
                .isGreaterThan(1);
    }

    @Test
    void shouldThrowExceptionForInvalidPageNumber() {
        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        assertThatThrownBy(() -> page.getPagination().goToPage(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Page number must be greater than 0: 0");
    }

    @Test
    void shouldDisablePreviousButtonOnFirstPage() {
        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        assertThat(page.getPagination().isPreviousEnabled())
                .isFalse();
    }
}
