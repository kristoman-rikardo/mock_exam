package no.ntnu.tdt4100.marscolony.part5;

import com.marscolony.part3.CrisisRegistry;
import com.marscolony.part5.ColonyMonitor;

import no.ntnu.tdt4100.Specialty;
import no.ntnu.tdt4100.part3.AbstractCrisis;
import no.ntnu.tdt4100.part5.IColonyListener;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
class ColonyMonitorTest {

    private ColonyMonitor monitor;

    @BeforeEach
    void setUp() {
        CrisisRegistry.clearAllCrises();
        monitor = new ColonyMonitor();
    }

    @AfterEach
    void tearDown() {
        CrisisRegistry.clearAllCrises();
    }

    /** Creates a real crisis with predictable behavior (no dependency on student subclasses). */
    private static AbstractCrisis makeCrisis(String moduleId, String description) {
        return new AbstractCrisis(moduleId, description) {
            @Override public int getSeverity() { return 10; }
            @Override protected Map<Specialty, Double> getSpecialtyModifiers() {
                return Collections.emptyMap();
            }
        };
    }

    @Test
    void addListener_shouldIncreaseNumberOfListeners() {
        IColonyListener listener = mock(IColonyListener.class);
        monitor.addListener(listener);
        assertThat(monitor.getNumberOfListeners()).isEqualTo(1);
    }

    @Test
    void addListener_shouldNotAddDuplicate() {
        IColonyListener listener = mock(IColonyListener.class);
        monitor.addListener(listener);
        monitor.addListener(listener);
        assertThat(monitor.getNumberOfListeners()).isEqualTo(1);
    }

    @Test
    void removeListener_shouldDecreaseNumberOfListeners() {
        IColonyListener listener = mock(IColonyListener.class);
        monitor.addListener(listener);
        monitor.removeListener(listener);
        assertThat(monitor.getNumberOfListeners()).isEqualTo(0);
    }

    @Test
    void getListeners_shouldReturnAllRegisteredListeners() {
        IColonyListener l1 = mock(IColonyListener.class);
        IColonyListener l2 = mock(IColonyListener.class);
        monitor.addListener(l1);
        monitor.addListener(l2);
        int count = 0;
        for (var it = monitor.getListeners(); it.hasNext(); ) {
            it.next();
            count++;
        }
        assertThat(count).isEqualTo(2);
    }

    @Test
    void checkColonyStatus_withOneCrisis_notifiesListenerThenRemoves() {
        AbstractCrisis crisis = makeCrisis("MOD_A", "test crisis");
        CrisisRegistry.registerCrisis("MOD_A", crisis);

        IColonyListener listener = mock(IColonyListener.class);
        monitor.addListener(listener);
        monitor.checkColonyStatus();

        verify(listener).onCrisis("MOD_A", crisis);
        assertThat(CrisisRegistry.getCrisesForModule("MOD_A")).isEmpty();
    }

    @Test
    void checkColonyStatus_withMultipleCrises_notifiesForEach() {
        AbstractCrisis c1 = makeCrisis("MOD_A", "crisis 1");
        AbstractCrisis c2 = makeCrisis("MOD_A", "crisis 2");
        CrisisRegistry.registerCrisis("MOD_A", c1);
        CrisisRegistry.registerCrisis("MOD_A", c2);

        IColonyListener listener = mock(IColonyListener.class);
        monitor.addListener(listener);
        monitor.checkColonyStatus();

        verify(listener).onCrisis("MOD_A", c1);
        verify(listener).onCrisis("MOD_A", c2);
        assertThat(CrisisRegistry.getCrisesForModule("MOD_A")).isEmpty();
    }

    @Test
    void checkColonyStatus_withMultipleModules_notifiesForEachModule() {
        AbstractCrisis cA = makeCrisis("MOD_A", "crisis A");
        AbstractCrisis cB = makeCrisis("MOD_B", "crisis B");
        CrisisRegistry.registerCrisis("MOD_A", cA);
        CrisisRegistry.registerCrisis("MOD_B", cB);

        IColonyListener listener = mock(IColonyListener.class);
        monitor.addListener(listener);
        monitor.checkColonyStatus();

        verify(listener).onCrisis("MOD_A", cA);
        verify(listener).onCrisis("MOD_B", cB);
    }

    @Test
    void checkColonyStatus_notifiesAllListeners() {
        AbstractCrisis crisis = makeCrisis("MOD_A", "crisis");
        CrisisRegistry.registerCrisis("MOD_A", crisis);

        IColonyListener l1 = mock(IColonyListener.class);
        IColonyListener l2 = mock(IColonyListener.class);
        monitor.addListener(l1);
        monitor.addListener(l2);
        monitor.checkColonyStatus();

        verify(l1).onCrisis("MOD_A", crisis);
        verify(l2).onCrisis("MOD_A", crisis);
    }

    @Test
    void checkColonyStatus_doesNotModifyRegistryDuringIteration() {
        AbstractCrisis crisis = makeCrisis("MOD_A", "crisis");
        CrisisRegistry.registerCrisis("MOD_A", crisis);

        IColonyListener listener = mock(IColonyListener.class);
        monitor.addListener(listener);
        monitor.checkColonyStatus();

        verify(listener).onCrisis("MOD_A", crisis);
        assertThat(CrisisRegistry.getCrisesForModule("MOD_A")).isEmpty();
    }
}
