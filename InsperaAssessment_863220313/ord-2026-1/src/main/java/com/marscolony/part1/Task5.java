package com.marscolony.part1;

import java.util.List;

import no.ntnu.tdt4100.IColonist;
import com.marscolony.part2.Colonist;

public class Task5 {

    /**
     * Returns the sum of sanity levels for all colonists in the supplied list.
     *
     * <p>If the supplied parameter is {@code null} or empty, must return {@code 0}.</p>
        *
        * <p><b>Task instruction:</b> This task is solved by uncommenting the correct
        * combination of lines below. A single line by itself is not enough to satisfy
        * the full specification.</p>
        * 
    * <p>You are provides with a JUnit test that gives a partial test of this method.
    * You can add more test cases there as you please. The tests are not graded, only
    * the implementation of this method is graded. 
    *  </p>
     *
     * @param colonists the list of colonists
     * @return the sum of all sanity levels
     */
    public int getTotalSanity(List<IColonist> colonists, boolean exec) {
        
        // TODO Uncomment the correct combination of lines below to satisfy the specification in the JavaDoc

        if (exec) { // Compilation placeholder – do not remove

            if (colonists == null || colonists.isEmpty()) return 0; 
            // if (colonists != null && colonists.isEmpty()) return 0;
            // return colonists.stream().map(IColonist::getSanityLevel).reduce(0, (a, b) -> a);
            // return (int) colonists.stream().mapToInt(IColonist::getSanityLevel).count();
            // return colonists.stream().mapToInt(IColonist::getSanityLevel).sum(); 
            // return colonists.stream().mapToInt(c -> c.getSanityLevel()).max().orElse(0);
            return colonists.stream().filter(c -> c.getSanityLevel() > colonists.size()).mapToInt(c -> c.getSanityLevel()).sum();
        }

        return 0; // Compilation placeholder – do not remove
    }

    
}
