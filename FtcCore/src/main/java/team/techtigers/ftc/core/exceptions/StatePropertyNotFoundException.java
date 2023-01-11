package team.techtigers.ftc.core.exceptions;

import team.techtigers.ftc.core.StateKeys;

/**
 * Special error for when state does not contain property that was requested
 */
public class StatePropertyNotFoundException extends Exception {
    /**
     * Initializes error class with message
     *
     * @param property The property that was not found
     */
    public StatePropertyNotFoundException(StateKeys property) {
        super("State does not contain property: " + property.toString());
    }
}
