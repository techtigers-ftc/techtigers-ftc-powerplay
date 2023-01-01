package team.techtigers.ftc.core;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * A class that keeps track of States over time
 */
public class MacroRecorder {
    ArrayList<State> recording;
    // The keybind (currently in a String; should be something else) and the recording
    HashMap<String, ArrayList<State>> recordings;
    State state;

    /**
     * Add a state to the recording
     * Note: it is possible to create a new state to provide to this method with only the necessary
     * information.
     * @param state The state
     */
    public void add(State state) {
        this.recording.add(state);
    }

    /**
     * End the recording and add it to the recording list
     * @param keybind The keybind
     */
    public void end(String keybind) {
        this.recordings.put(keybind, this.recording);
        this.recording = new ArrayList<>();
    }

    /**
     * Initialize the state inside the class
     * @param state The state
     */
    public void init(State state) {
        this.state = state;
    }

    /**
     * Playback a recording given a keybind by setting values in state
     * @param keybind The keybind
     */
    public void playback(String keybind) {
        for (State state : this.recordings.get(keybind)) {
            this.state.setBulk(state);
        }
    }
}
