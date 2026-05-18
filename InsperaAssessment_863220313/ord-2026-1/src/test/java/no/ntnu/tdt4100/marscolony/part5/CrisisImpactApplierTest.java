package no.ntnu.tdt4100.marscolony.part5;

import com.marscolony.part3.OxygenLeak;
import com.marscolony.part5.CrisisImpactApplier;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

class CrisisImpactApplierTest {

    private IHabitatManager habitatManager;
    private IColonist colonist1;
    private IColonist colonist2;
    private CrisisImpactApplier applier;

    @BeforeEach
    void setUp() {
        habitatManager = mock(IHabitatManager.class);
        colonist1 = mock(IColonist.class);
        colonist2 = mock(IColonist.class);
        applier = new CrisisImpactApplier(habitatManager);
    }

    @Test
    void onCrisis_withOxygenLeak_reducesOxygen() {
        when(habitatManager.getOxygenLevel("MOD_A")).thenReturn(100.0);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of());

        OxygenLeak leak = mock(OxygenLeak.class);
        when(leak.getSeverity()).thenReturn(20);

        applier.onCrisis("MOD_A", leak);

        verify(habitatManager).setOxygenLevel("MOD_A", 80.0);
    }

    @Test
    void onCrisis_withOxygenLeak_doesNotClampReliesOnHabitatManager() {
        when(habitatManager.getOxygenLevel("MOD_A")).thenReturn(10.0);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of());

        OxygenLeak leak = mock(OxygenLeak.class);
        when(leak.getSeverity()).thenReturn(20);

        applier.onCrisis("MOD_A", leak);

        verify(habitatManager).setOxygenLevel("MOD_A", -10.0);
    }

    @Test
    void onCrisis_affectsAllColonistsInModule() {
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(colonist1, colonist2));

        no.ntnu.tdt4100.part3.AbstractCrisis crisis = mock(no.ntnu.tdt4100.part3.AbstractCrisis.class);
        applier.onCrisis("MOD_A", crisis);

        verify(crisis).affectColonist(colonist1);
        verify(crisis).affectColonist(colonist2);
    }

    @Test
    void onCrisis_doesBoth_forOxygenLeak_withColonists() {
        when(habitatManager.getOxygenLevel("MOD_A")).thenReturn(100.0);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(colonist1));

        OxygenLeak leak = mock(OxygenLeak.class);
        when(leak.getSeverity()).thenReturn(20);

        applier.onCrisis("MOD_A", leak);

        verify(habitatManager).setOxygenLevel("MOD_A", 80.0);
        verify(leak).affectColonist(colonist1);
    }
}
