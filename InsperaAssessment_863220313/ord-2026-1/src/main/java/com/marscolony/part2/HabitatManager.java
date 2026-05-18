package com.marscolony.part2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;
import no.ntnu.tdt4100.IModule;
import no.ntnu.tdt4100.ValidationUtils;

/**
 * Manages habitat modules on Mars.
 * Tracks oxygen levels and which colonists are in each module.
 * <p>
 * This class delegates module-specific operations to IModule instances,
 * focusing on tracking modules and providing colony-wide queries.
 * </p>
 *
 * <p><strong>Encapsulation:</strong> All methods returning collections
 * return defensive copies. Modifications to returned collections do not affect
 * the internal state of this manager.</p>
 *
 * <p><strong>Module Management:</strong> Modules are auto-created when
 * colonists are assigned to non-existent modules. Empty modules are not removed.</p>
 */
public class HabitatManager implements IHabitatManager {
    private String id;
    private List<String> moduleIder = new ArrayList<>();
    private Map<String,IModule> kolonier = new HashMap<>();

    // This spot looks so empty

    /**
     * Creates a new habitat manager for a colony.
     * 
     * Modules are created from module ids.
     * All modules are initialized with 100% oxygen level.
     *
     * @param colonyId  the unique identifier for this colony
     * @param moduleIds list of initial module identifiers (can be empty)
     * @throws IllegalArgumentException if colonyId is null or empty, or any moduleIds
     *                                  are null or empty
     */
    public HabitatManager(String colonyId, List<String> moduleIds) {
        if (colonyId == null || colonyId.isEmpty()) throw new IllegalArgumentException();
        for (String ider : moduleIds){
            if (ider == null || ider.isEmpty()) throw new IllegalArgumentException();
        }
        this.id = colonyId;
        for (String ider : moduleIds){
            moduleIder.add(ider);
            kolonier.put(ider, new Module(ider));
        }
    }

    /**
     * Validates that a module ID is valid and exists in this habitat manager.
     *
     * @param moduleId the module ID to validate
     * @throws IllegalArgumentException if moduleId is null, empty, or unknown (not
     *                                  in this colony's modules)
     */
    private void validateModuleExists(String moduleId) {
        if (moduleId == null || moduleId.isEmpty()) throw new IllegalArgumentException();
        boolean temp = true;
        for (String ider : moduleIder){
            if (ider.equals(moduleId)){
                temp = false;
            }
        }
        if (temp) throw new IllegalArgumentException();
    }

    /**
     * Checks if a module exists in this habitat manager.
     *
     * @param moduleId the module ID to check
     * @return true if the module exists, false otherwise
     */
    public boolean hasModule(String moduleId) {
        try{
            validateModuleExists(moduleId);
            return true;
        } catch (IllegalArgumentException e) {return false;}
    }

    /**
     * Gets the unique identifier for this habitat manager (usually colony name).
     *
     * @return the manager identifier
     */
    @Override
    public String getColonyId() {
        String temp = new String(id);
        return temp;
    }

    /**
     * Gets all module IDs managed by this habitat.
     * Returns a defensive copy of the internal collection.
     *
     * @return collection of module identifiers
     */
    @Override
    public Collection<String> getModuleIds() {
        List<String> temp= new ArrayList<>(moduleIder);
        return temp;
    }

    /**
     * Gets the current oxygen level for a specific module.
     *
     * @param moduleId the module identifier
     * @return oxygen level as percentage (0.0 - 100.0)
     * @throws IllegalArgumentException if moduleId is null, empty, or unknown
     */
    @Override
    public double getOxygenLevel(String moduleId) {
        if (moduleId == null || moduleId.isEmpty()) throw new IllegalArgumentException();
        if (kolonier.containsKey(moduleId)){
            return kolonier.get(moduleId).getOxygenLevel();
        }
        throw new IllegalArgumentException();
    }

    /**
     * Gets all colonists currently assigned to a module.
     * Returns a defensive copy of the internal collection.
     *
     * @param moduleId the module identifier
     * @return collection of colonists in the module
     * @throws IllegalArgumentException if moduleId is null, empty, or unknown
     */
    @Override
    public Collection<IColonist> getColonistsInModule(String moduleId) {
        if (moduleId == null || moduleId.isEmpty()) throw new IllegalArgumentException();
        if (kolonier.containsKey(moduleId)){
            List<IColonist> temp = new ArrayList<>(kolonier.get(moduleId).getColonists());
            return temp;
        }
        throw new IllegalArgumentException();
    }

    /**
     * Assigns a colonist to a specific module. If the module does not exist, it will be
     * automatically created. If the colonist is already assigned to another module,
     * they will be moved to the new module. If already in the target module, no action is taken.
     * Colonists can only be to one module at any time. 
     * Empty modules are NOT removed when colonists are moved out.
     *
     * @param colonist the colonist to assign
     * @param moduleId the target module
     * @throws IllegalArgumentException if colonist is null, or moduleId is null or empty
     */
    @Override
    public void assignColonistToModule(IColonist colonist, String moduleId) {
        if (colonist == null || moduleId == null || moduleId.isEmpty()) throw new IllegalArgumentException();
        if (!kolonier.containsKey(moduleId)){
            moduleIder.add(moduleId);
            kolonier.put(moduleId,new Module(moduleId));
        }
        if (kolonier.get(moduleId).getColonists().contains(colonist)){
            return;
        }
        for (String a : kolonier.keySet()){
            if (kolonier.get(a).getColonists().contains(colonist) && !a.equals(moduleId)){
                kolonier.get(a).removeColonist(colonist);
            }
        }
        kolonier.get(moduleId).addColonist(colonist);
    }

    /**
     * Updates the oxygen level for a module.
     * The level will be clamped between 0.0 and 100.0.
     *
     * @param moduleId the module identifier
     * @param level the new oxygen level (may be clamped)
     * @return the actual oxygen level after clamping (always 0.0-100.0)
     * @throws IllegalArgumentException if moduleId is invalid
     */
    @Override
    public double setOxygenLevel(String moduleId, double level) {
        if (moduleId == null || moduleId.isEmpty()) throw new IllegalArgumentException();
        if ((hasModule(moduleId))){
            return kolonier.get(moduleId).setOxygenLevel(level);
        }
        throw new IllegalArgumentException();
    }

    /**
     * Gets a map of all modules and their current oxygen levels.
     * Do not expose internal fields.
     *
     * @return map of moduleId -> oxygen level
     */
    @Override
    public Map<String, Double> getAllOxygenLevels() {
        Map<String,Double> temp = new HashMap<>();
        for (String a : kolonier.keySet()){
            temp.put(a,kolonier.get(a).getOxygenLevel());
        }
        return temp;
    }

    /**
     * Gets the total number of colonists across all modules.
     *
     * @return total colonist count
     */
    @Override
    public int getTotalColonistCount() {
        int sum = 0;
        for (String a : kolonier.keySet()){
            sum = sum + kolonier.get(a).getColonistCount();
        }
        return sum;
    }


    // Provided as-is
    @Override
    public String toString() {
        return "HabitatManager [id=" + getColonyId() + ", modules=" + getModuleIds().size() + 
               ", totalColonists=" + getTotalColonistCount() + "]";
    }
}