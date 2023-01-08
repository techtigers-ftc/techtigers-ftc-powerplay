package team.techtigers.ftc.core.outputs;

import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * This is the output, which will execute tasks given a set of instructions
 *
 * @param <T> The datatype of the Instructions to the output
 */
public interface IOutput<T> extends IUseHardware {
    /**
     * Makes a physical part robot move
     *
     * @param instructions The instruction set
     * @throws StatePropertyNotFoundException If a state value is not found
     */
    void update(T instructions) throws StatePropertyNotFoundException;
}
