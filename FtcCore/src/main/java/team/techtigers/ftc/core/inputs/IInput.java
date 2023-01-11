package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * The interface for inputs
 */
public interface IInput extends IUseHardware {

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
