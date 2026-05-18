package com.marscolony.part5;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IModule;
import no.ntnu.tdt4100.part3.AbstractCrisis;
import no.ntnu.tdt4100.part3.ColonyManagementException;

import no.ntnu.tdt4100.part5.DefaultColonyRepairService;
import no.ntnu.tdt4100.part5.IColonyListener;
import no.ntnu.tdt4100.part5.IColonyRepairService;

import com.marscolony.part2.HabitatManager;
import com.marscolony.part3.CrisisRegistry;
import com.marscolony.part4.ColonyDataReader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Monitors the colony for crises and notifies registered listeners.
 * <ul>
 *   <li>Notifies listeners about active crises, then removes them</li> 
 *   <li>Repairs critical conditions (created by crises) using the given repairService</li>
 * </ul>
 * <p>
 * The monitor iterates over all modules with active crises, notifies
 * each registered listener about every crisis, then removes the crisis
 * from the registry. Each crisis is processed exactly once.
 */
public class ColonyMonitor {

    private static final double OXYGEN_CRITICAL_THRESHOLD = 90.0; 
    private static final int SANITY_CRITICAL_THRESHOLD = 80;      

    private HabitatManager habitatManager;
    private IColonyRepairService repairService;
    private List<IColonyListener> lyttere = new ArrayList<>();

    /**
     * Creates a new colony monitor. Do *NOT* remove this empty constructor
     */
    public ColonyMonitor() {
    }

    /**
     * <ul>
     *   <li>Creates a new colony monitor with the given habitat manager for data loading.</li>
     *   <li>Delegates repair service to {@link no.ntnu.tdt4100.part5.DefaultColonyRepairService}</li>
     * </ul>
     * @param habitatManager the habitat manager to monitor and load data into
     */
    public ColonyMonitor(HabitatManager habitatManager) {
        if (habitatManager == null) throw new IllegalArgumentException();
        this.habitatManager = habitatManager;
        this.repairService = new DefaultColonyRepairService();
    }

    /**
     * Creates a new colony monitor with the given habitat manager and repair service.
     *
     * @param habitatManager the habitat manager to monitor and load data into
     * @param repairService  the repair service to delegate repairs to
     */
    public ColonyMonitor(HabitatManager habitatManager, IColonyRepairService repairService) {
        if (habitatManager == null || repairService == null) throw new IllegalArgumentException();
        this.habitatManager = habitatManager;
        this.repairService = repairService;
    }

    /**
     * Adds a listener to receive crisis notifications.
     * Adding the same listener more than once must not increase the number of listeners.
     *
     * @param listener the listener to add
     */
    public void addListener(IColonyListener listener) {
        if (!lyttere.contains(listener)){
            lyttere.add(listener);
        }
    }

    /**
     * Removes a listener from receiving crisis notifications.
     *
     * @param listener the listener to remove
     */
    public void removeListener(IColonyListener listener) {
        if (lyttere.contains(listener)){
            lyttere.remove(listener);
        }
    }

    /**
     * Returns the number of registered listeners.
     */
    public int getNumberOfListeners() {
        return lyttere.size();
    }

    /**
     * Returns an iterator over the registered listeners.
     */
    public Iterator<IColonyListener> getListeners() {
        Iterator<IColonyListener> sus = new Iterator<>(){
            int index = 0;
            int size = getNumberOfListeners();
            List<IColonyListener> lytt = new ArrayList<>(lyttere);
            @Override
            public boolean hasNext() {
                if (index < size){
                    return true;
                } return false;
            }

            @Override
            public IColonyListener next() {
                if (hasNext()){
                    index++;
                    return lytt.get(index-1);
                }
                return null;
            }
            };
        return sus;
    }

    /**
     * Checks the colony status by iterating over all crises in the CrisisRegistry.
     * For each crisis, all listeners are notified, then the crisis is removed.
     * Each crisis is processed exactly once.
     */
    public void checkColonyStatus() {
        for (String a :CrisisRegistry.getAllModulesWithCrises()){
            for (AbstractCrisis krise : CrisisRegistry.getCrisesForModule(a)){
                for (IColonyListener lytter : lyttere){
                    lytter.onCrisis(a, krise);
                }
            }
        }
        CrisisRegistry.clearAllCrises();
    }

    /**
     * <ul>
     * <li>checkColonyStatus may have created a state where colonists and modules need help!</li>
     * <li>Scans all modules and colonists for critical conditions and repairs them.</li>
     * <li>Identifies critical conditions based on final fields in this class.</li>
     * <li>A *critical condition* means sanity or oxygens levels are *below* the defined limits.</li>
     * <li>Delegates the handling of identified crises to the given repairService.</li>
     * </ul>
     */
    public void repairCriticalConditions() {
        for (String sus :habitatManager.getModuleIds()){
            if (habitatManager.getOxygenLevel(sus) < OXYGEN_CRITICAL_THRESHOLD){
                repairService.repairModuleOxygen(habitatManager, sus);
            }
            for (IColonist koloni :habitatManager.getColonistsInModule(sus)){
                if (koloni.getSanityLevel() < SANITY_CRITICAL_THRESHOLD){
                    repairService.repairColonistSanity(habitatManager, sus, koloni);
                }
            }
        }
    }




    /**
     * Loads a new scenario from a file using {@link ColonyDataReader}.
     * Populates the {@code HabitatManager} and {@code CrisisRegistry} with
     * colonist and crisis data from the file.
     * 
     * Provided as-is
     *
     * @param filePath path to the scenario file
     * @throws IOException              if the file cannot be read
     * @throws IllegalStateException    if this monitor was not constructed with a HabitatManager
     * @throws IllegalArgumentException if filePath is null or empty
     */
    public void loadScenario(String filePath) throws IOException {
        if (habitatManager == null) {
            throw new IllegalStateException(
                    "loadScenario requires a HabitatManager. Use the ColonyMonitor(HabitatManager) constructor.");
        }
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }
        ColonyDataReader reader = new ColonyDataReader(habitatManager);
        reader.readFromFile(filePath);
    }
}
