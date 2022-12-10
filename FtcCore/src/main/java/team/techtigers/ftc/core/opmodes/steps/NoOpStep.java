package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;

/**
 * Does nothing at the end of the auto top
 */
public class NoOpStep implements IStep{
    boolean returnArg;

    public NoOpStep(){
        this(false);
    }

    public NoOpStep(boolean returnArg){
        this.returnArg = returnArg;
    }
    /**
     * Initialize the step and values in state
     *
     * @param state The state
     */
    @Override
    public void init(State state) {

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
        return returnArg;
    }
}
