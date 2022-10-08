package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.HashMap;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class ReplayInput implements IInput {
    ElapsedTime time = new ElapsedTime();
    PlaybackState[] states;

    public ReplayInput(PlaybackState[] states){
        this.states = states;
    }
    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        time.reset();
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double elapsedTime = 0;

        for ( PlaybackState playbackState :states) {
            if (elapsedTime + playbackState.getDuration() > time.milliseconds()){
                playbackState.apply(state);
            } else{
                elapsedTime += playbackState.getDuration();
            }
        }
    }
}
