package com.dydko.pages;

import com.codeborne.selenide.SelenideElement;
import com.dydko.pages.components.TableComponent1;
import lombok.Getter;

import static com.codeborne.selenide.Selenide.$;

@Getter
public class DataTablesPage1 extends BasePage1 {

    private final TableComponent1 table =
            new TableComponent1($("#example"));

    @Override
    protected String url() {
        return "https://datatables.net/examples/core/data_sources/dom.html";
    }

    @Override
    protected SelenideElement pageIdentifier() {
        return $("#example");
    }

}
