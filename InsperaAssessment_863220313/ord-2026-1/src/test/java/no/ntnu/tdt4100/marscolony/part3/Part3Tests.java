package no.ntnu.tdt4100.marscolony.part3;

import com.marscolony.part3.CrisisFactory;
import com.marscolony.part3.CrisisRegistry;
import com.marscolony.part3.IsolationEvent;
import com.marscolony.part3.OxygenLeak;
import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;
import no.ntnu.tdt4100.Specialty;
import no.ntnu.tdt4100.marscolony.base.IsolatedTest;
import no.ntnu.tdt4100.part3.AbstractCrisis;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Curated integration tests for Part 3 (~200 complexity points).
 * Mirrors the flow demonstrated in com.marscolony.part3.Main.main:
 * construct -> factory-create -> register -> apply-effects.
 */
@DisplayName("Part 3 Integration Tests")
class Part3Tests extends IsolatedTest {

    @BeforeEach
    void setUp() {
        CrisisRegistry.clearAllCrises();
    }

    // 5 pts — construct crisis directly
    @Test
    @DisplayName("OxygenLeak severity is 20")
    void constructor_withValidInput_setsSeverityTo20() {
        OxygenLeak leak = new OxygenLeak("MODULE_A", "Main airlock failure");

        assertEquals(20, leak.getSeverity());
    }

    // 5 pts — construct crisis directly
    @Test
    @DisplayName("IsolationEvent severity is 10")
    void constructor_withValidInput_setsSeverityTo10() {
        IsolationEvent event = new IsolationEvent("MODULE_B", "Communication system offline");

        assertEquals(10, event.getSeverity());
    }

    // 15 pts — factory creates correct type from string
    @Test
    @DisplayName("Factory creates OxygenLeak from string")
    void fromString_withOxygenLeakType_createsOxygenLeak() {
        AbstractCrisis crisis = CrisisFactory.fromString("OXYGEN_LEAK,MODULE_B,Hull breach detected");

        assertNotNull(crisis);
        assertTrue(crisis instanceof OxygenLeak);
        assertEquals("MODULE_B", crisis.getModuleId());
    }

    // 10 pts — factory rejects unknown type
    @Test
    @DisplayName("Factory throws for unknown crisis type")
    void fromString_withUnknownType_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> CrisisFactory.fromString("UNKNOWN_TYPE,MODULE_A,Description"));
    }

    // 20 pts — register a crisis to a module
    @Test
    @DisplayName("Registering a crisis adds it to the module")
    void registerCrisis_withValidCrisis_addsToModule() {
        AbstractCrisis crisis = CrisisFactory.fromString("OXYGEN_LEAK,MODULE_A,Hull breach");

        CrisisRegistry.registerCrisis("MODULE_A", crisis);

        assertEquals(1, CrisisRegistry.getTotalCrisisCount());
        assertTrue(CrisisRegistry.getAllModulesWithCrises().contains("MODULE_A"));
    }

    // 10 pts — baseline state check
    @Test
    @DisplayName("Total crisis count is 0 when empty")
    void getTotalCrisisCount_withEmptyRegistry_returnsZero() {
        assertEquals(0, CrisisRegistry.getTotalCrisisCount());
    }

    // 100 pts — template method with specialty modifiers
    @Test
    @DisplayName("IsolationEvent reduces sanity by 15 for DOCTOR specialty")
    void affectColonist_withDoctorSpecialty_reducesSanityBy15() {
        IsolationEvent event = new IsolationEvent("MODULE_B", "Comms blackout");
        IColonist mockColonist = mock(IColonist.class);
        when(mockColonist.getSpecialty()).thenReturn(Specialty.DOCTOR);

        event.affectColonist(mockColonist);

        // Verify: severity 10 × modifier 1.5 = 15
        verify(mockColonist).reduceSanity(15);
    }

    // 35 pts — apply multiple crises to all colonists in module
    @Test
    @DisplayName("All crises affect all colonists in module")
    void applyCrisesToColonists_withMultipleCrises_affectsEachColonistForEachCrisis() {
        IHabitatManager manager = mock(IHabitatManager.class);
        IColonist c1 = mock(IColonist.class);
        IColonist c2 = mock(IColonist.class);
        when(c1.getSpecialty()).thenReturn(Specialty.ENGINEER);
        when(c2.getSpecialty()).thenReturn(Specialty.PILOT);
        when(manager.getColonistsInModule("MODULE_A")).thenReturn(List.of(c1, c2));

        AbstractCrisis leak = spy(CrisisFactory.fromString("OXYGEN_LEAK,MODULE_A,Hull breach"));
        AbstractCrisis isolation = spy(CrisisFactory.fromString("ISOLATION_EVENT,MODULE_A,Blackout"));

        CrisisRegistry.registerCrisis("MODULE_A", leak);
        CrisisRegistry.registerCrisis("MODULE_A", isolation);

        CrisisRegistry.applyCrisesToColonists(manager, "MODULE_A");

        verify(leak).affectColonist(c1);
        verify(leak).affectColonist(c2);
        verify(isolation).affectColonist(c1);
        verify(isolation).affectColonist(c2);
    }
}
