package team.techtigers.ftc.core.opmodes.steps;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;

/**
 * Does nothing for certain amounts of time, forever, or for no time
 */
public class NoOpStep implements IStep {
    double requiredTime;
    ElapsedTime time;

    /**
     * Do nothing forever
     */
    public NoOpStep() {
        this(Double.POSITIVE_INFINITY);
    }

    /**
     * Do nothing forever (false) or for no time (true)
     *
     * @param returnArg The boolean specifying the mode
     */
    public NoOpStep(boolean returnArg) {
        this(returnArg ? 0 : Double.POSITIVE_INFINITY);
    }

    /**
     * Do nothing for a certain amount of time in seconds
     *
     * @param time The amount of time
     */
    public NoOpStep(double time) {
        this.requiredTime = time;
    }

    /**
     * Initialize the step and values in state
     *
     * @param state The state
     */
    @Override
    public void init(State state) {
        this.time = new ElapsedTime();
    }

    /**
     * Update the state
     *
     * @param state The state
     */
    @Override
    public void update(State state) {

    }

    /**
     * Is the step completed
     *
     * @return Whether the step is completed
     */
    @Override
    public boolean isFinished() {
        return this.requiredTime < this.time.seconds();
    }
}
