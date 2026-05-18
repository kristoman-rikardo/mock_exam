package com.marscolony.part5;

import com.marscolony.part2.HabitatManager;
import com.marscolony.part3.OxygenLeak;
import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;
import no.ntnu.tdt4100.part3.AbstractCrisis;
import no.ntnu.tdt4100.part5.IColonyListener;

/**
 * Listener that applies crisis effects to the colony.
 * <p>
 * This listener bridges Part 3 crises into Part 2 colonist/module effects:
 * <ul>
 *   <li>{@link OxygenLeak} reduces the module's oxygen level by the crisis severity</li>
 *   <li>All crises reduce colonist sanity via {@link AbstractCrisis#affectColonist(IColonist)}</li>
 * </ul>
 */
public class CrisisImpactApplier implements IColonyListener {
    private IHabitatManager habitatManager;
    /**
     * Creates a new CrisisImpactApplier.
     *
     * @param habitatManager the habitat manager to apply effects to
     */
    public CrisisImpactApplier(IHabitatManager habitatManager) {
        if (habitatManager == null) throw new IllegalArgumentException();
        this.habitatManager = habitatManager;
    }

    /**
     * Applies the crisis impact to the colony.
     *
     * <p>For an {@link OxygenLeak} crisis, reduces the module's oxygen level by the crisis severity.</p>
     * <p>For all crises, applies sanity damage to colonists in the affected module.</p>
     *
     * @param moduleId the id of the module where the crisis is occurring
     * @param crisis   the crisis to apply
     */
    @Override
    public void onCrisis(String moduleId, AbstractCrisis crisis) {
        for (IColonist sus : habitatManager.getColonistsInModule(moduleId)){
            crisis.affectColonist(sus);
        }
        if (crisis instanceof OxygenLeak){
            habitatManager.setOxygenLevel(moduleId, habitatManager.getOxygenLevel(moduleId) - crisis.getSeverity());
        }
    }   
}
