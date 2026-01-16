package edu.bsu.cs;

public class LeapYearCalculator {

    public boolean isLeapYear(int year) {
        if(isDivisible(year, 4)) {
            return !isDivisible(year, 100);
        }

        return isDivisible(year, 100) && isDivisible(year, 400);
    }

    public String checkFizzBuzz(int num) {
        String temp = num + "";
        if(isDivisible(num, 3)) {
            temp = "Fizz";
            if(isDivisible(num, 5)) {
                temp += "Buzz";
            }
        }
        else if(isDivisible(num,5)) {
            temp = "Buzz";
        }
        return temp;
    }

    boolean isDivisible(int check, int by) {
        return check != 0 && by != 0 && check % by == 0;
    }
}
