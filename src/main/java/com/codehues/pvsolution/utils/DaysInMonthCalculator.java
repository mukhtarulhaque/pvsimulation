package com.codehues.pvsolution.utils;

import java.time.YearMonth;

public class DaysInMonthCalculator {
	/**
     * Finds the number of days in a given month of a specific year.
     *
     * @param year  The year (e.g., 2025).
     * @param month The month (1 for January, 12 for December).
     * @return The number of days in the month, or -1 if the inputs are invalid.
     */
    public static int getNumberOfDaysInMonth(int year, int month) {
        try {
            YearMonth yearMonth = YearMonth.of(year, month);
            return yearMonth.lengthOfMonth(); // Returns the number of days in the specified month
        } catch (Exception e) {
            // Handle invalid inputs, such as invalid month or year
            System.err.println("Invalid input: " + e.getMessage());
            return -1;
        }
    }

//    public static void main(String[] args) {
//        int year = 2024; // Example year
//        int month = 2;   // February
//
//        int daysInMonth = getNumberOfDaysInMonth(year, month);
//
//        if (daysInMonth != -1) {
//            System.out.println("The number of days in " + month + "/" + year + " is " + daysInMonth + ".");
//        } else {
//            System.out.println("Invalid input.");
//        }
//    }

}
