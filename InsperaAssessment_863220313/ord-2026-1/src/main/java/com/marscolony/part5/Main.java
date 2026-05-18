package com.marscolony.part5;

import com.marscolony.part2.HabitatManager;
import com.marscolony.part3.CrisisRegistry;
import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.part5.BasicRepairService;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates the Part 5 crisis-monitor-colony system end-to-end.
 *
 * <p>As with all Main classes: remember that these test the integration of the components.</p>
 * <p>Unless the used methods in other classes are implemented correctly, this will fail.</p>
*
 * <p>What this demo does:</p>
 * <ol>
 *   <li>Creates a {@link HabitatManager} with three modules</li>
 *   <li>Loads colonist and crisis data from {@code src/test/resources/colony_data.txt}
 *       using {@link ColonyMonitor#loadScenario(String)}</li>
 *   <li>Prints the colony state before any crises are applied</li>
 *   <li>Registers {@link CrisisImpactApplier} listener (applies oxygen/sanity damage)</li>
 *   <li>Calls {@link ColonyMonitor#checkColonyStatus()} which iterates all crises,
 *       notifies listeners, then removes each crisis</li>
 *   <li>Prints the colony state after crises are resolved</li>
 * </ol>
 */
public class Main {

    public static void main(String[] args) throws Exception {
        // Clear any leftover state from previous runs (CrisisRegistry is static)
        CrisisRegistry.clearAllCrises();

        HabitatManager habitat = new HabitatManager("Mars Colony Alpha",
                List.of("MODULE_A", "MODULE_B", "MODULE_C"));

        // Swap these out should result in somewhat rent results in the end.
        ColonyMonitor monitor = new ColonyMonitor(habitat);
        // ColonyMonitor monitor = new ColonyMonitor(habitat, new SpecialistRepairService());
        // ColonyMonitor monitor = new ColonyMonitor(habitat, new BasicRepairService());

        String dataFile = "src/test/resources/colony_data.txt";
        monitor.loadScenario(dataFile);


        System.out.println("File read, containing:");
        printColonyState(habitat);

        CrisisImpactApplier impactApplier = new CrisisImpactApplier(habitat);
        monitor.addListener(impactApplier);

        System.out.println("\nIf the number of listeners to the right equals 1, I am happy: " + monitor.getNumberOfListeners());

        // With this small call all crises should be applied to the proper habitats and colonists
        monitor.checkColonyStatus();

        System.out.println("So what's up with the colony after the crises have been applied?");
        printColonyState(habitat);

        System.out.println("\nDid we at least get rid of all crises? Please be 0: " + CrisisRegistry.getTotalCrisisCount());

        monitor.repairCriticalConditions();

        System.out.println("Tell me we could repair at least something:");
        printColonyState(habitat);
    }

    private static void printColonyState(HabitatManager habitat) {
        System.out.println("Colony: " + habitat.getColonyId());
        for (String moduleId : habitat.getModuleIds()) {
            double oxygen = habitat.getOxygenLevel(moduleId);
            System.out.printf("  %s: oxygen=%.1f%%", moduleId, oxygen);
            List<String> names = new ArrayList<>();
            for (IColonist c : habitat.getColonistsInModule(moduleId)) {
                names.add(c.getName() + "(" + c.getSanityLevel() + ")");
            }
            if (!names.isEmpty()) {
                System.out.print(", colonists=[" + String.join(", ", names) + "]");
            }
            System.out.println();
        }
    }
}
