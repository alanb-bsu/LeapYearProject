package edu.bsu.cs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LeapYearCalculatorTest {

    @Test
    public void testFizzBuzz() {
        LeapYearCalculator calc = new LeapYearCalculator();
        Assertions.assertEquals(calc.checkFizzBuzz(3), "Fizz");
        Assertions.assertEquals(calc.checkFizzBuzz(5), "Buzz");
        Assertions.assertEquals(calc.checkFizzBuzz(15), "FizzBuzz");
        Assertions.assertEquals(calc.checkFizzBuzz(0), "0");

    }

    @Test
    public void test2024IsLeapYear() {
        Assertions.assertFalse(new LeapYearCalculator().isLeapYear(2019));
        Assertions.assertTrue(new LeapYearCalculator().isLeapYear(2020));
        Assertions.assertFalse(new LeapYearCalculator().isLeapYear(2021));
        Assertions.assertFalse(new LeapYearCalculator().isLeapYear(2022));
        Assertions.assertFalse(new LeapYearCalculator().isLeapYear(2023));
        Assertions.assertTrue(new LeapYearCalculator().isLeapYear(2024));
    }

}
