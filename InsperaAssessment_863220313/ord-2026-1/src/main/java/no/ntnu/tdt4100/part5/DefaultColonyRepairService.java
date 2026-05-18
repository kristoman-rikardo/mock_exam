package no.ntnu.tdt4100.part5;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;
import no.ntnu.tdt4100.part5.IColonyRepairService;

/**
 * Default repair service that unconditionally restores module oxygen to 100.0
 * and colonist sanity to 100.
 * <p>
 * This is the default repair strategy used when constructing a
 * {@link ColonyMonitor} with the single-argument
 * {@code ColonyMonitor(HabitatManager)} constructor.
 */
public class DefaultColonyRepairService implements IColonyRepairService {

    @Override
    public void repairModuleOxygen(IHabitatManager habitatManager, String moduleId) {
        habitatManager.setOxygenLevel(moduleId, 100.0);
    }

    @Override
    public void repairColonistSanity(IHabitatManager habitatManager, String moduleId, IColonist colonist) {
        colonist.restoreSanity(100);
    }
}
