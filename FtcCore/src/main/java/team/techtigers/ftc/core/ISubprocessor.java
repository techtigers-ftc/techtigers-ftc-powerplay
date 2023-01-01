package team.techtigers.ftc.core;

import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Represents a subsystem of the robot
 * @param <T> Instructions type
 */
public interface ISubprocessor<T> {
    /**
     * Computes necessary values and sets them to the instructions
     * @param state object that represents current status of the robot
     */
    T process(State state) throws StatePropertyNotFoundException;
}
