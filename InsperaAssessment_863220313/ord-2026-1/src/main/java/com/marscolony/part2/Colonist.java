package com.marscolony.part2;

import java.util.Arrays;
import java.util.List;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.Specialty;
import no.ntnu.tdt4100.ValidationUtils;

/**
 * Represents a colonist living on Mars. Implements IColonist with full
 * encapsulation and sanity management. Has two constructors.
 */
public class Colonist implements IColonist {
    private String id;
    private String name;
    private Specialty specialty;
    private int sanityLevel;

    // TODO Most classes will need some fields. This will not be stated.

    /**
     * Creates a new colonist with a specified sanity level.
     * <p>
     * <strong>Note:</strong> Sanity levels are typically loaded from files (Part 4)
     * and can range from 0 to 100. Sanity decreases when affected by crises (Part 3)
     * and can be restored via medical treatment (Part 5).
     * </p>
     *
     * @param id          the unique identifier
     * @param name        the colonist's name
     * @param specialty   the colonist's {@link Specialty}
     * @param sanityLevel the initial sanity level (0-100 inclusive)
     * @throws IllegalArgumentException if id is null or empty, name is null or
     *                                  empty, specialty is
     *                                  null, or sanity is not in range [0, 100]
     */
    public Colonist(String id, String name, Specialty specialty, int sanityLevel) {
        if (id==null || id.isEmpty() || name == null || name.isEmpty() || specialty == null || sanityLevel < 0 || sanityLevel > 100){
            throw new IllegalArgumentException();
        }
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.sanityLevel = sanityLevel;
    }

    /**
     * Creates a new colonist from a CSV-formatted string.
     * <p>
     * The CSV format should be: {@code id,name,specialty,sanityLevel[,additionalFields...]}
     * <ul>
     *   <li>id: unique identifier (not null/empty)</li>
     *   <li>name: colonist's name (not null/empty)</li>
     *   <li>specialty: specialty name matching a {@link Specialty} enum value</li>
     *   <li>sanityLevel: integer between 0 and 100 inclusive</li>
     *   <li>additionalFields: any extra fields (e.g., moduleId) are ignored</li>
     *   <li>There is no extra whitespace around fields, and no commas inside fields</li>
     * </ul>
     * Examples: The following will give create identical colonists:
     * <ul>
     * <li> {@code "C001,John Doe,ENGINEER,80"} </li>
     * <li> {@code "C001,John Doe,ENGINEER,80,MODULE_A"} </li>
     * </ul>
     * <p>
     *
     * @throws IllegalArgumentException if line is null, has fewer than 4 parts,
     *                                  id/name is null/empty, specialty is invalid,
     *                                  or sanity is not in range [0, 100]
     */
    public Colonist(String line) {
        if (line == null) throw new IllegalArgumentException();
        List<String> ting = Arrays.asList(line.split(","));
        if (ting.size() < 4) throw new IllegalArgumentException();
        String iv = ting.get(0);
        String navn = ting.get(1);
        String spes = ting.get(2);
        int san = Integer.parseInt(ting.get(3));
        if (iv==null || iv.isEmpty() || navn == null || navn.isEmpty() || san < 0 || san > 100){
            throw new IllegalArgumentException();
        }
        Specialty spesi = null;
        if (spes.equals("ENGINEER")) spesi = Specialty.valueOf("ENGINEER");
        else if (spes.equals("DOCTOR")) spesi = Specialty.valueOf("DOCTOR");
        else if (spes.equals("BOTANIST")) spesi = Specialty.valueOf("BOTANIST");
        else if (spes.equals("PILOT")) spesi = Specialty.valueOf("PILOT");
        if (spesi == null) throw new IllegalArgumentException();
        this.id = iv;
        this.name = navn;
        this.specialty = spesi;
        this.sanityLevel = san;
    }
    /**
     * Gets the unique identifier for this colonist.
     *
     * @return the colonist ID
     */
    @Override
    public String getId() {
        String temp = new String(id);
        return temp;
    }

    /**
     * Gets the colonist's full name.
     *
     * @return the name
     */
    @Override
    public String getName() {
        String temp = new String(name);
        return temp;
    }

    /**
     * Gets the colonist's specialty.
     *
     * @return the specialty
     */
    @Override
    public Specialty getSpecialty() {
        Specialty temp = Specialty.valueOf(String.valueOf(specialty));
        return temp;
    }

    /**
     * Gets the current sanity level (0-100).
     * 100 is perfectly sane, 0 is complete breakdown.
     *
     * @return sanity level
     */
    @Override
    public int getSanityLevel() {
        int temp = Integer.parseInt((String.valueOf(sanityLevel)));
        return temp;
    }

    /**
     * Reduces sanity by a given amount, typically from crisis effects.
     * Sanity cannot go below 0.
     *
     * @param amount amount to reduce
     * @return the new sanity level after reduction (clamped to 0-100)
     * @throws IllegalArgumentException if amount is negative
     */
    @Override
    public int reduceSanity(int amount) {
        if (amount < 0) throw new IllegalArgumentException();
        sanityLevel = sanityLevel - amount;
        if (sanityLevel < 0){
            sanityLevel = 0;
        }
        return getSanityLevel(); // Dummy return value
    }

    /**
     * Restores sanity by a given amount, typically from medical treatment.
     * Sanity cannot exceed 100.
     *
     * @param amount amount to restore
     * @return the new sanity level after restoration (clamped to 0-100)
     * @throws IllegalArgumentException if amount is negative
     */
    @Override
    public int restoreSanity(int amount) {
        if (amount < 0) throw new IllegalArgumentException();
        sanityLevel = sanityLevel + amount;
        if (sanityLevel > 100){
            sanityLevel = 100;
        }
        return getSanityLevel(); // Dummy return value
    }

    /**
     * Compares colonists by sanity level (ascending - lowest sanity first).
     * This allows prioritizing colonists who need help most urgently.
     *
     * @param other the other colonist to compare to
     * @return negative if this colonist has lower sanity, positive if higher
     */
    @Override
    public int compareTo(IColonist other) {
        if (other == null) throw new IllegalArgumentException();
        if (this.sanityLevel < other.getSanityLevel()) return -1;
        else if (this.sanityLevel > other.getSanityLevel()) return 1;
        else {return 0;}
    }

    /**
     * Returns a string representation for debugging purposes.
     * Provided as-is, but feel free to modify if you want a different format.
     * 
     * @return string representation of this colonist
     */
    @Override
    public String toString() {
        return "Colonist [id=" + getId() + ", name=" + getName() + ", specialty=" + getSpecialty()
                + ", sanityLevel=" + getSanityLevel() + "]";
    }


    // These methods are provided as-is - equality is based on having the same getId().
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Colonist other = (Colonist) obj;
        if (getId() == null) {
            if (other.getId() != null)
                return false;
        } else if (!getId().equals(other.getId()))
            return false;
        return true;
    }
}