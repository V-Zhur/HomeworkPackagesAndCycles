package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

public class VacationCalculatorTest {

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/vacation-test-data.csv")
    void testFirst(int expected, int income, int expenses, int threshold) {
        VacationCalculator calculator = new VacationCalculator();
        int actual = calculator.calculate(income, expenses, threshold);
        Assertions.assertEquals(expected, actual);
    }

}
