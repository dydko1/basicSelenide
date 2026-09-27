package com.dydko.pages;

import com.codeborne.selenide.SelenideElement;
import com.dydko.pages.components.FileDownloadComponent;
import com.dydko.pages.components.FileUploadComponent;

import static com.codeborne.selenide.Selenide.$;

public class UploadDownloadPage extends BasePage {

    private static final String URL =
            "https://demoqa.com/upload-download";

    private final FileUploadComponent upload =
            new FileUploadComponent($("#uploadFile"));

    private final FileDownloadComponent download =
            new FileDownloadComponent($("#downloadButton"));

    private final SelenideElement uploadedFilePath =
            $("#uploadedFilePath");

    @Override
    protected String url() {
        return URL;
    }

    @Override
    protected SelenideElement pageIdentifier() {
        return $("#uploadFile");
    }

    public FileUploadComponent upload() {
        return upload;
    }

    public FileDownloadComponent download() {
        return download;
    }

    public SelenideElement uploadedFilePath() {
        return uploadedFilePath;
    }
}