package com.marscolony.part4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;

import com.marscolony.part2.Colonist;
import com.marscolony.part2.HabitatManager;
import com.marscolony.part3.CrisisFactory;
import com.marscolony.part3.CrisisRegistry;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.ValidationUtils;
import no.ntnu.tdt4100.part3.AbstractCrisis;

/**
 * Reads colony data from a structured text file. Uses parsing to
 * handle different parts (colonists vs crises).
 *
 * <p>See <code>src/test/resources/colony_data.txt</code> for a valid example data
 * file. Note that each section type may appear multiple times.
 * 
 * <p>File format:</p>
 * <pre>
 * # COLONISTS
 * C001,Alice,ENGINEER,80,MODULE_A
 *
 * # CRISES
 * OXYGEN_LEAK,MODULE_A,Main valve leak
 * ISOLATION_EVENT,MODULE_B,Comms blackout
 * </pre>
 *
 * <p>For a runnable demo see {@link Main}.</p>
 */
public class ColonyDataReader {

    private HabitatManager habitatManager = null;

    /**
     * Creates a new colony data reader.
     *
     * @param habitatManager the habitat manager to populate with data
     * @throws IllegalArgumentException if habitatManager is null
     */
    public ColonyDataReader(HabitatManager habitatManager) {
        if (habitatManager == null){
            throw new IllegalArgumentException();
        }
        this.habitatManager = habitatManager;
    }

    /**
     * Reads colony data from an input stream and populates the system.
     *
     * <p><strong>Assumptions:</strong> You can assume that the input stream only
     * contains well-formed data.</p>
     * <p>There are no malformed lines in the file.</p>
     * <p>The {@code inputStream} parameter is not {@code null}.</p>
     *
     * <p>This method must:</p>
     * <ul>
     *   <li>Parse the input stream according to the file format</li>
     *   <li>Skip empty lines</li>
     *   <li>Create {@link Colonist} objects from the COLONISTS section and assign
     *       them to the {@code habitatManager}</li>
     *   <li>Create crisis objects from the CRISES section using (preferably) 
     *       {@link CrisisFactory#fromString(String)} and register them in the
     *       {@link CrisisRegistry}</li>
     *   <li>Propagate {@link IOException} if the stream cannot be read</li>
     * </ul>
     *
     * <p>Upon successful completion, all colonists and crises from the stream will
     * be registered in the {@code habitatManager} and {@code CrisisRegistry}
     * respectively.</p>
     *
     * @param inputStream the input stream to read from (guaranteed non-null)
     * @throws IOException if the stream cannot be read
     */
    public void readFromStream(InputStream inputStream) throws IOException {
        BufferedReader leser = new BufferedReader(new InputStreamReader(inputStream));
        String modus = null;
        while (leser.ready()){
            String linje = leser.readLine();
            if (linje.isEmpty()) continue;
            if (linje.equals("# COLONISTS")){
                modus = "a";
                continue;
            }
            if (linje.equals("# CRISES")){
                modus = "b";
                continue;
            }
            if (modus == null) continue;
            else if (modus.equals("a")){
                Colonist temp = new Colonist(linje);
                List<String> sus = Arrays.asList(linje.split(","));
                habitatManager.assignColonistToModule(temp, sus.get(4));
                continue;
            }
            else if (modus.equals("b")){
                AbstractCrisis krise = CrisisFactory.fromString(linje);
                List<String> sus = Arrays.asList(linje.split(","));
                CrisisRegistry.registerCrisis(sus.get(1), krise);
                continue;
            }
        }
    }


    // =================================================================
    // Provided helper methods - students do not need to modify these
    // =================================================================

    /**
     * Reads colony data from a file at the given path. This method is provided for
     * convenience - it
     * delegates to readFromStream.
     *
     * @param filePath path to the data file
     * @throws IOException              if file cannot be read
     * @throws IllegalArgumentException if filePath is null or empty
     */
    public void readFromFile(String filePath) throws IOException {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }

        try (InputStream stream = java.nio.file.Files.newInputStream(java.nio.file.Paths.get(filePath))) {
            readFromStream(stream);
        }
    }

}