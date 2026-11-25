package com.dydko.pages.components;

import com.codeborne.selenide.SelenideElement;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TableComponent1 extends BaseComponent1 {

    public TableComponent1(SelenideElement root) {
        super(root);
    }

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

    public Map<String, String> getRowAsMap(int rowIndex) {
        List<String> headers = getHeaders();
        List<String> cells = getCells(rowIndex);

        if (headers.size() != cells.size()) {
            throw new IllegalStateException(
                    "Number of headers does not match number of cells. "
                            + "Headers: " + headers.size()
                            + ", cells: " + cells.size()
            );
        }

        return IntStream.range(0, headers.size())
                .boxed()
                .collect(Collectors.toMap(
                        headers::get, cells::get,
                        (first, second) -> {
                            throw new IllegalStateException(
                                    "Duplicate table header: " + first
                            );
                        }, LinkedHashMap::new));
    }

    public List<Map<String, String>> getRowsAsMaps() {
        return IntStream.range(0, root.$$("tbody tr").size())
                .mapToObj(this::getRowAsMap)
                .toList();
    }
}
