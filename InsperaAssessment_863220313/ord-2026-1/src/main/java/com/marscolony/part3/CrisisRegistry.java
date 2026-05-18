package com.marscolony.part3;

import java.util.*;

import com.marscolony.part2.HabitatManager;
import com.marscolony.part2.Module;
import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IModule;
import no.ntnu.tdt4100.part3.AbstractCrisis;
import no.ntnu.tdt4100.part3.ColonyManagementException;
import no.ntnu.tdt4100.IHabitatManager;

/**
 * Static registry for managing colony crises across all modules.
 * <p>
 * Crises are registered to specific modules and tracked by module ID.
 * This allows crises to be managed on a per-module basis for operations like
 * resolution, applying to colonists, and calculating statistics.
 * </p>
 * <p>
 * <b>Note:</b> Crisis objects are compared by content (type, moduleId, description)
 * via {@link AbstractCrisis#equals(Object)}.
 * Two crises of the same type with the same module and description are considered equal.
 * This means duplicate crises should be prevented.
 * </p>
 */
public class CrisisRegistry {


    // You can use this if you want to. You can pick some other solution if you want.
    // Then again, I didn't add it here as a trap. A promise.
    private static Map<String, Set<AbstractCrisis>> modulesCrises = new HashMap<>();

    /**
     * Private constructor to prevent instantiation. Do not remove.
     *
     * @throws AssertionError always
     */
    private CrisisRegistry() {
        throw new AssertionError("CrisisRegistry is a static utility class");
    }

    /**
     * Registers a crisis for a specific module.
     * 
     * <ul>
     *   <li> A crisis should not be added twice</li>
     * </ul>
     *
     * @param moduleId the module where the crisis occurs (assumed non-null and valid)
     * @param crisis   the crisis to register (assumed non-null)
     */
    public static void registerCrisis(String moduleId, AbstractCrisis crisis) {
        if (moduleId == null || crisis == null || moduleId.isEmpty()) throw new IllegalArgumentException();
        if (modulesCrises.containsKey(moduleId)){
            for (AbstractCrisis a : modulesCrises.get(moduleId)){
                if (a.equals(crisis)){
                    return;
                }
            }
            modulesCrises.get(moduleId).add(crisis);
        }
        else {
            modulesCrises.put(moduleId,new HashSet<>());
            modulesCrises.get(moduleId).add(crisis);
        }
    }

    /**
     * Gets all crises for a specific module.
     *
     * @param moduleId the module to check (assumed non-null)
     * @return set of crises for that module (empty set if none)
     */
    public static Set<AbstractCrisis> getCrisesForModule(String moduleId) {
        if (moduleId == null) throw new IllegalArgumentException();
        Set<AbstractCrisis> temp = new HashSet<>();
        if (!modulesCrises.containsKey(moduleId)) return temp;
        for (AbstractCrisis a : modulesCrises.get(moduleId)){
            temp.add(a);
        }
        return temp;
    }

    /**
     * Resolves (removes) a specific crisis from a module. This is called when a
     * response team successfully handles a crisis.
     *
     * @param moduleId the module where the crisis occurred (assumed non-null)
     * @param crisis   the crisis to resolve (assumed non-null)
     * @throws ColonyManagementException if the crisis is not found in the module
     */
    public static void resolveCrisis(String moduleId, AbstractCrisis crisis) throws ColonyManagementException{
        if (moduleId == null || crisis == null) throw new IllegalArgumentException();
        if (modulesCrises.containsKey(moduleId) && modulesCrises.get(moduleId).contains(crisis)){
            modulesCrises.get(moduleId).remove(crisis);
            return;
        }
        throw new ColonyManagementException();
    }

    /**
     * Clears all crises across all modules.
     */
    public static void clearAllCrises() {
        for (String a:modulesCrises.keySet()){
            modulesCrises.put(a,new HashSet<>());
        }
    }

    /**
     * Gets all module IDs that have active crises.
     * Only returns modules that currently have at least one crisis registered.
     *
     * @return collection of module IDs with crises
     */
    public static Collection<String> getAllModulesWithCrises() {
        List<String> temp = new ArrayList<>();
        for (String a:modulesCrises.keySet()){
            if (modulesCrises.get(a).size() > 0){
                temp.add(a);
            }
        }
        return temp;
    }

    /**
     * Gets the total number of crises across all modules.
     *
     * @return total crisis count
     */
    public static int getTotalCrisisCount() {
        int tot = 0;
        for (String a:modulesCrises.keySet()){
            tot = tot + modulesCrises.get(a).size();
        }
        return tot;
    }

    /**
     * Applies all crises to all colonists in a module.
     * Each crisis affects each colonist based on their specialty.
     * 
     * @param habitatManager the habitat manager to access colonists and module state
     * @param moduleId the module ID with colonists that has a crisis
     */
    public static void applyCrisesToColonists(IHabitatManager habitatManager, String moduleId) {
        List<IColonist> temp = new ArrayList<>(habitatManager.getColonistsInModule(moduleId));
        for (AbstractCrisis a :modulesCrises.get(moduleId)){
            for (IColonist b : temp){
                a.affectColonist(b);
            }
        }
    }

    /**
     * Applies all active crises across all modules of the habitat manager. 
     * <ul>
     *   <li>Crises are applied to their respective modules *and* colonists, modifying their state accordingly.</li>
     *   <li>This method should be called after crises are registered and before any monitoring or response actions.</li>
     *   <li>Crises for colonists are applied according to the crisis type.</li>
     *   <li>Oxygen leaks reduce the modules' oxygen level by its severity.</li>
     * </ul>
     * @param habitatManager the habitat manager to apply crises effects to
     */
    public static void applyAllCrisesEffects(IHabitatManager habitatManager) {
        for (String a : habitatManager.getModuleIds()){
            if (modulesCrises.containsKey(a)){
                applyCrisesToColonists(habitatManager, a);
            }
        }
    }    
}
