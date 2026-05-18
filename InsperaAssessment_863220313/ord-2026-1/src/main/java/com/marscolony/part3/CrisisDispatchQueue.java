package com.marscolony.part3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import no.ntnu.tdt4100.ValidationUtils;
import no.ntnu.tdt4100.part3.AbstractCrisis;

/**
 * A priority queue for dispatching crises by severity. Always dispatches the
 * worst (highest
 * severity) crisis first.
 *
 * This class contains a bug somewhere. Run the main method to observe the
 * issue, then find and fix
 * it!
 *
 * @see PriorityQueue
 */
public class CrisisDispatchQueue {

    private final PriorityQueue<AbstractCrisis> queue;

    /**
     * Creates a new crisis dispatch queue. Crises are ordered by severity (highest
     * first).
     */
    public CrisisDispatchQueue() {
        // Comparator: highest severity first
        this.queue = new PriorityQueue<>(
                Comparator.comparingInt(AbstractCrisis::getSeverity).reversed());
    }

    /**
     * Adds a crisis to the dispatch queue.
     *
     * @param crisis the crisis to add
     * @throws IllegalArgumentException if crisis is null
     */
    public void addCrisis(AbstractCrisis crisis) {
        ValidationUtils.notNull(crisis, "crisis");
        queue.add(crisis);
    }

    /**
     * Dispatches the next crisis (highest severity).
     *
     * @return the next crisis, or null if queue is empty
     */
    public AbstractCrisis dispatchNextCrisis() {
        return queue.poll(); // Returns highest priority - correct!
    }

    /**
     * Checks if the queue is empty.
     *
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    /**
     * Gets all crises sorted by severity (highest first).
     * <p>
     *
     * @return list of all crises sorted by severity
     */
    public List<AbstractCrisis> getAllCrisesSorted() {        
        List<AbstractCrisis> crises = new ArrayList<>();
        for (AbstractCrisis crisis : queue) {
            crises.add(crisis);
        }
        crises.sort(Comparator.comparingInt(AbstractCrisis::getSeverity).reversed()); //Måtte bruke sorteringen:)
        return crises;
    }

    /**
     * Demonstration of the PriorityQueue bug. Run this main method to
     * observe the bug. 
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=== CrisisDispatchQueue Bug Demonstration ===\n");

        CrisisDispatchQueue dispatchQueue = new CrisisDispatchQueue();

        System.out.println("\n--- Test 1: dispatchNextCrisis() (WORKS CORRECTLY) ---");
        System.out.println("Adding crises with severities: 5, 9, 3, 8, 2");
        dispatchQueue.addCrisis(new TestCrisis("MODULE_A", "Medium severity"));
        dispatchQueue.addCrisis(new TestCrisis("MODULE_B", "CRITICAL!"));
        dispatchQueue.addCrisis(new TestCrisis("MODULE_C", "Low severity"));
        dispatchQueue.addCrisis(new TestCrisis("MODULE_D", "High severity"));
        dispatchQueue.addCrisis(new TestCrisis("MODULE_E", "Minor issue"));

        System.out.println("Calling dispatchNextCrisis() repeatedly:");
        System.out.println("All crises (should be sorted by severity):");

        int count = 1;
        while (!dispatchQueue.isEmpty()) {
            AbstractCrisis crisis = dispatchQueue.dispatchNextCrisis();
            System.out.println("  " + count++ + ". Severity " + crisis.getSeverity() + " from "
                    + crisis.getModuleId());
        }
        System.out.println("  ^^^ CORRECT: Returns in priority order (9, 8, 5, 3, 2)\n");

        System.out.println("--- Test 2: getAllCrisesSorted() (HAS BUG!) ---");
        // Adding all crisis again, as it should have emptied:
        dispatchQueue.addCrisis(new TestCrisis("MODULE_A", "Medium severity"));
        dispatchQueue.addCrisis(new TestCrisis("MODULE_B", "CRITICAL!"));
        dispatchQueue.addCrisis(new TestCrisis("MODULE_C", "Low severity"));
        dispatchQueue.addCrisis(new TestCrisis("MODULE_D", "High severity"));
        dispatchQueue.addCrisis(new TestCrisis("MODULE_E", "Minor issue"));

        System.out.println("All crises (should be sorted by severity):");
        List<AbstractCrisis> sorted = dispatchQueue.getAllCrisesSorted();
        for (AbstractCrisis crisis : sorted) {
            System.out.println(
                    "  - Severity " + crisis.getSeverity() + " from " + crisis.getModuleId());
        }
        System.out.println("\n  EXPECTED: Should be in severity order (9, 8, 5, 3, 2)");
        System.out.println("  ACTUAL: erm... that's not right...");
    }

    /**
     * Simple test crisis implementation for the main method demo.
     */
    private static class TestCrisis extends AbstractCrisis {
        TestCrisis(String moduleId, String description) {
            super(moduleId, description);
        }

        @Override
        public int getSeverity() {
            // Fixed severity for test/demo purposes
            return getDescription().contains("CRITICAL") ? 9 :
                   getDescription().contains("High") ? 8 :
                   getDescription().contains("Medium") ? 5 :
                   getDescription().contains("Low") ? 3 : 2;
        }

        @Override
        protected java.util.Map<no.ntnu.tdt4100.Specialty, Double> getSpecialtyModifiers() {
            return new java.util.EnumMap<>(no.ntnu.tdt4100.Specialty.class);
        }
    }
}
