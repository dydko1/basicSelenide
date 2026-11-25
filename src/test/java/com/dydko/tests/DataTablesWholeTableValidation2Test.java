
package com.dydko.tests;

import com.dydko.pages.DataTablesPage2;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DataTablesWholeTableValidation2Test {

    @Test
    void shouldReadAllRowsFromTable() {
        DataTablesPage2 page = new DataTablesPage2();
        page.open();

        assertThat(page.getAllRowsAsMaps())
                .hasSize(57);
    }

    @Test
    void shouldRestoreOriginalPageAfterReadingAllRows() {
        DataTablesPage2 page = new DataTablesPage2();
        page.open();

        page.getPagination().goToPage(3);

        assertThat(page.getAllRowsAsMaps())
                .hasSize(57);

        assertThat(page.getPagination().getCurrentPage())
                .isEqualTo(3);
    }

    @Test
    void shouldHaveExpectedTableColumns() {
        DataTablesPage2 page = new DataTablesPage2();
        page.open();

        assertThat(page.getTable().getHeaders())
                .contains(
                        "Name",
                        "Position",
                        "Office",
                        "Age",
                        "Start date",
                        "Salary"
                );
    }
}
