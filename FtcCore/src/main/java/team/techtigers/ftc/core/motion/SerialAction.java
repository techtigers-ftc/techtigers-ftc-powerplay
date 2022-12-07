package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Serially executes an array of actions
 */
public class SerialAction implements IServoAction {
    private IServoAction[] actions;

    private double duration;
    private boolean ended = false;

    public SerialAction(IServoAction[] actions) {
        this.actions = actions;
        duration = 0;
        for (IServoAction action : this.actions) {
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
        for (IServoAction action : this.actions) {
            if (time < action.getDuration()) {
                action.update(time - pointer, outputPowers);
            }
            pointer = pointer - action.getDuration();
        }
        this.ended = true;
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
    public boolean ended() {
        return this.ended;
    }
}
