
package com.dydko.tests;

import com.dydko.pages.DataTablesPage2;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class DataTablesSearch2Test {

    @Test
    void shouldFilterTableByOffice() {

        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        page.getSearch().search("Tokyo");

        List<Map<String, String>> rows =
                page.getTable().getRowsAsMaps();

        assertThat(rows)
                .isNotEmpty()
                .allSatisfy(row ->
                        assertThat(row.get("Office"))
                                .isEqualTo("Tokyo")
                );
    }

    @Test
    void shouldReturnSearchPhrase() {

        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        page.getSearch().search("Tokyo");

        assertThat(page.getSearch().getValue())
                .isEqualTo("Tokyo");
    }

    @Test
    void shouldClearSearchAndRestoreTableRows() {

        DataTablesPage2 page = new DataTablesPage2();

        page.open();

        page.getSearch().search("Tokyo");
        page.getSearch().clear();

        assertThat(page.getSearch().getValue())
                .isEmpty();

        List<Map<String, String>> rows =
                page.getTable().getRowsAsMaps();

        assertThat(rows)
                .isNotEmpty();

        assertThat(rows.getFirst().get("Name"))
                .isEqualTo("Airi Satou");
    }
}
