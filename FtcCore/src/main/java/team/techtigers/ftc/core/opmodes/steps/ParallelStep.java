package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;

/**
 * Runs a series of steps one after another
 */
public class ParallelStep implements IStep {
    IStep[] steps;
    private boolean isFinished = false;

    /**
     * Initializes the SerialStep
     *
     * @param steps The steps to be run
     */
    public ParallelStep(IStep[] steps) {
        this.steps = steps;
    }

    /**
     * Initialize the step and values in state
     *
     * @param state The state
     */
    @Override
    public void init(State state) {
        for (IStep step : steps) {
            step.init(state);
        }
    }

    /**
     * Update the state
     *
     * @param state The state
     */
    @Override
    public void update(State state) {
        for (IStep step : steps) {
            step.update(state);
        }
    }

    /**
     * Is the step completed
     *
     * @return Whether the step is completed
     */
    @Override
    public boolean isFinished() {
        isFinished = true;
        for (IStep step : steps) {
            isFinished = isFinished && step.isFinished();
        }

        return isFinished;
    }

}
