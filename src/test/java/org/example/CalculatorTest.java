package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        int expected = 8;
        int actual = calculator.add(5, 3);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void testSubtract() {
        int expected = -4;
        int actual = calculator.subtract(3, 7);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void testMultiply() {
        int expected = 0;
        int actual = calculator.multiply(15, 0);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void testIsEvenWithOddNumber() {
        var actual = calculator.isEven(7);

        Assertions.assertFalse(actual);
    }

    @Test
    void testIsEvenWithEvenNumber() {
        boolean actual = calculator.isEven(8);

        Assertions.assertTrue(actual);
    }

    @Test
    void testDivide() {
        int expected = 5;
        int actual = calculator.divide(20, 4);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void testDivideByZero() {
        Assertions.assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 8, 0, -6})
    void testEvenNumbers(int number) {
        var actual = calculator.isEven(number);
        Assertions.assertTrue(actual);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 7, -5, -9})
    void testNotEvenNumbers(int number) {
        var actual = calculator.isEven(number);
        Assertions.assertFalse(actual);
    }

    @ParameterizedTest
    @CsvSource({
            "5, 3, 8",
            "-5, 3, -2",
            "0, 0, 0",
            "-4, -6, -10"
    })
    void testAddWithDifferentNumbers(int a, int b, int expected) {
    int actual = calculator.add(a, b);
    Assertions.assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, 5",
            "3, 7, -4",
            "0, 0, 0",
            "-5, -3, -2",
            "-10, 5, -15"
    })
    void testSubtractWithDifferentNumbers(int a, int b, int expected) {
        int actual = calculator.subtract(a, b);
        Assertions.assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "10, 10, 100",
            "-5, 7, -35",
            "-2, -4, 8",
            "33, 0, 0",
            "0, 5, 0",
            "14, 1, 14"
    })
    void testMultiplyWithDifferentNumbers(int a, int b, int expected){
        int actual = calculator.multiply(a, b);
        Assertions.assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "22, 2, 11",
            "-10, 5, -2",
            "-18, -6, 3",
            "0, 4, 0",
            "19, 1, 19",
            "10, 4, 2",
            "-16, 3, -5",
            "10, 100, 0"
    })
    void testDivideWithDifferentNumbers(int a, int b, int expected){
        int actual = calculator.divide(a, b);
        Assertions.assertEquals(expected, actual);
    }

}
