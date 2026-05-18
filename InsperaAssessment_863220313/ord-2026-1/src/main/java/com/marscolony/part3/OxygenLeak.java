package com.marscolony.part3;

import java.util.HashMap;
import java.util.Map;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.Specialty;
import no.ntnu.tdt4100.part3.AbstractCrisis;

/**
 * Represents an oxygen leak crisis in a habitat module.
 * Oxygen leaks affect all colonists, but how much depends on their specialty:
 * - Engineers are less affected (50% severity) due to their training.
 * - All other specialties are fully affected (100% severity).
 * <p>
 * Severity level is fixed at 20 for oxygen leaks (before modifiers are applied).
 */
public class OxygenLeak extends AbstractCrisis {
    private final int severityLevel = 20;
    private Map<Specialty,Double> specialityModifiers = new HashMap<>();


    /**
     * Creates a new oxygen leak crisis. When a crisis happens engineers
     * should only take half damage to sanity for this crisis.
     *
     * @param moduleId the module where the leak occurs
     * @param description a description of the leak
     */
    public OxygenLeak(String moduleId, String description) {
        super(moduleId, description);
        specialityModifiers.put(Specialty.valueOf("ENGINEER"),0.5);
    }

    /**
     * This method is complete.
     * @param colonist the colonist to affect (non-null)
     */
    @Override
    public void affectColonist(IColonist colonist) {
        super.affectColonist(colonist);
    }

    /**
     * Returns the fixed severity level for oxygen leaks.
     *
     * @return severity (20)
     */
    @Override
    public int getSeverity() {
        return severityLevel;
    }

    /**
     * Returns a defensive copy of the specialty modifiers.
     * Engineers take half damage (0.5), others take full damage (1.0).
     *
     * @return copy of specialty modifiers map
     */
    @Override
    protected Map<Specialty, Double> getSpecialtyModifiers() {
        Map<Specialty,Double> temp = new HashMap<>(specialityModifiers);
        return temp; // Dummy return value
    }
}
