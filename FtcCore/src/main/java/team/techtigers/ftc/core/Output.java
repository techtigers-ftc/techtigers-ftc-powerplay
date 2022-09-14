package team.techtigers.ftc.core;

/**
 * This is the observer, which will execute tasks given a set of instructions
 */
public interface Output {
    /**
     * @param i The instruction set
     * @throws StatePropertyNotFoundException
     */
    void update(Instruction i) throws StatePropertyNotFoundException; // add throws InstructionPropertyNotFoundException
}
