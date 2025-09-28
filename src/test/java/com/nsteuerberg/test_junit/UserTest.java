package com.nsteuerberg.test_junit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    void groupedAssertions() {
        User user = new User(
                "Nico",
                "Steuerberg",
                22
        );

        assertAll(
                "User attributes",
                () -> assertEquals("Nico", user.getName()),
                () -> assertEquals("Steuerberg", user.getLastName(), "Last Name"),
                () -> assertEquals(22, user.getAge(), "Age")
        );

    }
}
