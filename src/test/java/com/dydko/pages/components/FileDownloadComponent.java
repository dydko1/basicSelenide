package com.dydko.pages.components;

import com.codeborne.selenide.SelenideElement;

import java.io.File;
import java.io.IOException;

public class FileDownloadComponent extends BaseComponent {

    public FileDownloadComponent(SelenideElement root) {
        super(root);
    }

    public File download() throws IOException {
        return root.download();
    }
}