package no.ntnu.tdt4100.part5;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;

/**
 * Service interface for colony repair operations.
 * Implementations define how oxygen and sanity repairs are performed
 * when {@link com.marscolony.part5.ColonyMonitor#repairCriticalConditions()}
 * detects values below the critical thresholds.
 */
public interface IColonyRepairService {

    /**
     * Repairs oxygen in the specified module.
     *
     * @param habitatManager the habitat manager containing the module
     * @param moduleId       the module to repair
     */
    void repairModuleOxygen(IHabitatManager habitatManager, String moduleId);

    /**
     * Repairs the sanity of the specified colonist in the given module.
     *
     * @param habitatManager the habitat manager containing the module
     * @param moduleId       the module the colonist belongs to
     * @param colonist       the colonist to repair
     */
    void repairColonistSanity(IHabitatManager habitatManager, String moduleId, IColonist colonist);
}
