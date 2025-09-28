package com.nsteuerberg.test_junit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class TimeoutsTest {

    Timeouts timeouts;

    @BeforeEach
    void setup() {
        timeouts = new Timeouts();
    }

    //@Test
    @DisplayName("Timeout")
    void timeoutTestFailure() {
        assertAll(
                "timeouts",
                () -> assertTimeout(
                        Duration.ofSeconds(1),
                        () -> timeouts.doSomething()
                ),
                () -> assertTimeout(
                        Duration.ofSeconds(3),
                        () -> timeouts.doSomething()
                )
        );
    }

    @Test
    @DisplayName("Timeout with return")
    void testTimeoutWithReturn() {
        String res = assertTimeout(
                Duration.ofSeconds(3),
                () -> timeouts.getName()
        );
        assertEquals("hola", res);
    }
}
