package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Will do nothing for a certain amount of time
 */
public class NothingAction implements IAction {
    private final double duration;

    /**
     * Initializes the action
     *
     * @param duration The duration the action will run
     */
    public NothingAction(double duration) {
        this.duration = duration;
    }

    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        return;
    }

    @Override
    public double getDuration() {
        return duration;
    }

    @Override
    public void setFinalPosition(HashMap<String, Double> outputPowers) {
        return;
    }
}
