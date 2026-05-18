package com.marscolony.part3;

import java.util.Arrays;
import java.util.List;

import no.ntnu.tdt4100.part3.AbstractCrisis;

/**
 * Factory for creating crisis instances from string data.
 * <p>
 * <strong>String format:</strong> {@code type,moduleId,description}
 * </p>
 * <p>
 * <strong>Crisis Types:</strong>
 * <ul>
 * <li>{@code OXYGEN_LEAK} - severity 20
 * <br>Example: {@code "OXYGEN_LEAK,MODULE_C,Severe hull breach"}</li>
 * <li>{@code ISOLATION_EVENT} - severity 10
 * <br>Example: {@code "ISOLATION_EVENT,MODULE_C,Solar flare interference"}</li>
 * </ul>
 * <p>
 * <strong>Note:</strong> Severity is fixed per crisis type and not part of the input format.
 * </p>
 */
public class CrisisFactory {

    /**
     * Creates an AbstractCrisis object from a string representation.
     * Only two valid crisis types ("OXYGEN_LEAK" and "ISOLATION_EVENT") will be provided.
     * <ul>
     *   <li>There is no need to check for whitespace with strip() etc.</li>
     * </ul>
     * 
     * @param crisisRow string in format: {@code type,moduleId,description}
     * @return the appropriate crisis object (OxygenLeak or IsolationEvent)
     * @throws IllegalArgumentException if crisis type is not valid.
     */
    public static AbstractCrisis fromString(String crisisRow) {
        List<String> temp = Arrays.asList(crisisRow.split(","));
        if (temp.get(0).equals("OXYGEN_LEAK")){
            AbstractCrisis sus = new OxygenLeak(temp.get(1), temp.get(2));
            return sus;
        }
        else if (temp.get(0).equals("ISOLATION_EVENT")){
            AbstractCrisis sus = new IsolationEvent(temp.get(1), temp.get(2));
            return sus;
        }
        else {throw new IllegalArgumentException();}
    }

    private CrisisFactory() { // Do not change this
        throw new AssertionError("CrisisFactory is a utility class");
    }
}