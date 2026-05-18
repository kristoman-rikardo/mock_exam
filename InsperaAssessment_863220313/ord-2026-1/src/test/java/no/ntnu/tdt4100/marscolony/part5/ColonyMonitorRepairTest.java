package no.ntnu.tdt4100.marscolony.part5;

import com.marscolony.part2.HabitatManager;
import com.marscolony.part5.ColonyMonitor;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.part5.IColonyRepairService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

class ColonyMonitorRepairTest {

    private HabitatManager habitatManager;
    private IColonyRepairService repairService;
    private ColonyMonitor monitor;

    @BeforeEach
    void setUp() {
        habitatManager = mock(HabitatManager.class);
        repairService = mock(IColonyRepairService.class);
        monitor = new ColonyMonitor(habitatManager, repairService);
    }

    @Test
    void repairCriticalConditions_delegatesOxygenRepair_forLowOxygen() {
        when(habitatManager.getModuleIds()).thenReturn(List.of("MOD_A"));
        when(habitatManager.getOxygenLevel("MOD_A")).thenReturn(85.0);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of());

        monitor.repairCriticalConditions();

        verify(repairService).repairModuleOxygen(habitatManager, "MOD_A");
    }

    @Test
    void repairCriticalConditions_delegatesSanityRepair_forLowSanity() {
        IColonist colonist = mock(IColonist.class);
        when(colonist.getSanityLevel()).thenReturn(70);

        when(habitatManager.getModuleIds()).thenReturn(List.of("MOD_A"));
        when(habitatManager.getOxygenLevel("MOD_A")).thenReturn(95.0);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(colonist));

        monitor.repairCriticalConditions();

        verify(repairService).repairColonistSanity(habitatManager, "MOD_A", colonist);
    }
}
