package team.techtigers.ftc.core;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.util.HashMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;


/**
 * Singleton class that stores inputs, which are accessible from any area of the code
 */
public class State {
    private HashMap<StateKeys, Double> state;
    private TaggedLogger logger;
    private static State instance;

    /**
     * Initializes an empty state that can hold double values
     */
    public State() {
        // Initializes the Hashmap for where all inputs are stored
        state = new HashMap<>();
        logger = Logger.tag("state");
    }

    /**
     * Initialize hardware manager object
     */
    public static void initialize() {
        if (instance == null) {
            instance = new State();
        }
    }

    /**
     * Get instance of State
     *
     * @return Instance of State
     */
    public static State getInstance() {
        if (instance == null) {
            throw new IllegalStateException("State has not been initialized");
         }
        return instance;
    }

    /**
     * Resets the instance. Used to prevent instances carrying over OpModes.
     */
    public static void reset() {
        instance = null;
    }

    /**
     * Returns the corresponding value for a given key from the state
     *
     * @param key The key of the desired value in the state
     * @return The corresponding value to the key
     */
    public double getValue(StateKeys key) throws IllegalArgumentException, StatePropertyNotFoundException {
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
    public void setValue(StateKeys key, double value) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("State property key cannot be null");
        }
        state.put(key, value);
    }
}
