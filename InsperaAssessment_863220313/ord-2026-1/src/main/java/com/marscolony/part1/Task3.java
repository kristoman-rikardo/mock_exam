package com.marscolony.part1;

import com.marscolony.part2.Colonist;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.Specialty;


public class Task3 {

    /**
     * Returns the colonist with the lower sanity level (the most vulnerable).
     * If the colonists have equal sanity, {@code colonistA} should be returned.
     *
     * <p>The {@link IColonist} interface implements {@code Comparable<IColonist>}
     * where {@code compareTo} compares by sanity level in <b>ascending</b> order
     * (i.e., returns a negative value when {@code this} colonist has lower sanity).</p>
     *
     * <p>Task: Uncomment the whole method(s) below that satisfy this contract.</p>
     *
     * @param colonistA the first colonist
     * @param colonistB the second colonist
     * @return the colonist with lower sanity, preferring {@code colonistA} on ties
     */

    //public IColonist getMostVulnerable_A(IColonist colonistA, IColonist colonistB) {
      //  return colonistA.compareTo(colonistB) <= 0 ? colonistA : colonistB;
    //}

      // public IColonist getMostVulnerable_B(IColonist colonistA, IColonist colonistB) {
      // return colonistA.compareTo(colonistB) > 0 ? colonistA : colonistB;
   //}

    //public IColonist getMostVulnerable_C(IColonist colonistA, IColonist colonistB) {
      //   return colonistA.getSanityLevel() > colonistB.getSanityLevel() ? colonistA : colonistB;
     //}

    public IColonist getMostVulnerable_D(IColonist colonistA, IColonist colonistB) {
       return colonistB.compareTo(colonistA) >= 0 ? colonistA : colonistB;
     }

     //public IColonist getMostVulnerable_E(IColonist colonistA, IColonist colonistB) {
      //   return colonistB.getSanityLevel() < colonistA.getSanityLevel() ? colonistB : null;
    // }

}
