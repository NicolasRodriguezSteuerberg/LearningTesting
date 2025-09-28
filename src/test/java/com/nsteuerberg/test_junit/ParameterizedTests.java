package com.nsteuerberg.test_junit;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParameterizedTests {
    public static int[][] data () {
        return new int[][] {
                {1, 2, 2},
                {3, 2, 6},
                {10, 0, 0},
                {0, 2, 0},
                {7, 5, 35}
        };
    }

    @ParameterizedTest
    @MethodSource(value = "data")
    // Se llama por cada valor del metodo de data()
    void testParameterized(int[] data) {
        Calculator calculator = new Calculator();
        int m1 = data[0];
        int m2 = data[1];
        int expected = data[2];
        assertEquals(expected, calculator.multiply(m1, m2));
    }

}
