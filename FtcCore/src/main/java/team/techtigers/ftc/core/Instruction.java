package team.techtigers.ftc.core;

import java.util.HashMap;

/**
 * Instruction contains a set of instructions for Observers to read
 */
public class Instruction {
    public Observer target;
    public HashMap<String, Double> data;

    /**
     * @param target This is the intended recipient for the Instruction
     * @param data This is the data that will be sent to that recipient
     */
    public Instruction(Observer target, HashMap<String, Double> data) {
        this.target = target;
        this.data = data;
    }
    /**
     * @param name This is the key that will be used as a reference to get the respective value from the data.
     * @return Returns the respective value from the data.
     */
    public Double getValue(String name) {
        return data.get(name);
    }
}
