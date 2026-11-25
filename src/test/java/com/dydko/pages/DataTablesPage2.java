
package com.dydko.pages;

import com.codeborne.selenide.SelenideElement;
import com.dydko.pages.components.PaginationComponent2;
import com.dydko.pages.components.SearchComponent2;
import com.dydko.pages.components.TableComponent2;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Selenide.$;

@Getter
public class DataTablesPage2 extends BasePage1 {

    private final TableComponent2 table =
            new TableComponent2($("#example"));

    private final SearchComponent2 search =
            new SearchComponent2($("#example_wrapper"));

    private final PaginationComponent2 pagination =
            new PaginationComponent2($("#example_wrapper .dt-paging"));

    @Override
    protected String url() {
        return "https://datatables.net/examples/core/data_sources/dom.html";
    }

    @Override
    protected SelenideElement pageIdentifier() {
        return $("#example");
    }

    public List<Map<String, String>> getAllRowsAsMaps() {
        int originalPage = pagination.getCurrentPage();

        List<Map<String, String>> allRows = new ArrayList<>();

        try {
            if (originalPage != 1) {
                pagination.goToPage(1);
            }

            do {
                allRows.addAll(table.getRowsAsMaps());

                if (!pagination.isNextEnabled()) {
                    break;
                }

                pagination.nextPage();

            } while (true);

            return allRows;

        } finally {
            if (pagination.getCurrentPage() != originalPage) {
                pagination.goToPage(originalPage);
            }
        }
    }
}
