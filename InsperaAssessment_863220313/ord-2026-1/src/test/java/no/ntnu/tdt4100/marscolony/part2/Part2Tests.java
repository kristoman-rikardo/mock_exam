package no.ntnu.tdt4100.marscolony.part2;

import com.marscolony.part2.Colonist;
import com.marscolony.part2.HabitatManager;
import no.ntnu.tdt4100.Specialty;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Core functionality tests for Part 2 - Mars Colony.
 * Follows the workflow demonstrated in Main.java.
 */
@DisplayName("Mars Colony Part 2 - Core Tests")
class Part2Tests {

    @Nested
    @DisplayName("Colonist Creation")
    class ColonistCreationTests {

        @Test
        @DisplayName("constructor creates object with valid parameters")
        void constructor_createsObject_withValidParameters() {
            Colonist colonist = new Colonist("C001", "Alice", Specialty.ENGINEER, 80);

            assertNotNull(colonist, "Colonist should be created");
            assertEquals("C001", colonist.getId(), "ID should be set correctly");
            assertEquals("Alice", colonist.getName(), "Name should be set correctly");
            assertEquals(Specialty.ENGINEER, colonist.getSpecialty(), "Specialty should be set correctly");
            assertEquals(80, colonist.getSanityLevel(), "Sanity level should be set correctly");
        }

        @Test
        @DisplayName("csv constructor parses valid input")
        void csvConstructor_parsesValidInput() {
            Colonist colonist = new Colonist("C001,Alice,ENGINEER,80");

            assertEquals("C001", colonist.getId());
            assertEquals("Alice", colonist.getName());
            assertEquals(Specialty.ENGINEER, colonist.getSpecialty());
            assertEquals(80, colonist.getSanityLevel());
        }
    }

    @Nested
    @DisplayName("Sanity Management")
    class SanityManagementTests {

        @Test
        @DisplayName("reduceSanity decreases sanity correctly")
        void reduceSanity_withValidAmount_decreasesSanityByAmount() {
            Colonist colonist = new Colonist("C001", "Alice", Specialty.ENGINEER, 80);

            int newSanity = colonist.reduceSanity(20);

            assertEquals(60, newSanity, "Sanity should decrease by 20");
        }

        @Test
        @DisplayName("restoreSanity increases sanity correctly")
        void restoreSanity_withValidAmount_increasesSanityByAmount() {
            Colonist colonist = new Colonist("C001", "Alice", Specialty.ENGINEER, 50);

            int newSanity = colonist.restoreSanity(20);

            assertEquals(70, newSanity, "Sanity should increase by 20");
        }
    }

    @Nested
    @DisplayName("Colonist Comparison")
    class ComparisonTests {

        @Test
        @DisplayName("compareTo orders by sanity ascending")
        void compareTo_withDifferentSanity_ordersAscending() {
            Colonist low = new Colonist("C001", "Alice", Specialty.ENGINEER, 20);
            Colonist high = new Colonist("C002", "Bob", Specialty.DOCTOR, 80);

            assertTrue(low.compareTo(high) < 0, "Lower sanity should come first");
            assertTrue(high.compareTo(low) > 0, "Higher sanity should come last");
        }
    }

    @Nested
    @DisplayName("HabitatManager Constructor")
    class HabitatManagerCreationTests {

        @Test
        @DisplayName("constructor creates habitat with modules")
        void constructor_createsWithModules() {
            HabitatManager manager = new HabitatManager("COLONY_1", Arrays.asList("MODULE_A", "MODULE_B"));

            assertEquals("COLONY_1", manager.getColonyId());
            assertEquals(2, manager.getModuleIds().size());
            assertTrue(manager.getModuleIds().contains("MODULE_A"));
            assertTrue(manager.getModuleIds().contains("MODULE_B"));
        }
    }

    @Nested
    @DisplayName("Colonist Assignment")
    class ColonistAssignmentTests {

        @Test
        @DisplayName("assignColonistToModule creates module if not exists")
        void assignColonistToModule_withNewModule_createsModule() {
            HabitatManager manager = new HabitatManager("COLONY_1", new ArrayList<>());

            Colonist colonist = new Colonist("C001", "Alice", Specialty.ENGINEER, 80);
            manager.assignColonistToModule(colonist, "MODULE_A");

            assertTrue(manager.getModuleIds().contains("MODULE_A"));
        }

        @Test
        @DisplayName("assignColonistToModule adds colonist to module")
        void assignColonistToModule_addsColonistToModule() {
            HabitatManager manager = new HabitatManager("COLONY_1", new ArrayList<>());

            Colonist colonist = new Colonist("C001", "Alice", Specialty.ENGINEER, 80);
            manager.assignColonistToModule(colonist, "MODULE_A");

            assertEquals(1, manager.getColonistsInModule("MODULE_A").size());
            assertTrue(manager.getColonistsInModule("MODULE_A").contains(colonist));
        }

        @Test
        @DisplayName("assignColonistToModule moves colonist between modules")
        void assignColonistToModule_movesColonistBetweenModules() {
            HabitatManager manager = new HabitatManager("COLONY_1", new ArrayList<>());

            Colonist colonist = new Colonist("C001", "Alice", Specialty.ENGINEER, 80);
            manager.assignColonistToModule(colonist, "MODULE_A");
            manager.assignColonistToModule(colonist, "MODULE_B");

            assertTrue(manager.getColonistsInModule("MODULE_A").isEmpty());
            assertTrue(manager.getColonistsInModule("MODULE_B").contains(colonist));
        }

        @Test
        @DisplayName("assignColonistToModule allows multiple colonists in same module")
        void assignColonistToModule_withMultipleColonists_allowsAll() {
            HabitatManager manager = new HabitatManager("COLONY_1", new ArrayList<>());

            Colonist c1 = new Colonist("C001", "Alice", Specialty.ENGINEER, 80);
            Colonist c2 = new Colonist("C002", "Bob", Specialty.DOCTOR, 90);
            manager.assignColonistToModule(c1, "MODULE_A");
            manager.assignColonistToModule(c2, "MODULE_A");

            assertEquals(2, manager.getColonistsInModule("MODULE_A").size());
        }
    }

    @Nested
    @DisplayName("Oxygen Management")
    class OxygenManagementTests {

        @Test
        @DisplayName("getOxygenLevel returns correct level")
        void getOxygenLevel_returnsCorrectLevel() {
            HabitatManager manager = new HabitatManager("COLONY_1", Collections.singletonList("MODULE_A"));

            manager.setOxygenLevel("MODULE_A", 75.0);

            assertEquals(75.0, manager.getOxygenLevel("MODULE_A"), 0.001);
        }

        @Test
        @DisplayName("setOxygenLevel updates existing module")
        void setOxygenLevel_withValidValue_updatesAndReturnsValue() {
            HabitatManager manager = new HabitatManager("COLONY_1", Collections.singletonList("MODULE_A"));

            double actualLevel = manager.setOxygenLevel("MODULE_A", 50.0);

            assertEquals(50.0, actualLevel, 0.001, "Should return the set oxygen level");
        }

        @Test
        @DisplayName("getAllOxygenLevels returns correct levels")
        void getAllOxygenLevels_returnsCorrectLevels() {
            HabitatManager manager = new HabitatManager("COLONY_1", Arrays.asList("MODULE_A", "MODULE_B"));

            manager.setOxygenLevel("MODULE_A", 75.0);
            manager.setOxygenLevel("MODULE_B", 60.0);

            var levels = manager.getAllOxygenLevels();

            assertEquals(75.0, levels.get("MODULE_A"), 0.001);
            assertEquals(60.0, levels.get("MODULE_B"), 0.001);
        }
    }

    @Nested
    @DisplayName("Module Queries")
    class ModuleQueryTests {

        @Test
        @DisplayName("getColonistsInModule returns correct colonists")
        void getColonistsInModule_returnsCorrectColonists() {
            HabitatManager manager = new HabitatManager("COLONY_1", new ArrayList<>());

            Colonist colonist = new Colonist("C001", "Alice", Specialty.ENGINEER, 80);
            manager.assignColonistToModule(colonist, "MODULE_A");

            assertTrue(manager.getColonistsInModule("MODULE_A").contains(colonist));
        }

        @Test
        @DisplayName("getTotalColonistCount returns correct total")
        void getTotalColonistCount_withMultipleModules_returnsCorrectTotal() {
            HabitatManager manager = new HabitatManager("COLONY_1", new ArrayList<>());

            Colonist c1 = new Colonist("C001", "Alice", Specialty.ENGINEER, 80);
            Colonist c2 = new Colonist("C002", "Bob", Specialty.DOCTOR, 90);
            manager.assignColonistToModule(c1, "MODULE_A");
            manager.assignColonistToModule(c2, "MODULE_B");

            assertEquals(2, manager.getTotalColonistCount());
        }
    }
}