package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Common interface for all manipulator actions
 */
public interface IAction {
    /**
     * Updates the output powers of the servos
     *
     * @param time Current time
     */
    void update(double time, HashMap<String, Double> outputPowers);

    /**
     * Returns the duration that the action will run for
     *
     * @return Duration
     */
    double getDuration();

    /**
     * Sets the final position of the action
     */
    void setFinalPosition(HashMap<String, Double> outputPowers);
}
