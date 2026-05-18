package no.ntnu.tdt4100.part3;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.Specialty;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * Abstract base class for all colony crises.
 * Different crisis types affect colonists differently based on their specialty.
 * <p>
 * Crisis equality is determined by content: type (class), moduleId, and description.
 * Two crises of the same type in the same module with the same description are considered equal.
 */
public abstract class AbstractCrisis {

    protected final String moduleId;
    protected final String description;

    /**
     * Creates a new crisis.
     *
     * @param moduleId the module where the crisis occurs
     * @param description a description of the crisis
     * @throws IllegalArgumentException if moduleId is null/empty or description is null/empty
     */
    public AbstractCrisis(String moduleId, String description) {
        if (moduleId == null || moduleId.isEmpty()) {
            throw new IllegalArgumentException("ModuleId cannot be null or empty");
        }
        if (description == null || description.isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }

        this.moduleId = moduleId;
        this.description = description;
    }

    /**
     * Gets the module ID where this crisis occurs.
     *
     * @return the module ID
     */
    public String getModuleId() {
        return moduleId;
    }

    /**
     * Gets the severity level of this crisis.
     * Each crisis type defines its own fixed severity.
     *
     * @return severity level
     */
    public abstract int getSeverity();

    /**
     * Gets the description of this crisis.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Applies this crisis's effect to a colonist.
     * Sanity loss is calculated as severity × specialtyModifier, with fractional
     * values always rounded up (ceiling).
     *
     * @param colonist the colonist to affect (non-null)
     */
    public void affectColonist(IColonist colonist) {
        Map<Specialty, Double> modifiers = getSpecialtyModifiers();
        double modifier = modifiers.getOrDefault(colonist.getSpecialty(), 1.0);
        int actualLoss = (int) Math.ceil(getSeverity() * modifier);

        colonist.reduceSanity(actualLoss);
    }

    /**
     * Returns a map of specialty-specific damage modifiers.
     * Subclasses override to define which specialties are affected more/less.
     * Default modifier is 1.0 (normal damage).
     *
     * @return map of specialty to damage multiplier
     */
    protected abstract Map<Specialty, Double> getSpecialtyModifiers();

    @Override
    public String toString() {
        return String.format("%s[module=%s, severity=%d, description=%s]",
                getClass().getSimpleName(), moduleId, getSeverity(), description);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AbstractCrisis)) return false;
        AbstractCrisis other = (AbstractCrisis) obj;
        return this.getClass().equals(other.getClass()) &&
               moduleId.equals(other.moduleId) &&
               description.equals(other.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), moduleId, description);
    }
}
