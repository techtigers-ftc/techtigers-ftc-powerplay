package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.utils.PlaybackState;

/**
 * Used to set values in state from different snapshots in time
 */
public class ReplayInput implements IInput {
    ElapsedTime time = new ElapsedTime();
    PlaybackState[] states;

    /**
     * Input to the robot that allows it to pass a series of states and durations and it will replay
     * them
     *
     * @param states Array of states
     */
    public ReplayInput(PlaybackState[] states) {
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
     * @param state The State object that the values are initialized in
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double elapsedTime = 0;

        for (PlaybackState playbackState : states) {
            if (elapsedTime + playbackState.getDuration() > time.milliseconds()) {
                playbackState.apply(state);
                return;
            } else {
                elapsedTime += playbackState.getDuration();
            }
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        return;
    }
}
