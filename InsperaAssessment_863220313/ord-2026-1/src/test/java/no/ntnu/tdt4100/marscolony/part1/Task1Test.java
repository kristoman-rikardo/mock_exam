package no.ntnu.tdt4100.marscolony.part1;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class Task1Test {

    private final com.marscolony.part1.Task1 task = new com.marscolony.part1.Task1();

    @Test
    void isLeapYear_should_correctlyImplementLeapYearLogic() {
        // This test validates that one of the two correct implementations is selected
        // It covers all four categories of the leap year rule in a single test
        assertTrue(task.isLeapYear(2000),   "2000 is divisible by 400");
        assertFalse(task.isLeapYear(1900),  "1900 is divisible by 100 but not 400");
        assertTrue(task.isLeapYear(2024),   "2024 is divisible by 4 but not 100");
        assertFalse(task.isLeapYear(2023),  "2023 is not divisible by 4");
    }
}
