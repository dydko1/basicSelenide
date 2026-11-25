package com.dydko.tests;

import com.dydko.mappers.UserMapper1;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class UserMapper1Test {

    @Test
    void shouldThrowExceptionWhenRowIsNull() {

        UserMapper1 mapper = new UserMapper1();

        assertThatThrownBy(() -> mapper.toUser(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Row cannot be null");
    }

    @Test
    void shouldThrowExceptionWhenRowsAreNull() {

        UserMapper1 mapper = new UserMapper1();

        assertThatThrownBy(() -> mapper.toUsers(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Rows cannot be null");
    }
}
