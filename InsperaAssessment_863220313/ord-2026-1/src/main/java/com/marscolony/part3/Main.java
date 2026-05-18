package com.marscolony.part3;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.marscolony.part2.Colonist;
import com.marscolony.part2.HabitatManager;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.Specialty;
import no.ntnu.tdt4100.part3.AbstractCrisis;
import no.ntnu.tdt4100.part3.ColonyManagementException;

/**
 * Demonstration of Part 3: Inheritance and Complex Collections.
 * 
 * This showcases:
 * - Creating crises using constructors
 * - Creating crises using CrisisFactory.fromString()
 * - Registering crises with CrisisRegistry
 * - Applying crises to colonists
 * - Resolving crises
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("Lets make some crises through the constructors, and show one of them:");
        OxygenLeak leak = new OxygenLeak("MODULE_A", "Main airlock failure");
        IsolationEvent isolation = new IsolationEvent("MODULE_A", "Communication system offline");
        System.out.println("   Created: " + leak);
        System.out.println("   Severity: " + leak.getSeverity());

        System.out.println("\nNow we do it the cool way, Factory style:");
        AbstractCrisis crisisFromFactory = CrisisFactory.fromString(
            "OXYGEN_LEAK,MODULE_B,Hull breach detected");
        System.out.println("    Did it work: " + crisisFromFactory);

        System.out.println("\nPart 3 is really about registering the crises:");
        CrisisRegistry.registerCrisis("MODULE_A", leak);
        CrisisRegistry.registerCrisis("MODULE_A", isolation);
        CrisisRegistry.registerCrisis("MODULE_B", crisisFromFactory);
        System.out.println("   Total crises: " + CrisisRegistry.getTotalCrisisCount());

        System.out.println("\nCan I get the crises for a module back from the registry?");
        System.out.println("   Crises in MODULE_A: " + String.join(", ", CrisisRegistry.getCrisesForModule("MODULE_A").stream()
            .map(c -> c.getClass().getSimpleName()).toList()));

        System.out.println("\nBad news: Applying crisis to colonists. Prepare 2 subjects:");
        Colonist engineer = new Colonist("C001", "Engineer", Specialty.ENGINEER, 80);
        Colonist doctor = new Colonist("C002", "Doctor", Specialty.DOCTOR, 80);

        Collection<IColonist> colonists = Arrays.asList(engineer, doctor);
        System.out.println("    Before: Engineer " + engineer.getSanityLevel() +
                         ", Doctor " + doctor.getSanityLevel());

        HabitatManager habitat = new HabitatManager("Demo Colony", List.of("MODULE_A"));
        colonists.forEach(c -> habitat.assignColonistToModule(c, "MODULE_A"));

        // The following line is where stuff happens.
        CrisisRegistry.applyCrisesToColonists(habitat, "MODULE_A");
        System.out.println("   After: Engineer " + engineer.getSanityLevel() +
                         ", Doctor " + doctor.getSanityLevel());

        System.out.println("\nDid I rememeber to code how to resolve crises:");

        // ONLY REMOVE THIS AFTER CrisisRegistry.getCrisesForModule IS IMPLEMENTED
         try {
             System.out.println("   Crises before resolution: " + 
                              CrisisRegistry.getCrisesForModule("MODULE_A").size());
             CrisisRegistry.resolveCrisis("MODULE_A", leak);
             System.out.println("   Resolved successfully!");
             System.out.println("   Remaining crises: " + 
                              CrisisRegistry.getCrisesForModule("MODULE_A").size());
         } catch (ColonyManagementException e) {
             System.out.println("   Error: " + e.getMessage());
         }

        CrisisRegistry.clearAllCrises();
    }
}