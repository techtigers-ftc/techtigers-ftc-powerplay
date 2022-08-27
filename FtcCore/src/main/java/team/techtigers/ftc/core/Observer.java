package team.techtigers.ftc.core;

/**
 * This is the observer, which will execute tasks given a set of instructions
 */
public interface Observer {
    /**
     * @param i The instruction set
     * @throws StatePropertyNotFoundException
     */
    public void update(Instruction i) throws StatePropertyNotFoundException;

}
