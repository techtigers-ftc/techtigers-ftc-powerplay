package team.techtigers.ftc.core;

import java.util.HashMap;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;


/**
 * Singleton class that stores inputs, which are accessible from any area of the code
 */
public class State {
    String[] keys;
    double[] values;
    HashMap<String, Double> state;
    TaggedLogger logger;


    /**
     * Initializes an empty state that can hold double values
     */
    public State() {
        // Initializes the Hashmap for where all inputs are stored
        state = new HashMap<>();
        logger = Logger.tag("state");
        logger.info("Emotional Damage");
    }

    /**
     * Returns the corresponding value for a given key from the state
     *
     * @param key The key of the desired value in the state
     * @return The corresponding value to the key
     */
    public double getValue(String key) throws IllegalArgumentException, StatePropertyNotFoundException {
        if (key == null) {
            throw new IllegalArgumentException("State property key cannot be null");
        }
        if (!state.containsKey(key)) {
            throw new StatePropertyNotFoundException(key);
        }
        return state.get(key);
    }

    /**
     * Sets a new or pre-existing value with a key in the state
     *
     * @param key   The key associated with the value. If it is already in the state, it will overwrite
     *              the value, while a new key will create a new key-value pair
     * @param value The desired value to be with the key
     */
    public void setValue(String key, double value) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("State property key cannot be null");
        }
        state.put(key, value);
    }
}
