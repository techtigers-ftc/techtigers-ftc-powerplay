package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Executes an array of actions parallelly
 */
public class ParallelAction implements IAction {
    private final IAction[] actions;
    private double duration;

    /**
     * Initializes values
     *
     * @param actions Array of actions for the robot to complete
     */
    public ParallelAction(IAction[] actions) {
        this.actions = actions;
        calculateDuration();
    }

    /**
     * @param time         Current time
     * @param outputPowers Array of servo positions
     * @return Completely set output powers
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        if (time < duration) {
            for (IAction action : actions) {
                action.update(time, outputPowers);
            }
            calculateDuration();
        }
    }

    private void calculateDuration() {
        duration = 0;
        for (IAction action : actions) {
            duration = Math.max(duration, action.getDuration());
        }
    }

    /**
     * Returns the duration that the action wil run for
     *
     * @return Duration
     */
    @Override
    public double getDuration() {
        return duration;
    }

    @Override
    public void setFinalPosition(HashMap<String, Double> outputPowers) {
        for (IAction action : actions) {
            action.setFinalPosition(outputPowers);
        }
    }
}
