package com.marscolony.part1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Task2 {

    /**
     * Returns a list of all unique words longer than 3 characters, converted to uppercase,
     * in alphabetical order.
     *
     * <p>Duplicates must be removed <b>after</b> converting to uppercase
     * (for example, "Java" and "JAVA" are duplicates),
     * and result is returned in alphabetical order as uppercase strings.</p>
     *
     * <p>Below are four alternative implementations. Uncomment the call to the correct one according to the Javadoc above.</p>
     *
     * @param words input words
     * @return processed list of words
     */
    public List<String> processWords(List<String> words) {
        // TODO Uncomment the call to a correct implementation.

        if (true) { // Compilation placeholder - do not remove
            // return  alternative_A(words);
            // return alternative_B(words);
            return alternative_C(words);
            // return alternative_D(words);
        }
        return Collections.emptyList(); // Compilation placeholder - do not remove
    }

    public List<String> alternative_A(List<String> words) {
           
        List<String> unique = new ArrayList<>();
        for (String word : words) {
            if (word.length() > 3 && !unique.contains(word)) {
                unique.add(word.toUpperCase());
            }
        }
        Collections.sort(unique);
        return unique;
    }
    
    public List<String> alternative_B(List<String> words) {
        for (String word : words) {
            if (word.length() > 3) {
                word = word.toUpperCase();
            }
        }
        List<String> result = new ArrayList<>(words);
        Collections.sort(result);
        return result;
    }
            
    public List<String> alternative_C(List<String> words) {
        List<String> filtered = new ArrayList<>();
        for (String word : words) {
            if (word.length() > 3) {
                filtered.add(word.toUpperCase());
            }
        }

        List<String> unique = new ArrayList<>();
        for (String word : filtered) {
            if (!unique.contains(word)) {
                unique.add(word);
            }
        }

        Collections.sort(unique);
        return unique;
    }

    public List<String> alternative_D(List<String> words) {
        List<String> result = new ArrayList<>();
        for (String word : words) {
            if (word.length() > 3) {
                result.add(word.toUpperCase());
            }
        }
        return result;
    }
}
