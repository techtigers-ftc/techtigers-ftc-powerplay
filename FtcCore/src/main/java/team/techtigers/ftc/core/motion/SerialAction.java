package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Serially executes an array of actions
 */
public class SerialAction implements IAction {
    private IAction[] actions;

    private double duration;

    public SerialAction(IAction[] actions) {
        this.actions = actions;
        duration = 0;
        for (IAction action : this.actions) {
            this.duration = duration + action.getDuration();
        }
    }

    /** Updates the servo positions
     * @param time Current time
     * @param outputPowers Hashmap of servo powers
     * @return Fully set output powers
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        double pointer = time;
        for (IAction action : this.actions) {
            if (pointer < action.getDuration()) {
                action.update(pointer, outputPowers);
                return;
            }
            pointer = pointer - action.getDuration();
        }
    }

    /**
     * Gets the duration the serial action will run for
     * @return Duration
     */
    @Override
    public double getDuration() {
        return duration;
    }

    @Override
    public void setFinalPosition(HashMap<String, Double> outputPowers) {
        for (IAction action: actions) {
            action.setFinalPosition(outputPowers);
        }
    }
}
