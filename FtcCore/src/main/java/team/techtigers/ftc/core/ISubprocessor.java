package team.techtigers.ftc.core;

/**
 * Represents a subsystem of the robot
 * @param <T> Instructions type
 */
public interface ISubprocessor<T> {
    /**
     * Computes necessary values and sets them to the instructions
     * @param state object that represents current status of the robot
     */
    public T process(State state) throws StatePropertyNotFoundException;



}
