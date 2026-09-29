package com.dydko.tests;

import com.dydko.pages.PracticeFormPage;
import org.junit.jupiter.api.Test;

import java.util.List;

class PracticeFormTest {

    private final PracticeFormPage page =
            new PracticeFormPage();

    @Test
    void shouldFillPracticeForm() {
        page.open();
        page.form()
                .setFirstName("Mirek")
                .setLastName("Dyduch")
                .setEmail("mirek@example.com")
                .selectGender("Male")
                .setMobile("501234567")
                .setSubjects(List.of(
                        "Maths",
                        "English"
                ))
                .selectHobby("Sports");
    }
}