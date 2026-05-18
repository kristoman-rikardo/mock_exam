package com.marscolony.part3;

import java.util.HashMap;
import java.util.Map;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.Specialty;
import no.ntnu.tdt4100.part3.AbstractCrisis;

/**
 * Represents an isolation event where colonists are cut off from social contact.
 * Isolation events affect all colonists, but how much depends on their specialty:
 * - Pilots are less affected (50% severity) due to isolation training.
 * - Doctors are more affected (150% severity) due to social nature.
 * - All other specialties are fully affected (100% severity).
 * <p>
 * Severity level is fixed at 10 for isolation events (before modifiers are applied).
 */
public class IsolationEvent extends AbstractCrisis {
    private final int severityLevel = 10;
    private Map<Specialty,Double> specialityModifiers = new HashMap<>();

    /**
     * Creates a new isolation event crisis.
     * When a crisis happens, pilots taking half damage and doctors 
     * taking 1.5x damage.
     *
     * @param moduleId the module where the event occurs
     * @param description a description of the event
     */
    public IsolationEvent(String moduleId, String description) {
        super(moduleId, description);
        specialityModifiers.put(Specialty.DOCTOR, 1.5);
        specialityModifiers.put(Specialty.PILOT, 0.5);
    }
    /**
     * Affects a colonist based on the isolation event.
     * This method is complete.
     *
     * @param colonist the colonist to affect
     */
    @Override
    public void affectColonist(IColonist colonist) {
        super.affectColonist(colonist);
    }

    /**
     * Returns the fixed severity level for isolation events.
     *
     * @return severity (10)
     */
    @Override
    public int getSeverity() {
        return severityLevel;
    }

    /**
     * Returns a defensive copy of the specialty modifiers.
     * Pilots take half damage (0.5), doctors take 1.5x damage, others take full damage (1.0).
     *
     * @return copy of specialty modifiers map
     */
    @Override
    protected Map<Specialty, Double> getSpecialtyModifiers() {
        Map<Specialty,Double> temp = new HashMap<>(specialityModifiers);
        return temp; // Dummy return value
    }
}
