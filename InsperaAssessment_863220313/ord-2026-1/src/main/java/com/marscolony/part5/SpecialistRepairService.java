package com.marscolony.part5;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;
import no.ntnu.tdt4100.Specialty;
import no.ntnu.tdt4100.part5.IColonyRepairService;

/**
 * Advanced repair service where specialist presence determines the repair/heal amount.
 * <p>
 * <ul>
 *   <li>If an {@link Specialty#ENGINEER} is present in the module, oxygen is restored to 100%.
 *       Otherwise it is improved by 10.</li>
 *   <li>If a {@link Specialty#DOCTOR} is present in the module, sanity is restored to 100.
 *       Otherwise it is improved by 10.</li>
 *   <li>An affected doctor heals only 10 unless another doctor is also present.</li>
 * </ul>
 */
public class SpecialistRepairService implements IColonyRepairService {

    /**
     * See class javadoc for specifications.
     */

    @Override
    public void repairModuleOxygen(IHabitatManager habitatManager, String moduleId) {
        boolean eng = false;
        for (IColonist folk : habitatManager.getColonistsInModule(moduleId)){
            if (folk.getSpecialty().equals(Specialty.valueOf("ENGINEER"))){
                eng = true;
            }
        }
        if (eng){
            habitatManager.setOxygenLevel(moduleId, 100);
        } else {
            habitatManager.setOxygenLevel(moduleId,habitatManager.getOxygenLevel(moduleId)+10);
        }
    }

    /**
     * See class javadoc for specifications.
     */
    @Override
    public void repairColonistSanity(IHabitatManager habitatManager, String moduleId, IColonist colonist) {
        int doctorCount = 0;
        for (IColonist folk : habitatManager.getColonistsInModule(moduleId)){
            if (folk.getSpecialty().equals(Specialty.DOCTOR)){
                doctorCount++;
            }
        }
        boolean colonistIsDoctor = colonist.getSpecialty().equals(Specialty.DOCTOR);
        boolean fullRepair = colonistIsDoctor ? doctorCount >= 2 : doctorCount >= 1;
        if (fullRepair){
            colonist.restoreSanity(100);
        } else {
            colonist.restoreSanity(10);
        }
    }
}
