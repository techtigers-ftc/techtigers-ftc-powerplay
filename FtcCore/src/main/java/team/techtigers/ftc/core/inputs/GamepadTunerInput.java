package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class GamepadTunerInput implements IInput {
    private static final int DEBOUNCE_MILLIS = 100;
    private Gamepad gamepad;

    private StateKeys[] paramStateKeys;
    private double[] paramDeltas;
    private int stateKeyIndex;

    private int profileCount;
    private int profileIndex;

    private ElapsedTime debounceTimer;

    /**
     * Initialize a new gamepad input for opmode tuner controls.
     *
     * @param stateKeys A map of state keys that will be mapped to parameters. Each parameter
     *                  will be mapped to the state key at the appropriate index.
     * @param paramDeltas The delta value to be added/subtracted from the param for a specific state
     *                    key.
     * @param profileCount The maximum number of profiles supported by the tuner.
     */
    public GamepadTunerInput(StateKeys[] stateKeys, double[] paramDeltas, int profileCount) {
        this.debounceTimer = new ElapsedTime();
        this.paramStateKeys = stateKeys;
        this.paramDeltas = paramDeltas;
        this.stateKeyIndex = 0;

        this.profileCount = profileCount;
        this.profileIndex = 0;
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.GAMEPAD1};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        this.gamepad = (Gamepad) hardwareManager.getHardware(Hardware.GAMEPAD1);
    }

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        // Don't init anything here - allow the opmode to do it.
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if(this.debounceTimer.milliseconds() < DEBOUNCE_MILLIS) {
            // It has been less than debounce time since the last input was received. Don't accept
            // anything for now
            return;
        }
        boolean inputReceived = true;

        if(gamepad.right_bumper) {
            this.stateKeyIndex = ++this.stateKeyIndex %this.paramStateKeys.length;
        } else if(gamepad.left_bumper) {
            this.stateKeyIndex = (this.stateKeyIndex + this.paramStateKeys.length - 1) % this.paramStateKeys.length;
        } else if(gamepad.dpad_up || gamepad.dpad_down) {
            double multiplier = gamepad.dpad_up?1.0:-1.0;
            StateKeys targetKey = this.paramStateKeys[this.stateKeyIndex];
            double targetValue = state.getValue(targetKey) + multiplier * this.paramDeltas[this.stateKeyIndex];
            state.setValue(targetKey, targetValue);
        } else if(gamepad.a ) {
            state.setValue(StateKeys.TUNER_STATUS,1);
        } else if(gamepad.b) {
            state.setValue(StateKeys.TUNER_STATUS,0);
        } else if (gamepad.x) {
            state.setValue(StateKeys.TUNER_RESET, 1);
        } else if (gamepad.dpad_left) {
            state.setValue(StateKeys.TUNER_ACTION, (state.getValue(StateKeys.TUNER_ACTION) + profileCount - 1)%profileCount);
        } else if (gamepad.dpad_right) {
            state.setValue(StateKeys.TUNER_ACTION, (state.getValue(StateKeys.TUNER_ACTION) + 1) %profileCount);
        } else {
            inputReceived = false;
        }

        if(inputReceived){
            this.debounceTimer.reset();
        }
    }

    private void updateStateValue(State state, StateKeys key, double delta) throws StatePropertyNotFoundException {
        StateKeys targetKey = this.paramStateKeys[this.stateKeyIndex];
        double targetValue = state.getValue(targetKey) + delta;
        state.setValue(targetKey, targetValue);
    }

}
