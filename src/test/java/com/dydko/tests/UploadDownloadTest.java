package com.dydko.tests;

import com.dydko.pages.UploadDownloadPage;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

class UploadDownloadTest {

    private final UploadDownloadPage page =
            new UploadDownloadPage();

    @Test
    void shouldUploadFile() throws URISyntaxException {

        page.open();

        File file = getTestFile("files/test-upload.txt");

        page.upload()
                .upload(file);

        assertThat(page.uploadedFilePath().getText())
                .contains("test-upload.txt");
    }

    @Test
    void shouldDownloadFile() throws IOException {

        page.open();

        File downloadedFile = page.download()
                .download();

        assertThat(downloadedFile)
                .exists();

        assertThat(downloadedFile.getName())
                .isEqualTo("sampleFile.jpeg");
    }

    private File getTestFile(String path)
            throws URISyntaxException {

        return new File(
                Objects.requireNonNull(
                        getClass()
                                .getClassLoader()
                                .getResource(path)
                ).toURI()
        );
    }
}