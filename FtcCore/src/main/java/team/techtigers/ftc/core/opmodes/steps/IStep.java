package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;

/**
 * A step in an AutoOp
 */
public interface IStep {
    /**
     * Initialize the step and values in state
     *
     * @param state The state
     */
    void init(State state);

    /**
     * Update the state
     *
     * @param state The state
     */
    void update(State state);

    /**
     * Is the step completed
     *
     * @return Whether the step is completed
     */
    boolean isFinished();
}
