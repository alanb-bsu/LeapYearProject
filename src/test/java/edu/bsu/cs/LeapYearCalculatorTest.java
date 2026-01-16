package edu.bsu.cs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LeapYearCalculatorTest {

    @Test
    public void testFizzBuzz() {
        LeapYearCalculator calc = new LeapYearCalculator();
        Assertions.assertEquals("Fizz", calc.checkFizzBuzz(3));
        Assertions.assertEquals("Buzz", calc.checkFizzBuzz(5));
        Assertions.assertEquals("FizzBuzz", calc.checkFizzBuzz(15));
        Assertions.assertEquals("0", calc.checkFizzBuzz(0));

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
