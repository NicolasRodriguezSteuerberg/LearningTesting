package com.nsteuerberg.test_junit;

import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

public class CalculatorTest {
    Calculator calculator;

    @BeforeEach
    void setup() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Simple add")
    void testAdd() {
        assertEquals(3, calculator.add(1, 2), "Regular add should work");
    }

    @DisplayName("Ensure correct mutliplying of 0")
    @RepeatedTest(5)
    void multiply(){
        assertEquals(0, calculator.multiply(4, 0), "Multiply with zero should be zero");
    }

    @Test
    @DisplayName("Ensure correct function of dividing")
    void testDivide() {
        Throwable exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(1, 0)
        );
        assertEquals("Divider can't be zero", exception.getMessage());

    }

    @TestFactory
    @DisplayName("Test different multiplty operations")
    Stream<DynamicTest> testDifferentMultiplyOperations() {
        int [][] data = new int[][] {
                {1, 2, 2},
                {3, 2, 6},
                {10, 0, 0},
                {0, 2, 0},
                {7, 5, 35}
        };

        return Arrays.stream(data).map(entry -> {
            int m1 = entry[0];
            int m2 = entry[1];
            int expected = entry[2];
            return dynamicTest(
                    m1 + " * " + m2 + " = " + expected,
                    () -> {
                        assertEquals(expected, calculator.multiply(m1, m2));
                    }
            );
        });

    }

}
