package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Runs a series of actions to control parts of the robot
 */
public class ActionProfile {
    private final IAction servoAction;
    private final HashMap<String, Double> outputPowers;

    /**
     * Initializes output powers
     *
     * @param servoAction array of actions for the robot to complete
     */
    public ActionProfile(IAction servoAction) {
        this.servoAction = servoAction;
        this.outputPowers = new HashMap<String, Double>();
    }

    /**
     * Gets the output powers for the robot
     *
     * @param time current time in the timer
     * @return Hashmap of the current servo and motor positions
     */
    public HashMap<String, Double> getOutputPowers(double time) {
        servoAction.update(time, outputPowers);
        return outputPowers;
    }

    /**
     * Gets the output powers for the robot
     *
     * @return Hashmap of the current servo and motor positions
     */
    public HashMap<String, Double> getFinalPosition() {
        servoAction.setFinalPosition(outputPowers);
        return outputPowers;
    }

    /**
     * Returns the total duration of the profile
     *
     * @return The duration of the profile
     */
    public double getDuration() {
        return servoAction.getDuration();
    }
}
