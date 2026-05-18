package com.marscolony.part2;

import java.util.Arrays;
import java.util.List;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.Specialty;

/**
 * Simple demonstration of how to use the HabitatManager with the Module class.
 * This is a getting started example for students.
 */
public class Main {

    public static void main(String[] args) {

        List<String> moduleIds = Arrays.asList("MODULE_A", "MODULE_B", "MODULE_C");
        HabitatManager habitat = new HabitatManager("MARS_COLONY_01", moduleIds);
        
        System.out.println("I made a habitat from part2: " + habitat.getColonyId());
        System.out.println("It should have three modules: " + habitat.getModuleIds());
        System.out.println();

        Colonist alice = new Colonist("C001", "Alice", Specialty.ENGINEER, 85);
        Colonist bob = new Colonist("C002", "Bob", Specialty.PILOT, 90);
        Colonist carol = new Colonist("C003", "Carol", Specialty.DOCTOR, 75);
        Colonist david = new Colonist("C004", "David", Specialty.BOTANIST, 80);

        System.out.println("Created colonists, here's one of them!");
        System.out.println("  - " + alice.getName() + " (" + alice.getSpecialty() + ")");

        System.out.println("\nStuffing colonists into modules...");
        habitat.assignColonistToModule(alice, "MODULE_A");
        habitat.assignColonistToModule(bob, "MODULE_A");
        habitat.assignColonistToModule(carol, "MODULE_B");
        habitat.assignColonistToModule(david, "MODULE_C");

        System.out.println();

        System.out.println("Did we push the colonists into the correct modules, or at all?");
        for (String moduleId : habitat.getModuleIds()) {
            var colonists = habitat.getColonistsInModule(moduleId);
            System.out.println("  " + moduleId + ": " + colonists.size() + " colonist(s)");
            if (!colonists.isEmpty()) {
                for (var colonist : colonists) {
                    System.out.println("    - " + colonist.getName() + " (" + colonist.getSpecialty() + ")");
                }
            }
        }
        System.out.println();

        System.out.println("Yeah - modules have oxygen levels, remember! They should start at 100:");
        for (String moduleId : habitat.getModuleIds()) {
            double oxygen = habitat.getOxygenLevel(moduleId);
            System.out.println("  " + moduleId + ": " + oxygen + "%");
        }
        System.out.println();

        System.out.println("Someone took a breath! Simulating oxygen leak in MODULE_A...");
        habitat.setOxygenLevel("MODULE_A", 65.5);
        System.out.println("MODULE_A oxygen level should now be reduced: " + habitat.getOxygenLevel("MODULE_A"));
        System.out.println();

        System.out.println("Did I make it possible for Alice to be moved from MODULE_A to MODULE_B...");
        habitat.assignColonistToModule(alice, "MODULE_B");
        
        System.out.println("MODULE_A now contains " + 
            String.join(", ", habitat.getColonistsInModule("MODULE_A").stream().map(IColonist::getName).toList()));
        System.out.println("MODULE_B now contains " + 
            String.join(", ", habitat.getColonistsInModule("MODULE_B").stream().map(IColonist::getName).toList()));
        System.out.println();

        System.out.println("So what did we end up with...");

        System.out.println("Total colonists: " + habitat.getTotalColonistCount());
        System.out.println("Total modules: " + habitat.getModuleIds().size());
        System.out.println("Habitat: " + habitat);
    }
}