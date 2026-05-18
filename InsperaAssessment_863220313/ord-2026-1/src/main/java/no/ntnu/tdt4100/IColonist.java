package no.ntnu.tdt4100;

/**
 * Represents a colonist living on Mars.
 * Colonists have specialties and sanity levels that must be monitored.
 * 
 * <p><strong>Sanity Mechanics:</strong>
 * <ul>
 *   <li>Colonists are loaded from files with varying sanity levels (Part 4)</li>
 *   <li>Sanity decreases when affected by crises (Part 3)</li>
 *   <li>Damage calculation: crisis severity × 3, modified by specialty</li>
 *   <li>Sanity can be restored via medical treatment (Part 5)</li>
 *   <li>Range: 0 (complete breakdown) to 100 (perfectly sane)</li>
 * </ul>
 *
 * <p><strong>CSV Constructor Pattern:</strong>
 * Implementing classes should provide a constructor that accepts a CSV-formatted string
 * with format: {@code id,name,specialty,sanityLevel[,additionalFields...]}. The constructor
 * should use the first 4 comma-separated values to construct the colonist and ignore
 * any additional fields. This enables convenient data loading from files where extra
 * fields (like moduleId) may be present.
 * 
 * <p><strong>Implementation Note:</strong> Implementing classes should override:
 * <ul>
 *   <li>{@code toString()} for debugging (optional but recommended)</li>
 *   <li>{@code compareTo()} to sort by sanity level</li>
 * </ul>
 */
public interface IColonist extends Comparable<IColonist> {

    /**
     * Gets the unique identifier for this colonist.
     *
     * @return the colonist ID
     */
    String getId();

    /**
     * Gets the colonist's full name.
     *
     * @return the name
     */
    String getName();

    /**
     * Gets the colonist's specialty.
     *
     * @return the specialty
     */
    Specialty getSpecialty();

    /**
     * Gets the current sanity level (0-100).
     * 100 is perfectly sane, 0 is complete breakdown.
     *
     * @return sanity level
     */
    int getSanityLevel();

    /**
     * Reduces sanity by a given amount, typically from crisis effects.
     * Sanity cannot go below 0.
     *
     * @param amount amount to reduce
     * @return the new sanity level after reduction (clamped to 0-100)
     * @throws IllegalArgumentException if amount is negative
     */
    int reduceSanity(int amount);

    /**
     * Restores sanity by a given amount, typically from medical treatment.
     * Sanity cannot exceed 100.
     *
     * @param amount amount to restore
     * @return the new sanity level after restoration (clamped to 0-100)
     * @throws IllegalArgumentException if amount is negative
     */
    int restoreSanity(int amount);

    /**
     * Compares colonists by sanity level (ascending - lowest sanity first).
     * This allows prioritizing colonists who need help most urgently.
     *
     * @param other the other colonist to compare to
     * @return negative if this colonist has lower sanity, positive if higher
     */
    @Override
    int compareTo(IColonist other);

    /**
     * Returns a string representation for debugging purposes.
     * While optional, implementing this method is recommended for easier debugging.
     * Should include at minimum: id, name, specialty, and sanity level.
     * Format is flexible - any reasonable representation is acceptable.
     * 
     * @return string representation of this colonist
     */
    @Override
    String toString();

}
