package com.marscolony.part1;

import java.util.Arrays;
import java.util.Optional;

public class Task10 {

    /**
     * Returns {@code Optional.of(id)} if {@code targetId} is found in the array,
     * or {@code Optional.empty()} if it is not found.
     *
     * <p>Uncomment the correct block of code (A, B, C, or D).</p>
     *
     * @param moduleIds an array of module IDs
     * @param targetId  the ID to search for
     * @return an Optional containing the found ID, or empty if not found
     */
    public Optional<String> findModuleId(String[] moduleIds, String targetId) {
        // TODO Uncomment the correct block of code
        if (true) { // Compilation placeholder – do not remove

            // --- A ---
            // return Optional.of(
            //     Arrays.stream(moduleIds)
            //         .filter(id -> id.equals(targetId))
            //         .findFirst()
            //         .orElse(null)
            // );
            
            // --- B ---
            // Optional<String> found = null;
            // for (String id : moduleIds) {
            //     if (id.equals(targetId)) found = Optional.of(id);
            // }
            // return found;
                
            // --- C ---
            for (String id : moduleIds) {
                 if (id.equals(targetId)) return Optional.of(id);
             }
            return Optional.empty();
                
            // --- D ---
            //for (String id : moduleIds) {
              //   if (id.equals(targetId)) return Optional.ofNullable(id);
            //}
            //return null;
        }
        return Optional.empty(); // Compilation placeholder, do not remove!
    }
    public static void main(String[] args) {
    }
}