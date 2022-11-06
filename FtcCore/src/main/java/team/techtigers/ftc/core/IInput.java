package team.techtigers.ftc.core;

import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * The interface for inputs
 */
public interface IInput {

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    void init(State state);

    /**
     * Used to update the state object with new values
     */
    void update(State state) throws StatePropertyNotFoundException;
}
