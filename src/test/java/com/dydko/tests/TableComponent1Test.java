
package com.dydko.tests;

import com.dydko.pages.DataTablesPage1;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class TableComponent1Test {

    private final DataTablesPage1 page = new DataTablesPage1();

    @Test
    void shouldReadTableHeaders() {
        page.open();

        List<String> headers = page.getTable().getHeaders();

        assertThat(headers)
                .contains(
                        "Name",
                        "Position",
                        "Office",
                        "Age",
                        "Start date",
                        "Salary"
                );
    }

    @Test
    void shouldReadVisibleRows() {
        page.open();

        List<List<String>> rows = page.getTable().getRows();

        assertThat(rows).isNotEmpty();

        assertThat(rows.getFirst())
                .containsExactly(
                        "Airi Satou",
                        "Accountant",
                        "Tokyo",
                        "33",
                        "2008-11-28",
                        "$162,700"
                );
    }

    @Test
    void shouldReadSingleCell() {
        page.open();

        String name = page.getTable().getCell(0, 0);

        assertThat(name).isEqualTo("Airi Satou");
    }

    @Test
    void shouldReadCellByHeader() {
        page.open();

        String office = page.getTable()
                .getCellByHeader(0, "Office");

        assertThat(office).isEqualTo("Tokyo");
    }

    @Test
    void shouldThrowExceptionWhenHeaderDoesNotExist() {
        page.open();

        assertThatThrownBy(
                () -> page.getTable().getCellByHeader(0, "Department")
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Nie znaleziono kolumny: Department");
    }

    @Test
    void shouldReadRowAsMap() {
        page.open();

        Map<String, String> row =
                page.getTable().getRowAsMap(0);

        assertThat(row)
                .containsEntry("Name", "Airi Satou")
                .containsEntry("Position", "Accountant")
                .containsEntry("Office", "Tokyo")
                .containsEntry("Salary", "$162,700");
    }
}
