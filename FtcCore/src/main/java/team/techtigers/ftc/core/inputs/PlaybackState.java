package team.techtigers.ftc.core.inputs;

import android.os.Build;

import java.util.HashMap;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class PlaybackState{
    private HashMap<StateKeys, Double> fakeState;
    double duration;

    public PlaybackState(HashMap fakeState, double duration){
        this.fakeState = fakeState;
        this.duration = duration;
    }

    public void apply(State state){
        for(StateKeys key :fakeState.keySet()) {
            double value = fakeState.get(key);
            state.setValue(key, value);
        }

    }

    public double getDuration(){
        return duration;
    }

}
