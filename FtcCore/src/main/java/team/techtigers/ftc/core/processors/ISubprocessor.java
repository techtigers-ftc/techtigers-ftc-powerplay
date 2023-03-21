package team.techtigers.ftc.core.processors;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Creates instructions to pass to outputs
 *
 * @param <T> Instructions type
 */
public interface ISubprocessor<T> {
    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    T process(State state) throws StatePropertyNotFoundException;
}
