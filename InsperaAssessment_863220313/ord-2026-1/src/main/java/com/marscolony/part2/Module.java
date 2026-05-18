package com.marscolony.part2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IModule;
import no.ntnu.tdt4100.ValidationUtils;

/**
 * Represents a habitat module on Mars.
 * <p>
 * Modules track oxygen levels and the colonists assigned to them.
 * Implements IModule with full encapsulation.
 * </p>
 */
public class Module implements IModule {
    private double oxygenLevel;
    private String id;
    private List<IColonist> colonists = new ArrayList<>();

    // Should be something here...

    /**
     * Creates a new module with the specified ID and 100% oxygen level.
     * The module starts with no colonists assigned.
     *
     * @param moduleId the unique identifier for this module
     * @throws IllegalArgumentException if moduleId is null or empty
     */
    public Module(String moduleId) {
        if (moduleId == null || moduleId.isEmpty()) throw new IllegalArgumentException();
        this.id = moduleId;
        this.oxygenLevel = 100;
    }

    /**
     * Gets the unique identifier for this module.
     *
     * @return the module ID
     */
    @Override
    public String getModuleId() {
        String temp = new String(id);
        return temp;
    }

    /**
     * Gets the current oxygen level as a percentage (0.0 to 100.0).
     *
     * @return oxygen level percentage
     */
    @Override
    public double getOxygenLevel() {
        double temp = Double.parseDouble(String.valueOf(oxygenLevel));
        return temp;
    }

    /**
     * Sets the oxygen level, legal values are between 0.0 and 100.0 inclusive.
     *
     * @param level the new oxygen level
     * @return the new oxygen level after clamping to valid range
     */
    @Override
    public double setOxygenLevel(double level) {
        if (level < 0.0) {oxygenLevel = 0;}
        else if (level > 100.0) {oxygenLevel = 100;}
        else {oxygenLevel = level;}
        return getOxygenLevel();

    }

    /**
     * Gets all colonists currently assigned to this module.
     * Returns a defensive copy of the internal collection.
     *
     * @return collection of colonists in the module
     */
    @Override
    public Collection<IColonist> getColonists() {
        Collection<IColonist> temp = new ArrayList<>(colonists);
        return temp;
    }

    /**
     * Adds a colonist to this module.
     * Prevents duplicate colonists from being added (same instance).
     *
     * @param colonist the colonist to add
     * @return true if the colonist was added, false if already present
     * @throws IllegalArgumentException if colonist is null
     */
    @Override
    public boolean addColonist(IColonist colonist) {
        if (colonist == null) throw new IllegalArgumentException();
        if (colonists.contains(colonist)) return false;
        colonists.add(colonist);
        return true;
    }

    /**
     * Removes a colonist from this module.
     * Does nothing if the colonist is not present.
     *
     * @param colonist the colonist to remove
     * @throws IllegalArgumentException if colonist is null
     */
    @Override
    public void removeColonist(IColonist colonist) {
        if (colonist == null) throw new IllegalArgumentException();
        if (colonists.contains(colonist)){
            colonists.remove(colonist);
        }
    }

    /**
     * Gets the number of colonists currently in this module.
     *
     * @return colonist count
     */
    @Override
    public int getColonistCount() {
        return colonists.size();
    }

    @Override
    public String toString() {
        return "Module [" + getModuleId() + ", oxygen=" + getOxygenLevel() + "%, colonists=" + getColonistCount() + "]";
    }
}