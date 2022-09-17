package team.techtigers.ftc.core;

import java.util.HashMap;

/**
 * Instructions contains a set of instructions for the Outputs to read
 */
public class Instructions {
    public HashMap<String, Double> data;

    /**
     * Initializes the HashMap that stores the Instructions data
     *
     * @param data This is the data that will be sent to that recipient
     */
    public Instructions(HashMap<String, Double> data) {
        this.data = data;
    }

    /**
     * @param name This is the key that will be used as a reference to get the respective value from the data.
     * @return Returns the respective value from the data.
     */
    public Double getValue(String name) {
        try {
            double property = data.get(name);
            return property;
        } catch (Exception e) {
            throw new IllegalArgumentException("Instructions Key: " + name + " is invalid");
        }
    }
}
