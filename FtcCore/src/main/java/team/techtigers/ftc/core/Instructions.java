package team.techtigers.ftc.core;

import java.util.HashMap;

/**
 * Instructions contains a set of instructions for the Outputs to read
 */
public class Instructions {
    public HashMap<String, Double> data;

    /**
     * Initializes the HashMap that stores the Instructions data
     */
    public Instructions() {
        this.data = new HashMap<String, Double>();
    }

    /**
     * Returns a value from the Instructions Hashmap given a key
     *
     * @param name This is the key that will be used as a reference to get the respective value from the data.
     * @return Returns the respective value from the data.
     */
    public Double getValue(String name) {
        if (!data.containsKey(name)) {
            throw new IllegalArgumentException("Instructions Key: " + name + " is invalid");
        }
        return data.get(name);
    }


    /**
     * Sets a new or pre-existing value with a key in the data
     *
     * @param key   The key associated with the value. If it is already in the instructions, it will overwrite
     *              the value, while a new key will create a new key-value pair
     * @param value The desired value to be with the key
     */
    public void setValue(String key, double value) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Instructions property key cannot be null");
        }
        data.put(key, value);
    }
}
