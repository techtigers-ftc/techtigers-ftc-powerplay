package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Common interface for all servo Actions
 */
public interface IServoAction {
    /**
     * Updates the output powers of the servos
     * @param time Current time
     */
    void update(double time, HashMap<String, Double> outputPowers);

    /**
     * Returns the duration that the action will run for
     * @return Duration
     */
    double getDuration();

    /**
     * Checks if the action is completed
     * @return Is the action completed
     */
    boolean ended();
}
