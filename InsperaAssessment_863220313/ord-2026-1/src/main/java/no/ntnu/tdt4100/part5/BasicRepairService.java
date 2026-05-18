package no.ntnu.tdt4100.part5;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;
import no.ntnu.tdt4100.part5.IColonyRepairService;

/**
 * Basic repair service that restores oxygen by 10 points
 * and colonist sanity by 10 points, regardless of conditions.
 */
public class BasicRepairService implements IColonyRepairService {

    @Override
    public void repairModuleOxygen(IHabitatManager habitatManager, String moduleId) {
        double current = habitatManager.getOxygenLevel(moduleId);
        habitatManager.setOxygenLevel(moduleId, current + 10);
    }

    @Override
    public void repairColonistSanity(IHabitatManager habitatManager, String moduleId, IColonist colonist) {
        colonist.restoreSanity(10);
    }
}
