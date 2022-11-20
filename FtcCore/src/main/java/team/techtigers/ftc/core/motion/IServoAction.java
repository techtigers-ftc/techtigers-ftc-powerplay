package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Common interface for all servo Actions
 */
public interface IServoAction {
    /**
     *
     * @param time
     * @return
     */
    void update(double time, HashMap<String, Double> outputPowers);

    double getDuration();
}
