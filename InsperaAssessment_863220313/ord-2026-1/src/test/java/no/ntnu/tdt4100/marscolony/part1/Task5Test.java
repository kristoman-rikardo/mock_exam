package no.ntnu.tdt4100.marscolony.part1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;

import no.ntnu.tdt4100.IColonist;

public class Task5Test {

    private final com.marscolony.part1.Task5 task = new com.marscolony.part1.Task5();

    /**
     * Creates a mock IColonist with the specified sanity level.
     * @param sanity
     * @return a mock IColonist with getSanityLevel() returning the specified sanity value
     */
    private static IColonist colonistWithSanity(int sanity) {
        IColonist c = mock(IColonist.class);
        when(c.getSanityLevel()).thenReturn(sanity);
        return c;
    }

    /**
     * Test that validates that the implementation of getTotalSanity matches the
     * specification in the JavaDoc for the chosen combination of lines.
     * 
     * It does not need a IColonist implementation, since it uses Mockito to create
     * mock IColonist objects with specified sanity levels. 
     * 
     * The test is not exhaustive, and you can add more test cases if you want.
     * see the given lines for how to create more test cases. 
     * The tests are not graded, only the implementation of the method is graded.
     */
    @Test
    void getTotalSanity_should_matchSpecification_forChosenCombination() {
        IColonist a = colonistWithSanity(50);
        // Add colonists for more test caese if you want

        List<IColonist> firstGroup = List.of(a);
        // Add more groups if you want 

        assertEquals(50, task.getTotalSanity(firstGroup, true));
        // Add more assertions if you want
    }
}