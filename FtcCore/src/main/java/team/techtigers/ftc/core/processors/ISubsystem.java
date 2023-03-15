package team.techtigers.ftc.core.processors;

import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Represents the processing and output of a robot subsystem
 *
 * @param <T> The instruction type for the subsystem
 */
public interface ISubsystem<T> extends IUseHardware {
    /**
     * Runs the subprocessor to get instructions for the outputs
     *
     * @param state The state object passed to the subprocessor
     */
    void process(State state) throws StatePropertyNotFoundException;

    /**
     * Updates the outputs on the robot
     */
    void update() throws StatePropertyNotFoundException;
}