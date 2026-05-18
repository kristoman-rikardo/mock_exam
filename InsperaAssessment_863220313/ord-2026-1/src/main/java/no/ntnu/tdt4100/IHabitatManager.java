package no.ntnu.tdt4100;

import java.util.Collection;
import java.util.Map;

/**
 * Manages habitat modules on Mars.
 * Tracks oxygen levels and which colonists are in each module.
 */
public interface IHabitatManager {

    /**
     * Gets the unique identifier for this habitat manager (usually colony name).
     *
     * @return the manager identifier
     */
    String getColonyId();

    /**
     * Gets all module IDs managed by this habitat.
     * Returns a defensive copy of the internal collection.
     *
     * @return collection of module identifiers
     */
    Collection<String> getModuleIds();

    /**
     * Gets the current oxygen level for a specific module.
     *
     * @param moduleId the module identifier
     * @return oxygen level as percentage (0.0 - 100.0)
     * @throws IllegalArgumentException if moduleId is null, empty, or unknown
     */
    double getOxygenLevel(String moduleId);

    /**
     * Gets all colonists currently assigned to a module.
     * Returns a defensive copy of the internal collection.
     *
     * @param moduleId the module identifier
     * @return collection of colonists in the module
     * @throws IllegalArgumentException if moduleId is null, empty, or unknown
     */
    Collection<IColonist> getColonistsInModule(String moduleId);

    /**
     * Assigns a colonist to a specific module. If the module does not exist, it will be
     * automatically created. If the colonist is already assigned to another module,
     * they will be moved to the new module. Empty modules are not removed.
     *
     * @param colonist the colonist to assign
     * @param moduleId the target module
     * @throws IllegalArgumentException if colonist is null, or moduleId is invalid
     */
    void assignColonistToModule(IColonist colonist, String moduleId);

    /**
     * Updates the oxygen level for a module.
     * The level will be clamped between 0.0 and 100.0.
     *
     * @param moduleId the module identifier
     * @param level the new oxygen level (may be clamped)
     * @return the actual oxygen level after clamping (always 0.0-100.0)
     * @throws IllegalArgumentException if moduleId is invalid
     */
    double setOxygenLevel(String moduleId, double level);

    /**
     * Gets a map of all modules and their current oxygen levels.
     * Returns a defensive copy of the internal map.
     *
     * @return map of moduleId -> oxygen level
     */
    Map<String, Double> getAllOxygenLevels();

    /**
     * Gets the total number of colonists across all modules.
     *
     * @return total colonist count
     */
    int getTotalColonistCount();
}