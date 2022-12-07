package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Executes an array of actions parallelly
 */
public class ParallelAction implements IServoAction {
    private IServoAction[] actions;
    private double duration;
    private boolean ended = false;

    /**
     * Initializes values
     * @param actions Array of actions for the robot to complete
     */
    public ParallelAction(IServoAction[] actions){
        this.actions = actions;
        duration = 0;
        for(IServoAction action:actions){
            duration = Math.max(duration, action.getDuration());
        }
    }
    /**
     * @param time Current time
     * @param outputPowers Array of servo positions
     * @return Completely set output powers
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        if (time < duration){
            for(IServoAction action:actions){
                action.update(time, outputPowers);
            }
        }
        this.ended = true;
    }

    /**
     * Returns the duration that the action wil run for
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
