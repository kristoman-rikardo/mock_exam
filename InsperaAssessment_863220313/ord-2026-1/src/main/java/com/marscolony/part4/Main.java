package com.marscolony.part4;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import com.marscolony.part2.HabitatManager;
import com.marscolony.part3.CrisisRegistry;

/**
 * Demonstration program for the {@link ColonyDataReader}.
 *
 * <p>Loads colony data from {@value #COLONY_DATA_RESOURCE} and displays the
 * loaded colonists, modules, and crises. The resource file is located at
 * {@code src/test/resources/colony_data.txt}.</p>
 *
 * <p><strong>Note:</strong> This program requires valid student
 * implementations from {@link com.marscolony.part2} and
 * {@link com.marscolony.part3} to function correctly.</p>
 */
public class Main {

    private static final String COLONY_DATA_RESOURCE = "colony_data.txt";

    public static void main(String[] args) {
        System.out.println("=== Mars Colony Data Loader ===\n");

        HabitatManager habitat = new HabitatManager("MARS_COLONY", new ArrayList<>());
        ColonyDataReader reader = new ColonyDataReader(habitat);

        try {
            String filePath = "src/test/resources/" + COLONY_DATA_RESOURCE;
            System.out.println("Loading from " + filePath + "...");
            reader.readFromFile(filePath); // This method is provided as-is.

            System.out.println("\nManaged to read file and populate the habitat with:");
            for (String moduleId : habitat.getModuleIds()) {
                var colonists = habitat.getColonistsInModule(moduleId);
                if (!colonists.isEmpty()) {
                    System.out.println("Module " + moduleId + ":");
                    for (var colonist : colonists) {
                        System.out.println(
                            "  - " + colonist);
                    }
                }
            }

            System.out.println("\nDid we register any crises?");
            System.out.println("Remember that some tests fail if you use CrisisRegistry.registerCrisis()"+ 
                "instead of CrisisFactory.fromString(), but here it doesnt matter.");
            var modulesWithCrises = CrisisRegistry.getAllModulesWithCrises();
            if (modulesWithCrises.isEmpty()) {
                System.out.println("No crises registered, that's not really what the file says.");
            } else {
                for (String moduleId : modulesWithCrises) {
                    var crises = CrisisRegistry.getCrisesForModule(moduleId);
                    System.out.println("Module " + moduleId + ":");
                    for (var crisis : crises) {
                        System.out.println("  - " + crisis.getClass().getSimpleName()
                            + " (severity: " + crisis.getSeverity() + ")");
                    }
                }
            }

            System.out.println("\nOkay, let's summarize. In total we got:");
            System.out.println("Total modules: " + habitat.getModuleIds().size());
            System.out.println("Total colonists: " + habitat.getTotalColonistCount());
            System.out.println("Total crises: " + CrisisRegistry.getTotalCrisisCount());

        } catch (IOException e) {
            System.err.println("Error reading data file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
