package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Used to tune values in different classes by using gamepad inputs
 */
public class TunerGamepadInput implements IInput {
    private static final double DEBOUNCE_SECONDS = 0.3;
    private final double[] paramDefaults;
    private Gamepad gamepad;

    private final StateKeys[] paramStateKeys;

    private int stateKeyIndex;

    private final int actionCount;
    private final int actionIndex;

    private final ElapsedTime debounceTimer;

    private final double[] deltaFactor = new double[]{10, 1, 0.1, 0.01, 0.001, 0.0001, 0.00001, 0.000001, 0.000001};
    private int factorIndex = 0;

    /**
     * Initialize a new gamepad input for opmode tuner controls.
     *
     * @param stateKeys   A map of state keys that will be mapped to parameters. Each parameter
     *                    will be mapped to the state key at the appropriate index.
     * @param actionCount The maximum number of profiles supported by the tuner.
     */
    public TunerGamepadInput(StateKeys[] stateKeys, double[] initialValues, int actionCount) {
        this.debounceTimer = new ElapsedTime();
        this.paramStateKeys = stateKeys;
        this.stateKeyIndex = 0;

        this.actionCount = actionCount;
        this.actionIndex = 0;
        this.paramDefaults = initialValues;
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.GAMEPAD_1};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        this.gamepad = (Gamepad) hardwareManager.getHardware(Hardware.GAMEPAD_1);
    }

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        this.debounceTimer.reset();
        for (int index = 0; index < paramStateKeys.length; index++) {
            state.setValue(paramStateKeys[index], paramDefaults[index]);
        }
        state.setValue(StateKeys.TUNER_STATUS, 0);
        state.setValue(StateKeys.TUNER_ACTION, 0);
        state.setValue(StateKeys.TUNER_CANCEL, 0);

        //HACK: set defaults for params that subsystems use
        state.setValue(StateKeys.TUNER_STATUS, 0);
        state.setValue(StateKeys.TUNER_ACTION, 0);
        state.setValue(StateKeys.TUNER_CANCEL, 0);

        //HACK: set defaults for params that subsystems use
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.TURN_POWER, 0);

        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
        state.setValue(StateKeys.INTAKE_SERVO_POS, 0);
        state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 0);
        state.setValue(StateKeys.INTAKE_GOTO_POS, 0);
        state.setValue(StateKeys.INTAKE_CLAW, 0.3);
        state.setValue(StateKeys.INTAKE_CLAW_DISTANCE, 0);

        state.setValue(StateKeys.START_P2P_DRIVE, 0);
        state.setValue(StateKeys.DRIVER_CANCEL, 0);

        state.setValue(StateKeys.ARM_ROTATION_POS, 0.5);
        state.setValue(StateKeys.ARM_BASE_POS, 0);
        state.setValue(StateKeys.ARM_JOINT_POS, 0);
        state.setValue(StateKeys.ARM_CLAW, 0);
        state.setValue(StateKeys.ARM_SLIDE_POSITION_CHANGE, 0);

        state.setValue(StateKeys.ARM_POS_X, 0);
        state.setValue(StateKeys.ARM_POS_Y, 0);
        state.setValue(StateKeys.ARM_POS_Z, 0);

        state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 0);
        state.setValue(StateKeys.START_IK_PROFILE, 0);

        state.setValue(StateKeys.MANIPULATOR_CANCEL, 0);
        // HACK: end
    }

    /**
     * Used to update the state object with new values
     *
     * @param state The state of the robot
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (this.debounceTimer.seconds() < DEBOUNCE_SECONDS) {
            // It has been less than debounce time since the last input was received. Don't accept
            // anything for now
            return;
        }
        boolean inputReceived = true;

        if (gamepad.dpad_up) {
            this.stateKeyIndex = ++this.stateKeyIndex % this.paramStateKeys.length;
        } else if (gamepad.dpad_down) {
            this.stateKeyIndex = (this.stateKeyIndex + this.paramStateKeys.length - 1) % this.paramStateKeys.length;
        } else if (gamepad.dpad_left || gamepad.dpad_right) {
            double multiplier = gamepad.dpad_right ? 1.0 : -1.0;
            multiplier = multiplier * deltaFactor[factorIndex];
            StateKeys targetKey = this.paramStateKeys[this.stateKeyIndex];
            double targetValue = state.getValue(targetKey) + multiplier;
            state.setValue(targetKey, targetValue);
        } else if (gamepad.a) {
            state.setValue(StateKeys.TUNER_STATUS, 1);
        } else if (gamepad.b) {
            state.setValue(StateKeys.DEADWHEEL_ROBOT_X, 0);
            state.setValue(StateKeys.DEADWHEEL_ROBOT_Y, 0);
            state.setValue(StateKeys.DEADWHEEL_ROBOT_HEADING, 0);
        } else if (gamepad.left_trigger > 0.5) {
            state.setValue(StateKeys.TUNER_ACTION, (state.getValue(StateKeys.TUNER_ACTION) + actionCount - 1) % actionCount);
        } else if (gamepad.right_trigger > 0.5) {
            state.setValue(StateKeys.TUNER_ACTION, (state.getValue(StateKeys.TUNER_ACTION) + 1) % actionCount);
        } else if (gamepad.y) {
            factorIndex = (factorIndex + 1) % deltaFactor.length;
        } else {
            inputReceived = false;
        }

        if (inputReceived) {
            this.debounceTimer.reset();
        }
    }

    /**
     * Gets current state key that is under edit
     *
     * @return current state key
     */
    public StateKeys getStateKey() {
        return paramStateKeys[stateKeyIndex];
    }

    /**
     * @return The current adjustment multiplier being used to tune
     */
    public double getMultiplier() {
        return deltaFactor[factorIndex];
    }
}
