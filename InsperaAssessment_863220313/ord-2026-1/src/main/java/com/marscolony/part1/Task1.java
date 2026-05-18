package com.marscolony.part1;

public class Task1 {

    /**
     * Returns {@code true} if the given year is a leap year, {@code false} otherwise.
     *
     * <p>A year is a leap year if:</p>
     * <ul>
     *   <li>It is divisible by 4, AND</li>
     *   <li>It is NOT divisible by 100, OR it is also divisible by 400</li>
     * </ul>
     *
     * <p>Examples:</p>
     * <pre>{@code
     * isLeapYear(2000) → true   (divisible by 400)
     * isLeapYear(1900) → false  (divisible by 100 but not by 400)
     * isLeapYear(2024) → true   (divisible by 4, not by 100)
     * isLeapYear(2023) → false  (not divisible by 4)
     * }</pre>
     *
     * @param year the year to check
     * @return {@code true} if {@code year} is a leap year
     */
    public boolean isLeapYear(int year) {
       // TODO Uncomment one line that return value as specified in the JavaDoc
        // there can be more than one correct line, but uncomment only one of them
        if (true) { // Compilation placeholder – do not remove
            return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
            // return year % 4 == 0;
            // return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
            // return year % 4 == 0 && year % 100 == 0;
            // return year % 4 == 0 && year % 100 != 0 && year % 400 == 0;
            // return year % 400 == 0 && year % 100 != 0 || year % 4 == 0;
        }
        return false; // Compilation placeholder – do not remove
    }

    public static void main(String[] args) {
        // You can use this main method to test your answer
        Task1 task = new Task1();
        System.out.println(task.isLeapYear(2000)); // Expected: true
    }
}
