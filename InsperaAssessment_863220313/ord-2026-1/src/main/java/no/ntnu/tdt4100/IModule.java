package no.ntnu.tdt4100;

import java.util.Collection;

/**
 * Represents a habitat module on Mars.
 * <p>
 * Modules track oxygen levels and the colonists assigned to them.
 * </p>
 */
public interface IModule {

    /**
     * Gets the unique identifier for this module.
     *
     * @return the module ID
     */
    String getModuleId();

    /**
     * Gets the current oxygen level as a percentage (0.0 to 100.0).
     *
     * @return oxygen level percentage
     */
    double getOxygenLevel();

    /**
     * Sets the oxygen level. The level will be clamped between 0.0 and 100.0.
     *
     * @param level the new oxygen level (may be clamped)
     * @return the actual oxygen level after clamping (always 0.0-100.0)
     */
    double setOxygenLevel(double level);

    /**
     * Gets all colonists currently assigned to this module.
     * Returns a defensive copy of the internal collection.
     *
     * @return collection of colonists in the module
     */
    Collection<IColonist> getColonists();

    /**
     * Adds a colonist to this module.
     * Prevents duplicate colonists from being added (same instance).
     *
     * @param colonist the colonist to add
     * @return true if the colonist was added, false if already present
     * @throws IllegalArgumentException if colonist is null
     */
    boolean addColonist(IColonist colonist);

    /**
     * Removes a colonist from this module.
     * Does nothing if the colonist is not present.
     *
     * @param colonist the colonist to remove
     * @throws IllegalArgumentException if colonist is null
     */
    void removeColonist(IColonist colonist);

    /**
     * Gets the number of colonists currently in this module.
     *
     * @return colonist count
     */
    int getColonistCount();
}