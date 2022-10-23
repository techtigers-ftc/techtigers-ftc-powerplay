package team.techtigers.ftc.core.inputs;

import android.os.Build;

import java.util.HashMap;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 *  Gives the ability to replay states
 */
public class PlaybackState{
    private HashMap<StateKeys, Double> fakeState;
    double duration;

    /**
     * Initializes the fake state and duration
     * @param duration duration for which the state should run
     */
    public PlaybackState(double duration){
        this.fakeState = new HashMap<StateKeys, Double>();
        this.duration = duration;
    }

    /**
     * Sets the given key and value pairs into the fake state
     * @param key Key of new entry
     * @param value Value of new  entry
     * @return returns instance to make it stackable
     */
    public PlaybackState setValue(StateKeys key, Double value) {
        fakeState.put(key,value);
        return this;
    }

    /**
     * Applies the fake state to the real state
     * @param state state of the robot
     */
    public void apply(State state){
        for(StateKeys key :fakeState.keySet()) {
            double value = fakeState.get(key);
            state.setValue(key, value);
        }

    }

    /**
     * Returns the duration that the state should be active for
     * @return duration Duration that the playback state should be played
     */
    public double getDuration(){
        return duration;
    }

}
