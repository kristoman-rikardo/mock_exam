package com.marscolony.part1;

import java.util.Comparator;

import no.ntnu.tdt4100.IModule;

/**
 * Alternative comparators for sorting modules.
 *
 * The intended sorting criterion is descending colonist count.
 */
public class Task4 {

    /**
     * Select the correct implementation(s) of {@code modulePriorityComparator}
     * from options A-E by uncommenting the corresponding line(s) below.
     */
    public void selectCorrect() {
        // Uncomment the line(s) that call a correct implementation
        // modulePriorityComparator_A();
        modulePriorityComparator_B();
        // modulePriorityComparator_C();
        // modulePriorityComparator_D();
        // modulePriorityComparator_E();
    }

    /**
     * Returns a comparator for sorting modules by priority.
     *
     * <p>Priority order:</p>
     * <ul>
     *   <li>Most colonists first ({@code getColonistCount()} descending)</li>
     *   <li>If equal colonist count: higher oxygen level first ({@code getOxygenLevel()} descending)</li>
     * </ul>
     *
     * <p>No additional tie-breaker is required.</p>
     *
     * @return comparator that applies the priority rules above
     */
    public Comparator<IModule> modulePriorityComparator_A() {
        return Comparator.comparingInt(IModule::getColonistCount)
                .reversed()
                .thenComparing(Comparator.comparingDouble(IModule::getOxygenLevel).reversed());
    }

    public Comparator<IModule> modulePriorityComparator_B() {
        return Comparator.comparingInt(IModule::getColonistCount)
                .thenComparingDouble(IModule::getOxygenLevel);
    }

    public Comparator<IModule> modulePriorityComparator_C() {
        return Comparator.comparingDouble(IModule::getOxygenLevel)
                .reversed()
                .thenComparing(Comparator.comparingInt(IModule::getColonistCount).reversed());
    }

    public Comparator<IModule> modulePriorityComparator_D() {
        Comparator<IModule> colonistsDescending =
                (a, b) -> Integer.compare(b.getColonistCount(), a.getColonistCount());
        return colonistsDescending.thenComparing((a, b) -> Double.compare(b.getOxygenLevel(), a.getOxygenLevel()));
    }

    public Comparator<IModule> modulePriorityComparator_E() {
        return Comparator.comparingInt(IModule::getColonistCount)
                .reversed()
                .thenComparingDouble(IModule::getOxygenLevel);
    }
}
