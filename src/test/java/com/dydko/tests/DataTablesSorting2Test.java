
package com.dydko.tests;

import com.dydko.pages.DataTablesPage2;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class DataTablesSorting2Test {

    @Test
    void shouldSortNamesAscending() {
        DataTablesPage2 page = new DataTablesPage2();
        page.open();

        page.getTable().sortAscending("Name");

        assertThat(page.getTable().getSortDirection("Name"))
                .isEqualTo("ascending");

        assertThat(page.getTable().getColumnValues("Name"))
                .isSorted();
    }

    @Test
    void shouldSortNamesDescending() {
        DataTablesPage2 page = new DataTablesPage2();
        page.open();

        page.getTable().sortDescending("Name");

        assertThat(page.getTable().getSortDirection("Name"))
                .isEqualTo("descending");

        assertThat(page.getTable().getColumnValues("Name"))
                .isSortedAccordingTo(Comparator.reverseOrder());
    }

    @Test
    void shouldThrowExceptionForUnknownColumn() {
        DataTablesPage2 page = new DataTablesPage2();
        page.open();

        assertThatThrownBy(() ->
                page.getTable().sortAscending("Unknown")
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Nie znaleziono kolumny: Unknown");
    }
}