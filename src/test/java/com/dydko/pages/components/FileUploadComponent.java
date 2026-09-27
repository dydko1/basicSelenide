package com.dydko.pages.components;

import com.codeborne.selenide.SelenideElement;

import java.io.File;

public class FileUploadComponent extends BaseComponent{

    public FileUploadComponent(SelenideElement root) {
        super(root);
    }

    public FileUploadComponent upload(File file) {
        root.uploadFile(file);
        return this;
    }
}
