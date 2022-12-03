package team.techtigers.ftc.core.autoOpStructure.steps;

import team.techtigers.ftc.core.State;

/**
 * A step in an AutoOp
 */
public interface IStep {
    /**
     * Initialize the step
     */
    void init();

    /**
     * Update the state
     * @param state The state
     */
    void update(State state);

    /**
     * Is the step completed
     * @return Whether the step is completed
     */
    boolean isFinished();
}
