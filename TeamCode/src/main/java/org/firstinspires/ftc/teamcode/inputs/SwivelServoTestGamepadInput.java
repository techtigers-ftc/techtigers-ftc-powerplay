package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;

public class SwivelServoTestGamepadInput implements IInput {
    private Gamepad gamepad;
    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.GAMEPAD_1};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        gamepad = (Gamepad) hardwareManager.getHardware(Hardware.GAMEPAD_1);
    }

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue(StateKeys.LEFT_SWIVEL_ANGLE, 0);
        state.setValue(StateKeys.RIGHT_SWIVEL_ANGLE, 0);
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {

        if (gamepad.left_bumper){
            if (! (state.getValue(StateKeys.LEFT_SWIVEL_ANGLE) == -90)) {
                state.setValue(StateKeys.LEFT_SWIVEL_ANGLE, state.getValue(StateKeys.LEFT_SWIVEL_ANGLE) - 1);
            }
        }
        if (gamepad.right_bumper){
            if (! (state.getValue(StateKeys.LEFT_SWIVEL_ANGLE) == 90)) {
                state.setValue(StateKeys.LEFT_SWIVEL_ANGLE, state.getValue(StateKeys.LEFT_SWIVEL_ANGLE) + 1);
            }
        }

        if (gamepad.left_trigger > 0.2){
            if (! (state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE) == -90)) {
                state.setValue(StateKeys.RIGHT_SWIVEL_ANGLE, state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE) - 1);
            }
        }
        if (gamepad.right_trigger > 0.2){
            if (! (state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE) == 90)) {
                state.setValue(StateKeys.RIGHT_SWIVEL_ANGLE, state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE) + 1);
            }
        }

        if (gamepad.x){
            state.setValue(StateKeys.LEFT_SWIVEL_ANGLE, 0);
            state.setValue(StateKeys.RIGHT_SWIVEL_ANGLE, 0);
        }

    }
}
