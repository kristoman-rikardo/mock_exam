package no.ntnu.tdt4100.part5;

import no.ntnu.tdt4100.part3.AbstractCrisis;

/**
 * Listener interface for colony crisis events.
 * Implementations receive notifications when a crisis is detected in a module.
 */
public interface IColonyListener {

    /**
     * Called when a crisis is detected in a module.
     *
     * @param moduleId the module where the crisis occurs
     * @param crisis   the crisis that was detected
     */
    void onCrisis(String moduleId, AbstractCrisis crisis);
}
