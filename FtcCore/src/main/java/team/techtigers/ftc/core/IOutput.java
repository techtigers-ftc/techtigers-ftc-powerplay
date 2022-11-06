package team.techtigers.ftc.core;

import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * This is the output, which will execute tasks given a set of instructions
 *
 * @param <T> The datatype of the Instructions to the output
 */
public interface IOutput<T> {
    /**
     * Makes a physical part robot move
     *
     * @param instructions The instruction set
     * @throws StatePropertyNotFoundException
     */
    void update(T instructions) throws StatePropertyNotFoundException; // add throws InstructionPropertyNotFoundException
}
