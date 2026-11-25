package com.dydko.pages.components;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.IntStream;

public class TableComponent2 extends BaseComponent1 {

    public TableComponent2(SelenideElement root) {
        super(root);
    }

    // TABLE DATA

    public List<String> getHeaders() {
        return root.$$("thead th").texts();
    }

    public List<List<String>> getRows() {
        return root.$$("tbody tr")
                .stream()
                .map(row -> row.$$("td").texts())
                .toList();
    }

    public List<String> getCells(int rowIndex) {
        return root.$$("tbody tr")
                .get(rowIndex)
                .$$("td")
                .texts();
    }

    public String getCell(int rowIndex, int columnIndex) {
        return root.$$("tbody tr")
                .get(rowIndex)
                .$$("td")
                .get(columnIndex)
                .text();
    }

    public int getColumnIndex(String columnName) {
        int columnIndex = getHeaders().indexOf(columnName);

        if (columnIndex == -1) {
            throw new IllegalArgumentException(
                    "Nie znaleziono kolumny: " + columnName
            );
        }

        return columnIndex;
    }

    public String getCellByHeader(int rowIndex, String columnName) {
        return getCell(rowIndex, getColumnIndex(columnName));
    }

    // ROW MAPPING

    public Map<String, String> getRowAsMap(int rowIndex) {
        return mapRow(getHeaders(), getCells(rowIndex));
    }

    public List<Map<String, String>> getRowsAsMaps() {
        List<String> headers = getHeaders();

        return IntStream.range(0, root.$$("tbody tr").size())
                .mapToObj(index -> mapRow(headers, getCells(index)))
                .toList();
    }

    public <T> List<T> getRows(Function<Map<String, String>, T> mapper) {
        Objects.requireNonNull(mapper, "Mapper cannot be null");

        return getRowsAsMaps()
                .stream()
                .map(mapper)
                .toList();
    }

    private Map<String, String> mapRow(
            List<String> headers,
            List<String> cells
    ) {
        if (headers.size() != cells.size()) {
            throw new IllegalStateException(
                    "Number of headers does not match number of cells. "
                            + "Headers: " + headers.size()
                            + ", cells: " + cells.size()
            );
        }

        Map<String, String> row = new LinkedHashMap<>();

        for (int i = 0; i < headers.size(); i++) {
            String header = headers.get(i);

            if (row.containsKey(header)) {
                throw new IllegalStateException(
                        "Duplicate table header: " + header
                );
            }

            row.put(header, cells.get(i));
        }

        return row;
    }

    // SORTING

    public void sortAscending(String columnName) {
        sortTo(columnName, "ascending");
    }

    public void sortDescending(String columnName) {
        sortTo(columnName, "descending");
    }

    public String getSortDirection(String columnName) {
        String direction = getColumnHeader(columnName)
                .getAttribute("aria-sort");

        return direction == null ? "none" : direction;
    }

    private void sortTo(String columnName, String expectedDirection) {
        SelenideElement header = getColumnHeader(columnName);

        String currentDirection = getSortDirection(columnName);

        if (expectedDirection.equals(currentDirection)) {
            return;
        }

        if ("none".equals(currentDirection)
                && "descending".equals(expectedDirection)) {

            clickSort(header);

            header.shouldHave(
                    Condition.attribute("aria-sort", "ascending")
            );
        }

        clickSort(header);

        header.shouldHave(
                Condition.attribute("aria-sort", expectedDirection)
        );
    }

    private void clickSort(SelenideElement header) {
        header.$(".dt-column-order")
                .shouldBe(Condition.visible)
                .click();
    }

    private SelenideElement getColumnHeader(String columnName) {
        Objects.requireNonNull(
                columnName,
                "Column name cannot be null"
        );

        if (columnName.isBlank()) {
            throw new IllegalArgumentException(
                    "Column name cannot be blank"
            );
        }

        if (!getHeaders().contains(columnName)) {
            throw new IllegalArgumentException(
                    "Nie znaleziono kolumny: " + columnName
            );
        }

        return root.$$("thead th")
                .findBy(Condition.exactText(columnName))
                .shouldBe(Condition.visible);
    }

    public List<String> getColumnValues(String columnName) {
        int columnIndex = getColumnIndex(columnName);

        return root.$$("tbody tr")
                .filter(Condition.visible)
                .stream()
                .map(row -> row.$$("td").get(columnIndex).getText())
                .toList();
    }
}
